package com.expedia.bookings.log;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.activity.NonInteractiveActivity;
import com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks;
import com.expedia.bookings.androidcommon.startup.EntryPoint;
import com.expedia.bookings.androidcommon.startup.EntryPointTracker;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.StartupTimeProvider;
import com.expedia.bookings.services.telemetry.ExternalTelemetryService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoggingActivityLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002'(B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001a\u0010 \u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\u001eH\u0016J \u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/log/LoggingActivityLifecycleCallbacks;", "Lcom/expedia/bookings/androidcommon/dagger/NoopActivityLifecycleCallbacks;", "logStateUseCase", "Lcom/expedia/bookings/log/LogStateUseCase;", "loggingFragmentLifecycleCallbacks", "Lcom/expedia/bookings/log/LoggingFragmentLifecycleCallbacks;", "checkIfShouldLogFragmentLifeCycleUseCase", "Lcom/expedia/bookings/log/CheckIfShouldLogFragmentLifeCycleUseCase;", "telemetryService", "Lcom/expedia/bookings/services/telemetry/ExternalTelemetryService;", "startupTimeProvider", "Lcom/expedia/bookings/androidcommon/utils/StartupTimeProvider;", "entryPointTracker", "Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;", "<init>", "(Lcom/expedia/bookings/log/LogStateUseCase;Lcom/expedia/bookings/log/LoggingFragmentLifecycleCallbacks;Lcom/expedia/bookings/log/CheckIfShouldLogFragmentLifeCycleUseCase;Lcom/expedia/bookings/services/telemetry/ExternalTelemetryService;Lcom/expedia/bookings/androidcommon/utils/StartupTimeProvider;Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;)V", "firstInteractiveActivityShown", "", "nonInteractiveActivities", "", "", "onActivityPaused", "", "activity", "Landroid/app/Activity;", "onActivityResumed", "onActivityStarted", "onActivityDestroyed", "onActivitySaveInstanceState", "outState", "Landroid/os/Bundle;", "onActivityStopped", "onActivityCreated", "savedInstanceState", "logState", "state", "Lcom/expedia/bookings/log/LoggingActivityLifecycleCallbacks$State;", "activityName", "hashCode", "Companion", "State", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class LoggingActivityLifecycleCallbacks extends NoopActivityLifecycleCallbacks {

    @NotNull
    private static final String ACTIVITY = "Activity";

    @NotNull
    private final CheckIfShouldLogFragmentLifeCycleUseCase checkIfShouldLogFragmentLifeCycleUseCase;

    @NotNull
    private final EntryPointTracker entryPointTracker;
    private boolean firstInteractiveActivityShown;

    @NotNull
    private final LogStateUseCase logStateUseCase;

    @NotNull
    private final LoggingFragmentLifecycleCallbacks loggingFragmentLifecycleCallbacks;

    @NotNull
    private final Set<String> nonInteractiveActivities;

    @NotNull
    private final StartupTimeProvider startupTimeProvider;

    @NotNull
    private final ExternalTelemetryService telemetryService;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: LoggingActivityLifecycleCallbacks.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/log/LoggingActivityLifecycleCallbacks$Companion;", "", "<init>", "()V", "ACTIVITY", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: LoggingActivityLifecycleCallbacks.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/log/LoggingActivityLifecycleCallbacks$State;", "", "<init>", "(Ljava/lang/String;I)V", "PAUSED", "RESUMED", "STARTED", "DESTROYED", "STOPPED", "CREATED", "SAVED_INSTANCE", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State PAUSED = new State("PAUSED", 0);
        public static final State RESUMED = new State("RESUMED", 1);
        public static final State STARTED = new State("STARTED", 2);
        public static final State DESTROYED = new State("DESTROYED", 3);
        public static final State STOPPED = new State("STOPPED", 4);
        public static final State CREATED = new State("CREATED", 5);
        public static final State SAVED_INSTANCE = new State("SAVED_INSTANCE", 6);

        private static final /* synthetic */ State[] $values() {
            return new State[]{PAUSED, RESUMED, STARTED, DESTROYED, STOPPED, CREATED, SAVED_INSTANCE};
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(stateArr$values);
        }

        private State(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public LoggingActivityLifecycleCallbacks(@NotNull LogStateUseCase logStateUseCase, @NotNull LoggingFragmentLifecycleCallbacks loggingFragmentLifecycleCallbacks, @NotNull CheckIfShouldLogFragmentLifeCycleUseCase checkIfShouldLogFragmentLifeCycleUseCase, @NotNull ExternalTelemetryService telemetryService, @NotNull StartupTimeProvider startupTimeProvider, @NotNull EntryPointTracker entryPointTracker) {
        Intrinsics.checkNotNullParameter(logStateUseCase, "logStateUseCase");
        Intrinsics.checkNotNullParameter(loggingFragmentLifecycleCallbacks, "loggingFragmentLifecycleCallbacks");
        Intrinsics.checkNotNullParameter(checkIfShouldLogFragmentLifeCycleUseCase, "checkIfShouldLogFragmentLifeCycleUseCase");
        Intrinsics.checkNotNullParameter(telemetryService, "telemetryService");
        Intrinsics.checkNotNullParameter(startupTimeProvider, "startupTimeProvider");
        Intrinsics.checkNotNullParameter(entryPointTracker, "entryPointTracker");
        this.logStateUseCase = logStateUseCase;
        this.loggingFragmentLifecycleCallbacks = loggingFragmentLifecycleCallbacks;
        this.checkIfShouldLogFragmentLifeCycleUseCase = checkIfShouldLogFragmentLifeCycleUseCase;
        this.telemetryService = telemetryService;
        this.startupTimeProvider = startupTimeProvider;
        this.entryPointTracker = entryPointTracker;
        EnumEntries<NonInteractiveActivity> entries = NonInteractiveActivity.getEntries();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(entries, 10));
        Iterator<NonInteractiveActivity> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getActivityName());
        }
        this.nonInteractiveActivities = CollectionsKt.m123362v1(arrayList);
    }

    private final void logState(State state, String activityName, String hashCode) {
        Log.m40552d("ACTIVITY_STATE", activityName + " " + state);
        this.logStateUseCase.invoke(ACTIVITY, state.name(), activityName, hashCode);
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String className = activity.getComponentName().getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        logState(State.CREATED, className, String.valueOf(activity.hashCode()));
        this.entryPointTracker.record(new EntryPoint.Activity(className, activity.getIntent()));
        if ((activity instanceof FragmentActivity) && this.checkIfShouldLogFragmentLifeCycleUseCase.invoke()) {
            ((FragmentActivity) activity).getSupportFragmentManager().m18183q1(this.loggingFragmentLifecycleCallbacks, true);
        }
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        State state = State.DESTROYED;
        String className = activity.getComponentName().getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        logState(state, className, String.valueOf(activity.hashCode()));
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        State state = State.PAUSED;
        String className = activity.getComponentName().getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        logState(state, className, String.valueOf(activity.hashCode()));
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String className = activity.getComponentName().getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        if (!this.firstInteractiveActivityShown && !this.nonInteractiveActivities.contains(className)) {
            this.firstInteractiveActivityShown = true;
            double dUptimeMillisSinceStartup = this.startupTimeProvider.uptimeMillisSinceStartup() / 1000.0d;
            ExternalTelemetryService.DefaultImpls.reportMetric$default(this.telemetryService, "firstInteractiveActivityShown", String.valueOf(dUptimeMillisSinceStartup), null, new Pair[]{TuplesKt.m122991a("activityName", className)}, 4, null);
            Log.m40552d("FIRST_INTERACTIVE_ACTIVITY", className + "; Time since startup: " + dUptimeMillisSinceStartup);
        }
        State state = State.RESUMED;
        String className2 = activity.getComponentName().getClassName();
        Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
        logState(state, className2, String.valueOf(activity.hashCode()));
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        State state = State.SAVED_INSTANCE;
        String className = activity.getComponentName().getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        logState(state, className, String.valueOf(activity.hashCode()));
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        State state = State.STARTED;
        String className = activity.getComponentName().getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        logState(state, className, String.valueOf(activity.hashCode()));
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        State state = State.STOPPED;
        String className = activity.getComponentName().getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        logState(state, className, String.valueOf(activity.hashCode()));
    }
}
