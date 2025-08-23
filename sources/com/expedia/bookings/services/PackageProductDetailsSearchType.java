package com.expedia.bookings.services;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PackageProductDetailsSearchType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/services/PackageProductDetailsSearchType;", "", "<init>", "(Ljava/lang/String;I)V", "MultiItemHotelDetails", "MultiItemOutboundFlightDetails", "MultiItemInboundFlightDetails", "MultiItemRateDetails", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PackageProductDetailsSearchType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PackageProductDetailsSearchType[] $VALUES;
    public static final PackageProductDetailsSearchType MultiItemHotelDetails = new PackageProductDetailsSearchType("MultiItemHotelDetails", 0);
    public static final PackageProductDetailsSearchType MultiItemOutboundFlightDetails = new PackageProductDetailsSearchType("MultiItemOutboundFlightDetails", 1);
    public static final PackageProductDetailsSearchType MultiItemInboundFlightDetails = new PackageProductDetailsSearchType("MultiItemInboundFlightDetails", 2);
    public static final PackageProductDetailsSearchType MultiItemRateDetails = new PackageProductDetailsSearchType("MultiItemRateDetails", 3);

    private static final /* synthetic */ PackageProductDetailsSearchType[] $values() {
        return new PackageProductDetailsSearchType[]{MultiItemHotelDetails, MultiItemOutboundFlightDetails, MultiItemInboundFlightDetails, MultiItemRateDetails};
    }

    static {
        PackageProductDetailsSearchType[] packageProductDetailsSearchTypeArr$values = $values();
        $VALUES = packageProductDetailsSearchTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(packageProductDetailsSearchTypeArr$values);
    }

    private PackageProductDetailsSearchType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<PackageProductDetailsSearchType> getEntries() {
        return $ENTRIES;
    }

    public static PackageProductDetailsSearchType valueOf(String str) {
        return (PackageProductDetailsSearchType) Enum.valueOf(PackageProductDetailsSearchType.class, str);
    }

    public static PackageProductDetailsSearchType[] values() {
        return (PackageProductDetailsSearchType[]) $VALUES.clone();
    }
}
