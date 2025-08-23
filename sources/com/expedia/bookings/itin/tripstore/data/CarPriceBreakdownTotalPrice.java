package com.expedia.bookings.itin.tripstore.data;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinCar.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownTotalPrice;", "", AppsFlyerConstants.PRICE, "Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownPrice;", "priceFormatted", "", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownPrice;Ljava/lang/String;)V", "getPrice", "()Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownPrice;", "getPriceFormatted", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CarPriceBreakdownTotalPrice {
    private final CarPriceBreakdownPrice price;
    private final String priceFormatted;

    public CarPriceBreakdownTotalPrice(CarPriceBreakdownPrice carPriceBreakdownPrice, String str) {
        this.price = carPriceBreakdownPrice;
        this.priceFormatted = str;
    }

    public static /* synthetic */ CarPriceBreakdownTotalPrice copy$default(CarPriceBreakdownTotalPrice carPriceBreakdownTotalPrice, CarPriceBreakdownPrice carPriceBreakdownPrice, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            carPriceBreakdownPrice = carPriceBreakdownTotalPrice.price;
        }
        if ((i14 & 2) != 0) {
            str = carPriceBreakdownTotalPrice.priceFormatted;
        }
        return carPriceBreakdownTotalPrice.copy(carPriceBreakdownPrice, str);
    }

    /* renamed from: component1, reason: from getter */
    public final CarPriceBreakdownPrice getPrice() {
        return this.price;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPriceFormatted() {
        return this.priceFormatted;
    }

    @NotNull
    public final CarPriceBreakdownTotalPrice copy(CarPriceBreakdownPrice price, String priceFormatted) {
        return new CarPriceBreakdownTotalPrice(price, priceFormatted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarPriceBreakdownTotalPrice)) {
            return false;
        }
        CarPriceBreakdownTotalPrice carPriceBreakdownTotalPrice = (CarPriceBreakdownTotalPrice) other;
        return Intrinsics.m123810e(this.price, carPriceBreakdownTotalPrice.price) && Intrinsics.m123810e(this.priceFormatted, carPriceBreakdownTotalPrice.priceFormatted);
    }

    public final CarPriceBreakdownPrice getPrice() {
        return this.price;
    }

    public final String getPriceFormatted() {
        return this.priceFormatted;
    }

    public int hashCode() {
        CarPriceBreakdownPrice carPriceBreakdownPrice = this.price;
        int iHashCode = (carPriceBreakdownPrice == null ? 0 : carPriceBreakdownPrice.hashCode()) * 31;
        String str = this.priceFormatted;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarPriceBreakdownTotalPrice(price=" + this.price + ", priceFormatted=" + this.priceFormatted + ")";
    }
}
