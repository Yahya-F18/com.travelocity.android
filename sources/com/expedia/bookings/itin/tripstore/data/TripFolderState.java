package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripFolder.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFolderState;", "", "<init>", "(Ljava/lang/String;I)V", "BOOKED", "CANCELLED", "SAVED", "PENDING", "UNBOOKED", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripFolderState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TripFolderState[] $VALUES;
    public static final TripFolderState BOOKED = new TripFolderState("BOOKED", 0);
    public static final TripFolderState CANCELLED = new TripFolderState("CANCELLED", 1);
    public static final TripFolderState SAVED = new TripFolderState("SAVED", 2);
    public static final TripFolderState PENDING = new TripFolderState("PENDING", 3);
    public static final TripFolderState UNBOOKED = new TripFolderState("UNBOOKED", 4);

    private static final /* synthetic */ TripFolderState[] $values() {
        return new TripFolderState[]{BOOKED, CANCELLED, SAVED, PENDING, UNBOOKED};
    }

    static {
        TripFolderState[] tripFolderStateArr$values = $values();
        $VALUES = tripFolderStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(tripFolderStateArr$values);
    }

    private TripFolderState(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<TripFolderState> getEntries() {
        return $ENTRIES;
    }

    public static TripFolderState valueOf(String str) {
        return (TripFolderState) Enum.valueOf(TripFolderState.class, str);
    }

    public static TripFolderState[] values() {
        return (TripFolderState[]) $VALUES.clone();
    }
}
