package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/InsuranceLineOfBusiness;", "", "<init>", "(Ljava/lang/String;I)V", "HOTEL", "AIR", "UNKNOWN", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class InsuranceLineOfBusiness {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InsuranceLineOfBusiness[] $VALUES;

    @InterfaceC55851c("Hotel")
    public static final InsuranceLineOfBusiness HOTEL = new InsuranceLineOfBusiness("HOTEL", 0);

    @InterfaceC55851c("Air")
    public static final InsuranceLineOfBusiness AIR = new InsuranceLineOfBusiness("AIR", 1);
    public static final InsuranceLineOfBusiness UNKNOWN = new InsuranceLineOfBusiness("UNKNOWN", 2);

    private static final /* synthetic */ InsuranceLineOfBusiness[] $values() {
        return new InsuranceLineOfBusiness[]{HOTEL, AIR, UNKNOWN};
    }

    static {
        InsuranceLineOfBusiness[] insuranceLineOfBusinessArr$values = $values();
        $VALUES = insuranceLineOfBusinessArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(insuranceLineOfBusinessArr$values);
    }

    private InsuranceLineOfBusiness(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<InsuranceLineOfBusiness> getEntries() {
        return $ENTRIES;
    }

    public static InsuranceLineOfBusiness valueOf(String str) {
        return (InsuranceLineOfBusiness) Enum.valueOf(InsuranceLineOfBusiness.class, str);
    }

    public static InsuranceLineOfBusiness[] values() {
        return (InsuranceLineOfBusiness[]) $VALUES.clone();
    }
}
