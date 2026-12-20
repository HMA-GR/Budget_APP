package tr.hmagr.butcem;

import java.time.YearMonth;
import java.util.Map;

public class RepeatRulesTest {
    private static void check(boolean truth, String description) {
        if (!truth) throw new AssertionError(description);
    }

    public static void main(String[] args) {
        YearMonth december = YearMonth.of(2026, 12);
        String note = RepeatRules.storeNote("Aylık hedef", 3);
        check(RepeatRules.months(note) == 3 && RepeatRules.displayNote(note).equals("Aylık hedef"), "Plan duration round trip");
        check(RepeatRules.occursIn(december, december, true, note), "Start month included");
        check(RepeatRules.occursIn(december, december.plusMonths(2), true, note), "February included");
        check(!RepeatRules.occursIn(december, december.plusMonths(3), true, note), "March excluded");
        check(!RepeatRules.occursIn(december, december.minusMonths(1), true, note), "Past excluded");
        check(RepeatRules.occursIn(december, december.plusMonths(90), true, "Old note"), "Old monthly plan stays indefinite");
        check(!RepeatRules.occursIn(december, december.plusMonths(1), false, ""), "Single month plan");
        check(RepeatRules.displayNote("Bütçe\n").equals("Bütçe\n"), "Legacy notes remain unchanged");

        Map<String, Map<String, Long>> legacy = Map.of(
            "2026-12", Map.of("A", 5L, "B", 7L),
            "2027-01", Map.of("A", 2L, "B", 6L, "C", 3L));
        var updated = RepeatRules.applyLimits(legacy, december, Map.of("A", 10L, "B", 7L), 3);
        check(updated.get("2026-12").equals(Map.of("A", 10L, "B", 7L)), "Current month keeps all entered limits");
        check(updated.get("2027-01").equals(Map.of("A", 10L, "B", 6L, "C", 3L)), "Future unrelated limits preserved");
        check(updated.get("2027-02").equals(Map.of("A", 10L)), "Through final month");
        check(!updated.containsKey("2027-03"), "No spill beyond selected months");
        check(legacy.get("2027-01").get("A") == 2L, "Inputs are immutable");
        check(RepeatRules.applyLimits(legacy, december, Map.of("A", 5L, "B", 7L), 2)
            .get("2027-01").get("B") == 7L, "Saving unchanged values repeats them deliberately");
        check(RepeatRules.applyLimits(legacy, december, Map.of(), 1)
            .get("2027-01").equals(legacy.get("2027-01")), "Removing one month is local");
        System.out.println("15 repeat-rule checks passed");
    }
}
