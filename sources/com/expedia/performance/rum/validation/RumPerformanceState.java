package com.expedia.performance.rum.validation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RumPerformanceStateMachine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/performance/rum/validation/RumPerformanceState;", "", "<init>", "(Ljava/lang/String;I)V", "PRE_LOAD", "INITIAL_LOAD", "POST_LOAD", "END", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class RumPerformanceState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RumPerformanceState[] $VALUES;
    public static final RumPerformanceState PRE_LOAD = new RumPerformanceState("PRE_LOAD", 0);
    public static final RumPerformanceState INITIAL_LOAD = new RumPerformanceState("INITIAL_LOAD", 1);
    public static final RumPerformanceState POST_LOAD = new RumPerformanceState("POST_LOAD", 2);
    public static final RumPerformanceState END = new RumPerformanceState("END", 3);

    private static final /* synthetic */ RumPerformanceState[] $values() {
        return new RumPerformanceState[]{PRE_LOAD, INITIAL_LOAD, POST_LOAD, END};
    }

    static {
        RumPerformanceState[] rumPerformanceStateArr$values = $values();
        $VALUES = rumPerformanceStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(rumPerformanceStateArr$values);
    }

    private RumPerformanceState(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<RumPerformanceState> getEntries() {
        return $ENTRIES;
    }

    public static RumPerformanceState valueOf(String str) {
        return (RumPerformanceState) Enum.valueOf(RumPerformanceState.class, str);
    }

    public static RumPerformanceState[] values() {
        return (RumPerformanceState[]) $VALUES.clone();
    }
}
