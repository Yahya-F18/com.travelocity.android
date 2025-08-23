package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ItinFlight.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/PassengerCategory;", "", "<init>", "(Ljava/lang/String;I)V", "ADULT", "SENIOR", "CHILD", "INFANT_IN_LAP", "INFANT_IN_SEAT", "ADULT_EXEMPT", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PassengerCategory {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PassengerCategory[] $VALUES;
    public static final PassengerCategory ADULT = new PassengerCategory("ADULT", 0);
    public static final PassengerCategory SENIOR = new PassengerCategory("SENIOR", 1);
    public static final PassengerCategory CHILD = new PassengerCategory("CHILD", 2);
    public static final PassengerCategory INFANT_IN_LAP = new PassengerCategory("INFANT_IN_LAP", 3);
    public static final PassengerCategory INFANT_IN_SEAT = new PassengerCategory("INFANT_IN_SEAT", 4);
    public static final PassengerCategory ADULT_EXEMPT = new PassengerCategory("ADULT_EXEMPT", 5);

    private static final /* synthetic */ PassengerCategory[] $values() {
        return new PassengerCategory[]{ADULT, SENIOR, CHILD, INFANT_IN_LAP, INFANT_IN_SEAT, ADULT_EXEMPT};
    }

    static {
        PassengerCategory[] passengerCategoryArr$values = $values();
        $VALUES = passengerCategoryArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(passengerCategoryArr$values);
    }

    private PassengerCategory(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<PassengerCategory> getEntries() {
        return $ENTRIES;
    }

    public static PassengerCategory valueOf(String str) {
        return (PassengerCategory) Enum.valueOf(PassengerCategory.class, str);
    }

    public static PassengerCategory[] values() {
        return (PassengerCategory[]) $VALUES.clone();
    }
}
