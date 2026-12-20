package tr.hmagr.butcem;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.time.YearMonth;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.IntConsumer;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public final class RepeatDialogs {
    private static final int INK = Color.rgb(34, 45, 68);
    private static final int ACCENT = Color.rgb(54, 87, 120);
    private static WeakReference<Activity> current = new WeakReference<>(null);

    private RepeatDialogs() {}

    public static void attach(Activity activity) {
        current = new WeakReference<>(activity);
    }

    public static void choosePlan(BudgetViewModel model, Plan plan, Function1<Boolean, Unit> onResult) {
        if (!plan.getRepeats()) {
            model.savePlanWithDuration(plan, onResult);
            return;
        }
        int previous = 0;
        BudgetMonth budget = model.getBudget().getValue();
        for (Plan old : budget.getLedger().getProfile().getPlans()) {
            if (old.getId().equals(plan.getId())) {
                previous = RepeatRules.months(old.storedNote());
                break;
            }
        }
        choose("Planın tekrar süresi", "Başlangıç ayı dahildir. Süresiz seçeneği planı her ay tekrarlar.",
            previous, true, RepeatRules.MAX_MONTHS, count -> {
                Plan updated = new Plan(plan.getId(), plan.getKind(), plan.getAmount(), plan.getCategory(),
                    plan.getDay(), RepeatRules.storeNote(plan.getNote(), count), count != 1);
                model.savePlanWithDuration(updated, onResult);
            });
    }

    public static void chooseLimits(BudgetViewModel model, YearMonth month, Map<String, Long> values,
                                    Function1<Boolean, Unit> onResult) {
        if (values.isEmpty()) {
            model.saveLimitsWithDuration(month, values, onResult);
            return;
        }
        int max = Math.max(1, Math.min(RepeatRules.MAX_MONTHS, (2297 - month.getYear()) * 12 + 13 - month.getMonthValue()));
        choose("Limitlerin geçerlilik süresi",
            "Başlangıç ayı dahildir. Değiştirdiğin limitler seçtiğin aylara yazılır ve bu kategorilerin mevcut limitlerini değiştirir.",
            1, false, max, count -> model.saveLimitsWithDuration(month, new LimitEdits(values, count), onResult));
    }

    public static Map<String, Map<String, Long>> mergeLimits(
        Map<String, Map<String, Long>> limits, Pair<String, Map<String, Long>> edit
    ) {
        Map<String, Long> values = edit.getSecond();
        int count = values instanceof LimitEdits ? ((LimitEdits) values).months : 1;
        return RepeatRules.applyLimits(limits, YearMonth.parse(edit.getFirst()), values, count);
    }

    private static void choose(String title, String description, int selected, boolean unlimited, int max, IntConsumer save) {
        Activity activity = current.get();
        if (activity == null || activity.isFinishing()) return;
        int min = unlimited ? 0 : 1;
        int spacing = Math.round(22 * activity.getResources().getDisplayMetrics().density);
        LinearLayout layout = new LinearLayout(activity);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(spacing, spacing / 2, spacing, 0);

        TextView summary = new TextView(activity);
        summary.setText(description);
        summary.setTextColor(INK);
        summary.setTextSize(15);
        layout.addView(summary);
        NumberPicker months = new NumberPicker(activity);
        months.setMinValue(min);
        months.setMaxValue(max);
        months.setFormatter(value -> value == 0 ? "Süresiz" : value + " ay");
        months.setWrapSelectorWheel(false);
        months.setDescendantFocusability(ViewGroup.FOCUS_BLOCK_DESCENDANTS);
        months.setContentDescription("Ay sayısı");
        months.setValue(Math.max(min, selected));
        layout.addView(months, new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        AlertDialog dialog = new AlertDialog.Builder(activity)
            .setTitle(title).setView(layout).setNegativeButton("Vazgeç", null)
            .setPositiveButton("Kaydet", (ignored, which) -> save.accept(months.getValue())).create();
        dialog.show();
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(ColorStateList.valueOf(ACCENT));
        dialog.getButton(AlertDialog.BUTTON_NEGATIVE).setTextColor(ColorStateList.valueOf(ACCENT));
    }

    private static final class LimitEdits extends LinkedHashMap<String, Long> {
        final int months;
        LimitEdits(Map<String, Long> values, int months) {
            super(values);
            this.months = months;
        }
    }
}
