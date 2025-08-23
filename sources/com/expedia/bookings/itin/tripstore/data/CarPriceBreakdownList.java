package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinCar.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownList;", "", "totalPrice", "Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownTotalPrice;", "priceBreakdownMap", "Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownMap;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownTotalPrice;Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownMap;)V", "getTotalPrice", "()Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownTotalPrice;", "getPriceBreakdownMap", "()Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownMap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CarPriceBreakdownList {
    private final CarPriceBreakdownMap priceBreakdownMap;
    private final CarPriceBreakdownTotalPrice totalPrice;

    public CarPriceBreakdownList(CarPriceBreakdownTotalPrice carPriceBreakdownTotalPrice, CarPriceBreakdownMap carPriceBreakdownMap) {
        this.totalPrice = carPriceBreakdownTotalPrice;
        this.priceBreakdownMap = carPriceBreakdownMap;
    }

    public static /* synthetic */ CarPriceBreakdownList copy$default(CarPriceBreakdownList carPriceBreakdownList, CarPriceBreakdownTotalPrice carPriceBreakdownTotalPrice, CarPriceBreakdownMap carPriceBreakdownMap, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            carPriceBreakdownTotalPrice = carPriceBreakdownList.totalPrice;
        }
        if ((i14 & 2) != 0) {
            carPriceBreakdownMap = carPriceBreakdownList.priceBreakdownMap;
        }
        return carPriceBreakdownList.copy(carPriceBreakdownTotalPrice, carPriceBreakdownMap);
    }

    /* renamed from: component1, reason: from getter */
    public final CarPriceBreakdownTotalPrice getTotalPrice() {
        return this.totalPrice;
    }

    /* renamed from: component2, reason: from getter */
    public final CarPriceBreakdownMap getPriceBreakdownMap() {
        return this.priceBreakdownMap;
    }

    @NotNull
    public final CarPriceBreakdownList copy(CarPriceBreakdownTotalPrice totalPrice, CarPriceBreakdownMap priceBreakdownMap) {
        return new CarPriceBreakdownList(totalPrice, priceBreakdownMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarPriceBreakdownList)) {
            return false;
        }
        CarPriceBreakdownList carPriceBreakdownList = (CarPriceBreakdownList) other;
        return Intrinsics.m123810e(this.totalPrice, carPriceBreakdownList.totalPrice) && Intrinsics.m123810e(this.priceBreakdownMap, carPriceBreakdownList.priceBreakdownMap);
    }

    public final CarPriceBreakdownMap getPriceBreakdownMap() {
        return this.priceBreakdownMap;
    }

    public final CarPriceBreakdownTotalPrice getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        CarPriceBreakdownTotalPrice carPriceBreakdownTotalPrice = this.totalPrice;
        int iHashCode = (carPriceBreakdownTotalPrice == null ? 0 : carPriceBreakdownTotalPrice.hashCode()) * 31;
        CarPriceBreakdownMap carPriceBreakdownMap = this.priceBreakdownMap;
        return iHashCode + (carPriceBreakdownMap != null ? carPriceBreakdownMap.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarPriceBreakdownList(totalPrice=" + this.totalPrice + ", priceBreakdownMap=" + this.priceBreakdownMap + ")";
    }
}
