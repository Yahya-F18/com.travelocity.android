package com.expedia.flights.search;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SliceState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/flights/search/SliceState;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "LOADED", "ERROR", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SliceState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SliceState[] $VALUES;
    public static final SliceState LOADING = new SliceState("LOADING", 0);
    public static final SliceState LOADED = new SliceState("LOADED", 1);
    public static final SliceState ERROR = new SliceState("ERROR", 2);

    private static final /* synthetic */ SliceState[] $values() {
        return new SliceState[]{LOADING, LOADED, ERROR};
    }

    static {
        SliceState[] sliceStateArr$values = $values();
        $VALUES = sliceStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sliceStateArr$values);
    }

    private SliceState(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SliceState> getEntries() {
        return $ENTRIES;
    }

    public static SliceState valueOf(String str) {
        return (SliceState) Enum.valueOf(SliceState.class, str);
    }

    public static SliceState[] values() {
        return (SliceState[]) $VALUES.clone();
    }
}
