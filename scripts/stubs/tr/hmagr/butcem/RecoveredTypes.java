package tr.hmagr.butcem;

import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.StateFlow;

// Compile-time signatures only. The implementation comes from the preserved APK.
class BudgetViewModel {
    native StateFlow<BudgetMonth> getBudget();
    native void savePlanWithDuration(Plan plan, Function1<Boolean, Unit> callback);
    native void saveLimitsWithDuration(YearMonth month, Map<String, Long> amounts, Function1<Boolean, Unit> callback);
}
class BudgetMonth {
    native Ledger getLedger();
}
class Ledger {
    native BudgetProfile getProfile();
}
class BudgetProfile {
    native List<Plan> getPlans();
}
class Plan {
    Plan(String id, EntryKind kind, long amount, String category, long day, String note, boolean repeats) {}
    native String getId();
    native EntryKind getKind();
    native long getAmount();
    native String getCategory();
    native long getDay();
    native String getNote();
    native String storedNote();
    native boolean getRepeats();
}
enum EntryKind { Income, Expense }
