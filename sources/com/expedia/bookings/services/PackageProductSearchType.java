package com.expedia.bookings.services;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PackageProductSearchType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/services/PackageProductSearchType;", "", "<init>", "(Ljava/lang/String;I)V", "MultiItemHotels", "MultiItemOutboundFlights", "MultiItemInboundFlights", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PackageProductSearchType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PackageProductSearchType[] $VALUES;
    public static final PackageProductSearchType MultiItemHotels = new PackageProductSearchType("MultiItemHotels", 0);
    public static final PackageProductSearchType MultiItemOutboundFlights = new PackageProductSearchType("MultiItemOutboundFlights", 1);
    public static final PackageProductSearchType MultiItemInboundFlights = new PackageProductSearchType("MultiItemInboundFlights", 2);

    private static final /* synthetic */ PackageProductSearchType[] $values() {
        return new PackageProductSearchType[]{MultiItemHotels, MultiItemOutboundFlights, MultiItemInboundFlights};
    }

    static {
        PackageProductSearchType[] packageProductSearchTypeArr$values = $values();
        $VALUES = packageProductSearchTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(packageProductSearchTypeArr$values);
    }

    private PackageProductSearchType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<PackageProductSearchType> getEntries() {
        return $ENTRIES;
    }

    public static PackageProductSearchType valueOf(String str) {
        return (PackageProductSearchType) Enum.valueOf(PackageProductSearchType.class, str);
    }

    public static PackageProductSearchType[] values() {
        return (PackageProductSearchType[]) $VALUES.clone();
    }
}
