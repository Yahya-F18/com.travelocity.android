package com.expedia.flights.pricedrop.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PdrpSelectedState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/flights/pricedrop/data/PdrpSelectedState;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_SELECTED", "SELECTED_GLOBAL", "SELECTED_LOCAL", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PdrpSelectedState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PdrpSelectedState[] $VALUES;
    public static final PdrpSelectedState NOT_SELECTED = new PdrpSelectedState("NOT_SELECTED", 0);
    public static final PdrpSelectedState SELECTED_GLOBAL = new PdrpSelectedState("SELECTED_GLOBAL", 1);
    public static final PdrpSelectedState SELECTED_LOCAL = new PdrpSelectedState("SELECTED_LOCAL", 2);

    private static final /* synthetic */ PdrpSelectedState[] $values() {
        return new PdrpSelectedState[]{NOT_SELECTED, SELECTED_GLOBAL, SELECTED_LOCAL};
    }

    static {
        PdrpSelectedState[] pdrpSelectedStateArr$values = $values();
        $VALUES = pdrpSelectedStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(pdrpSelectedStateArr$values);
    }

    private PdrpSelectedState(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<PdrpSelectedState> getEntries() {
        return $ENTRIES;
    }

    public static PdrpSelectedState valueOf(String str) {
        return (PdrpSelectedState) Enum.valueOf(PdrpSelectedState.class, str);
    }

    public static PdrpSelectedState[] values() {
        return (PdrpSelectedState[]) $VALUES.clone();
    }
}
