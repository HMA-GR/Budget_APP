package tr.hmagr.butcem;

import java.time.YearMonth;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class RepeatRules {
    static final int MAX_MONTHS = 60;
    private static final Pattern DURATION = Pattern.compile("\\A\u001EButcem:months=([0-9]{1,2})\u001F");

    private RepeatRules() {}

    public static int months(String storedNote) {
        Matcher marker = DURATION.matcher(storedNote);
        if (marker.find()) {
            int count = Integer.parseInt(marker.group(1));
            if (count >= 2 && count <= MAX_MONTHS) return count;
        }
        return 0;
    }

    public static String displayNote(String storedNote) {
        return months(storedNote) == 0 ? storedNote : DURATION.matcher(storedNote).replaceFirst("");
    }

    static String storeNote(String note, int count) {
        return count >= 2 && count <= MAX_MONTHS
            ? "\u001EButcem:months=" + count + "\u001F" + note
            : note;
    }

    public static boolean occursIn(YearMonth start, YearMonth month, boolean repeats, String storedNote) {
        if (month.equals(start)) return true;
        if (!repeats || month.isBefore(start)) return false;
        int count = months(storedNote);
        return count == 0 || month.isBefore(start.plusMonths(count));
    }

    static Map<String, Map<String, Long>> applyLimits(
        Map<String, Map<String, Long>> limits, YearMonth start, Map<String, Long> edited, int count
    ) {
        if (count < 1 || count > MAX_MONTHS) throw new IllegalArgumentException("Invalid month count");
        Map<String, Long> source = limits.getOrDefault(start.toString(), new LinkedHashMap<>());
        Map<String, Long> changed = new LinkedHashMap<>();
        edited.forEach((name, amount) -> {
            if (!Objects.equals(source.get(name), amount)) changed.put(name, amount);
        });
        if (changed.isEmpty()) changed.putAll(edited);
        Map<String, Map<String, Long>> result = new LinkedHashMap<>(limits);
        result.put(start.toString(), new LinkedHashMap<>(edited));
        for (int offset = 1; offset < count && !changed.isEmpty(); offset++) {
            String month = start.plusMonths(offset).toString();
            Map<String, Long> target = new LinkedHashMap<>(result.getOrDefault(month, new LinkedHashMap<>()));
            target.putAll(changed);
            result.put(month, target);
        }
        return result;
    }
}
