package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ItinCar.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/CarCategory;", "", "<init>", "(Ljava/lang/String;I)V", "Mini", "Economy", "Compact", "Midsize", "Standard", "Fullsize", "Premium", "Luxury", "Special", "MiniElite", "EconomyElite", "CompactElite", "MidsizeElite", "StandardElite", "FullsizeElite", "PremiumElite", "LuxuryElite", "Oversize", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarCategory {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CarCategory[] $VALUES;
    public static final CarCategory Mini = new CarCategory("Mini", 0);
    public static final CarCategory Economy = new CarCategory("Economy", 1);
    public static final CarCategory Compact = new CarCategory("Compact", 2);
    public static final CarCategory Midsize = new CarCategory("Midsize", 3);
    public static final CarCategory Standard = new CarCategory("Standard", 4);
    public static final CarCategory Fullsize = new CarCategory("Fullsize", 5);
    public static final CarCategory Premium = new CarCategory("Premium", 6);
    public static final CarCategory Luxury = new CarCategory("Luxury", 7);
    public static final CarCategory Special = new CarCategory("Special", 8);
    public static final CarCategory MiniElite = new CarCategory("MiniElite", 9);
    public static final CarCategory EconomyElite = new CarCategory("EconomyElite", 10);
    public static final CarCategory CompactElite = new CarCategory("CompactElite", 11);
    public static final CarCategory MidsizeElite = new CarCategory("MidsizeElite", 12);
    public static final CarCategory StandardElite = new CarCategory("StandardElite", 13);
    public static final CarCategory FullsizeElite = new CarCategory("FullsizeElite", 14);
    public static final CarCategory PremiumElite = new CarCategory("PremiumElite", 15);
    public static final CarCategory LuxuryElite = new CarCategory("LuxuryElite", 16);
    public static final CarCategory Oversize = new CarCategory("Oversize", 17);

    private static final /* synthetic */ CarCategory[] $values() {
        return new CarCategory[]{Mini, Economy, Compact, Midsize, Standard, Fullsize, Premium, Luxury, Special, MiniElite, EconomyElite, CompactElite, MidsizeElite, StandardElite, FullsizeElite, PremiumElite, LuxuryElite, Oversize};
    }

    static {
        CarCategory[] carCategoryArr$values = $values();
        $VALUES = carCategoryArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(carCategoryArr$values);
    }

    private CarCategory(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<CarCategory> getEntries() {
        return $ENTRIES;
    }

    public static CarCategory valueOf(String str) {
        return (CarCategory) Enum.valueOf(CarCategory.class, str);
    }

    public static CarCategory[] values() {
        return (CarCategory[]) $VALUES.clone();
    }
}
