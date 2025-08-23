package com.expedia.bookings.log;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoggingFragmentLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/log/LoggingFragmentLifecycleCallbacks;", "Landroidx/fragment/app/FragmentManager$l;", "Lcom/expedia/bookings/log/LogStateUseCase;", "logStateUseCase", "<init>", "(Lcom/expedia/bookings/log/LogStateUseCase;)V", "Lcom/expedia/bookings/log/LoggingFragmentLifecycleCallbacks$State;", "state", "Landroidx/fragment/app/Fragment;", PhoneLaunchActivity.TAG, "", "log", "(Lcom/expedia/bookings/log/LoggingFragmentLifecycleCallbacks$State;Landroidx/fragment/app/Fragment;)V", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroid/os/Bundle;", "savedInstanceState", "onFragmentCreated", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/os/Bundle;)V", "onFragmentResumed", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V", "onFragmentStarted", "onFragmentPaused", "onFragmentStopped", "onFragmentDestroyed", "Lcom/expedia/bookings/log/LogStateUseCase;", "Companion", "State", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LoggingFragmentLifecycleCallbacks extends FragmentManager.AbstractC3984l {

    @NotNull
    private static final String FRAGMENT = "Fragment";

    @NotNull
    private final LogStateUseCase logStateUseCase;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: LoggingFragmentLifecycleCallbacks.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/log/LoggingFragmentLifecycleCallbacks$Companion;", "", "<init>", "()V", "FRAGMENT", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: LoggingFragmentLifecycleCallbacks.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/log/LoggingFragmentLifecycleCallbacks$State;", "", "<init>", "(Ljava/lang/String;I)V", "CREATED", "RESUMED", "STARTED", "PAUSED", "STOPPED", "DESTROYED", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State CREATED = new State("CREATED", 0);
        public static final State RESUMED = new State("RESUMED", 1);
        public static final State STARTED = new State("STARTED", 2);
        public static final State PAUSED = new State("PAUSED", 3);
        public static final State STOPPED = new State("STOPPED", 4);
        public static final State DESTROYED = new State("DESTROYED", 5);

        private static final /* synthetic */ State[] $values() {
            return new State[]{CREATED, RESUMED, STARTED, PAUSED, STOPPED, DESTROYED};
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

    public LoggingFragmentLifecycleCallbacks(@NotNull LogStateUseCase logStateUseCase) {
        Intrinsics.checkNotNullParameter(logStateUseCase, "logStateUseCase");
        this.logStateUseCase = logStateUseCase;
    }

    private final void log(State state, Fragment f14) {
        LogStateUseCase logStateUseCase = this.logStateUseCase;
        String strName = state.name();
        String canonicalName = f14.getClass().getCanonicalName();
        if (canonicalName == null) {
            canonicalName = f14.getClass().getName();
        }
        Intrinsics.m123812g(canonicalName);
        logStateUseCase.invoke(FRAGMENT, strName, canonicalName, String.valueOf(f14.hashCode()));
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentCreated(@NotNull FragmentManager fm4, @NotNull Fragment f14, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        log(State.CREATED, f14);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentDestroyed(@NotNull FragmentManager fm4, @NotNull Fragment f14) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        log(State.DESTROYED, f14);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentPaused(@NotNull FragmentManager fm4, @NotNull Fragment f14) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        log(State.PAUSED, f14);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentResumed(@NotNull FragmentManager fm4, @NotNull Fragment f14) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        log(State.RESUMED, f14);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentStarted(@NotNull FragmentManager fm4, @NotNull Fragment f14) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        log(State.STARTED, f14);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentStopped(@NotNull FragmentManager fm4, @NotNull Fragment f14) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        log(State.STOPPED, f14);
    }
}
