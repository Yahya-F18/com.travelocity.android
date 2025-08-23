package com.expedia.packages.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PackagesUdpHotelDetails.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/packages/data/PackagesUdpHotelDetailsDataType;", "", "<init>", "(Ljava/lang/String;I)V", "HEADER", "UIText", "RATING_REVIEW", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesUdpHotelDetailsDataType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PackagesUdpHotelDetailsDataType[] $VALUES;
    public static final PackagesUdpHotelDetailsDataType HEADER = new PackagesUdpHotelDetailsDataType("HEADER", 0);
    public static final PackagesUdpHotelDetailsDataType UIText = new PackagesUdpHotelDetailsDataType("UIText", 1);
    public static final PackagesUdpHotelDetailsDataType RATING_REVIEW = new PackagesUdpHotelDetailsDataType("RATING_REVIEW", 2);

    private static final /* synthetic */ PackagesUdpHotelDetailsDataType[] $values() {
        return new PackagesUdpHotelDetailsDataType[]{HEADER, UIText, RATING_REVIEW};
    }

    static {
        PackagesUdpHotelDetailsDataType[] packagesUdpHotelDetailsDataTypeArr$values = $values();
        $VALUES = packagesUdpHotelDetailsDataTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(packagesUdpHotelDetailsDataTypeArr$values);
    }

    private PackagesUdpHotelDetailsDataType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<PackagesUdpHotelDetailsDataType> getEntries() {
        return $ENTRIES;
    }

    public static PackagesUdpHotelDetailsDataType valueOf(String str) {
        return (PackagesUdpHotelDetailsDataType) Enum.valueOf(PackagesUdpHotelDetailsDataType.class, str);
    }

    public static PackagesUdpHotelDetailsDataType[] values() {
        return (PackagesUdpHotelDetailsDataType[]) $VALUES.clone();
    }
}
