package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ItinCar.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/CarMessageCode;", "", "<init>", "(Ljava/lang/String;I)V", "SUPPLIER_LOCATION_SHUT_DOWN", "UNKNOWN", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarMessageCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CarMessageCode[] $VALUES;

    @InterfaceC55851c("SupplierLocationShutDown")
    public static final CarMessageCode SUPPLIER_LOCATION_SHUT_DOWN = new CarMessageCode("SUPPLIER_LOCATION_SHUT_DOWN", 0);
    public static final CarMessageCode UNKNOWN = new CarMessageCode("UNKNOWN", 1);

    private static final /* synthetic */ CarMessageCode[] $values() {
        return new CarMessageCode[]{SUPPLIER_LOCATION_SHUT_DOWN, UNKNOWN};
    }

    static {
        CarMessageCode[] carMessageCodeArr$values = $values();
        $VALUES = carMessageCodeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(carMessageCodeArr$values);
    }

    private CarMessageCode(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<CarMessageCode> getEntries() {
        return $ENTRIES;
    }

    public static CarMessageCode valueOf(String str) {
        return (CarMessageCode) Enum.valueOf(CarMessageCode.class, str);
    }

    public static CarMessageCode[] values() {
        return (CarMessageCode[]) $VALUES.clone();
    }
}
