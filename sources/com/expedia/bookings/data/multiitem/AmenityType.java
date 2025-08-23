package com.expedia.bookings.data.multiitem;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AmenityType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/AmenityType;", "", "<init>", "(Ljava/lang/String;I)V", "FREE_BREAKFAST", "BREAKFAST_SURCHARGE", "FREE_INTERNET", "INTERNET_SURCHARGE", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AmenityType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AmenityType[] $VALUES;
    public static final AmenityType FREE_BREAKFAST = new AmenityType("FREE_BREAKFAST", 0);
    public static final AmenityType BREAKFAST_SURCHARGE = new AmenityType("BREAKFAST_SURCHARGE", 1);
    public static final AmenityType FREE_INTERNET = new AmenityType("FREE_INTERNET", 2);
    public static final AmenityType INTERNET_SURCHARGE = new AmenityType("INTERNET_SURCHARGE", 3);

    private static final /* synthetic */ AmenityType[] $values() {
        return new AmenityType[]{FREE_BREAKFAST, BREAKFAST_SURCHARGE, FREE_INTERNET, INTERNET_SURCHARGE};
    }

    static {
        AmenityType[] amenityTypeArr$values = $values();
        $VALUES = amenityTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(amenityTypeArr$values);
    }

    private AmenityType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<AmenityType> getEntries() {
        return $ENTRIES;
    }

    public static AmenityType valueOf(String str) {
        return (AmenityType) Enum.valueOf(AmenityType.class, str);
    }

    public static AmenityType[] values() {
        return (AmenityType[]) $VALUES.clone();
    }
}
