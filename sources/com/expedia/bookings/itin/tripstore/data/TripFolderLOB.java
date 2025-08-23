package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripFolder.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFolderLOB;", "", "<init>", "(Ljava/lang/String;I)V", "HOTEL", "AIR", "CAR", "ACTIVITY", "RAIL", "CRUISE", "INSURANCE", "UNKNOWN", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripFolderLOB {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TripFolderLOB[] $VALUES;

    @InterfaceC55851c("Hotel")
    public static final TripFolderLOB HOTEL = new TripFolderLOB("HOTEL", 0);

    @InterfaceC55851c("Air")
    public static final TripFolderLOB AIR = new TripFolderLOB("AIR", 1);

    @InterfaceC55851c("Car")
    public static final TripFolderLOB CAR = new TripFolderLOB("CAR", 2);

    @InterfaceC55851c("Activity")
    public static final TripFolderLOB ACTIVITY = new TripFolderLOB("ACTIVITY", 3);

    @InterfaceC55851c("Rail")
    public static final TripFolderLOB RAIL = new TripFolderLOB("RAIL", 4);

    @InterfaceC55851c("Cruise")
    public static final TripFolderLOB CRUISE = new TripFolderLOB("CRUISE", 5);

    @InterfaceC55851c("Insurance")
    public static final TripFolderLOB INSURANCE = new TripFolderLOB("INSURANCE", 6);
    public static final TripFolderLOB UNKNOWN = new TripFolderLOB("UNKNOWN", 7);

    private static final /* synthetic */ TripFolderLOB[] $values() {
        return new TripFolderLOB[]{HOTEL, AIR, CAR, ACTIVITY, RAIL, CRUISE, INSURANCE, UNKNOWN};
    }

    static {
        TripFolderLOB[] tripFolderLOBArr$values = $values();
        $VALUES = tripFolderLOBArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(tripFolderLOBArr$values);
    }

    private TripFolderLOB(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<TripFolderLOB> getEntries() {
        return $ENTRIES;
    }

    public static TripFolderLOB valueOf(String str) {
        return (TripFolderLOB) Enum.valueOf(TripFolderLOB.class, str);
    }

    public static TripFolderLOB[] values() {
        return (TripFolderLOB[]) $VALUES.clone();
    }
}
