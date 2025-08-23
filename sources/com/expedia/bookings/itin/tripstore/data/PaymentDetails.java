package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/PaymentDetails;", "", "localizedNetPricePaidForThisBooking", "", "priceByFormOfPayment", "Lcom/expedia/bookings/itin/tripstore/data/PriceByFormOfPayment;", "localisedTotalPriceForThisBooking", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/PriceByFormOfPayment;Ljava/lang/String;)V", "getLocalizedNetPricePaidForThisBooking", "()Ljava/lang/String;", "getPriceByFormOfPayment", "()Lcom/expedia/bookings/itin/tripstore/data/PriceByFormOfPayment;", "getLocalisedTotalPriceForThisBooking", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PaymentDetails {
    private final String localisedTotalPriceForThisBooking;
    private final String localizedNetPricePaidForThisBooking;
    private final PriceByFormOfPayment priceByFormOfPayment;

    public PaymentDetails(String str, PriceByFormOfPayment priceByFormOfPayment, String str2) {
        this.localizedNetPricePaidForThisBooking = str;
        this.priceByFormOfPayment = priceByFormOfPayment;
        this.localisedTotalPriceForThisBooking = str2;
    }

    public static /* synthetic */ PaymentDetails copy$default(PaymentDetails paymentDetails, String str, PriceByFormOfPayment priceByFormOfPayment, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = paymentDetails.localizedNetPricePaidForThisBooking;
        }
        if ((i14 & 2) != 0) {
            priceByFormOfPayment = paymentDetails.priceByFormOfPayment;
        }
        if ((i14 & 4) != 0) {
            str2 = paymentDetails.localisedTotalPriceForThisBooking;
        }
        return paymentDetails.copy(str, priceByFormOfPayment, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLocalizedNetPricePaidForThisBooking() {
        return this.localizedNetPricePaidForThisBooking;
    }

    /* renamed from: component2, reason: from getter */
    public final PriceByFormOfPayment getPriceByFormOfPayment() {
        return this.priceByFormOfPayment;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLocalisedTotalPriceForThisBooking() {
        return this.localisedTotalPriceForThisBooking;
    }

    @NotNull
    public final PaymentDetails copy(String localizedNetPricePaidForThisBooking, PriceByFormOfPayment priceByFormOfPayment, String localisedTotalPriceForThisBooking) {
        return new PaymentDetails(localizedNetPricePaidForThisBooking, priceByFormOfPayment, localisedTotalPriceForThisBooking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentDetails)) {
            return false;
        }
        PaymentDetails paymentDetails = (PaymentDetails) other;
        return Intrinsics.m123810e(this.localizedNetPricePaidForThisBooking, paymentDetails.localizedNetPricePaidForThisBooking) && Intrinsics.m123810e(this.priceByFormOfPayment, paymentDetails.priceByFormOfPayment) && Intrinsics.m123810e(this.localisedTotalPriceForThisBooking, paymentDetails.localisedTotalPriceForThisBooking);
    }

    public final String getLocalisedTotalPriceForThisBooking() {
        return this.localisedTotalPriceForThisBooking;
    }

    public final String getLocalizedNetPricePaidForThisBooking() {
        return this.localizedNetPricePaidForThisBooking;
    }

    public final PriceByFormOfPayment getPriceByFormOfPayment() {
        return this.priceByFormOfPayment;
    }

    public int hashCode() {
        String str = this.localizedNetPricePaidForThisBooking;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PriceByFormOfPayment priceByFormOfPayment = this.priceByFormOfPayment;
        int iHashCode2 = (iHashCode + (priceByFormOfPayment == null ? 0 : priceByFormOfPayment.hashCode())) * 31;
        String str2 = this.localisedTotalPriceForThisBooking;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentDetails(localizedNetPricePaidForThisBooking=" + this.localizedNetPricePaidForThisBooking + ", priceByFormOfPayment=" + this.priceByFormOfPayment + ", localisedTotalPriceForThisBooking=" + this.localisedTotalPriceForThisBooking + ")";
    }
}
