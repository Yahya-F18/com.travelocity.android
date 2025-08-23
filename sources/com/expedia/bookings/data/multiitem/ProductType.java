package com.expedia.bookings.data.multiitem;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/ProductType;", "", "<init>", "(Ljava/lang/String;I)V", "Unknown", "Air", "Hotel", "MultiItem", "Car", "CarError", "Package", "Train", "DestinationService", "LegacyActivity", "Insurance", "Bundle", "Cruise", "ExternalCruise", "StandAloneActivity", "Rail", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProductType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProductType[] $VALUES;
    public static final ProductType Unknown = new ProductType("Unknown", 0);
    public static final ProductType Air = new ProductType("Air", 1);
    public static final ProductType Hotel = new ProductType("Hotel", 2);
    public static final ProductType MultiItem = new ProductType("MultiItem", 3);
    public static final ProductType Car = new ProductType("Car", 4);
    public static final ProductType CarError = new ProductType("CarError", 5);
    public static final ProductType Package = new ProductType("Package", 6);
    public static final ProductType Train = new ProductType("Train", 7);
    public static final ProductType DestinationService = new ProductType("DestinationService", 8);
    public static final ProductType LegacyActivity = new ProductType("LegacyActivity", 9);
    public static final ProductType Insurance = new ProductType("Insurance", 10);
    public static final ProductType Bundle = new ProductType("Bundle", 11);
    public static final ProductType Cruise = new ProductType("Cruise", 12);
    public static final ProductType ExternalCruise = new ProductType("ExternalCruise", 13);
    public static final ProductType StandAloneActivity = new ProductType("StandAloneActivity", 14);
    public static final ProductType Rail = new ProductType("Rail", 15);

    private static final /* synthetic */ ProductType[] $values() {
        return new ProductType[]{Unknown, Air, Hotel, MultiItem, Car, CarError, Package, Train, DestinationService, LegacyActivity, Insurance, Bundle, Cruise, ExternalCruise, StandAloneActivity, Rail};
    }

    static {
        ProductType[] productTypeArr$values = $values();
        $VALUES = productTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(productTypeArr$values);
    }

    private ProductType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ProductType> getEntries() {
        return $ENTRIES;
    }

    public static ProductType valueOf(String str) {
        return (ProductType) Enum.valueOf(ProductType.class, str);
    }

    public static ProductType[] values() {
        return (ProductType[]) $VALUES.clone();
    }
}
