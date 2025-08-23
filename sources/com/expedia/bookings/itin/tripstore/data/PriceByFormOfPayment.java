package com.expedia.bookings.itin.tripstore.data;

import com.expedia.cars.utils.CarsRentalLocationTestingTags;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/PriceByFormOfPayment;", "", "points", "Lcom/expedia/bookings/itin/tripstore/data/Points;", "creditCard", "Lcom/expedia/bookings/itin/tripstore/data/CreditCard;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/Points;Lcom/expedia/bookings/itin/tripstore/data/CreditCard;)V", "getPoints", "()Lcom/expedia/bookings/itin/tripstore/data/Points;", "getCreditCard", "()Lcom/expedia/bookings/itin/tripstore/data/CreditCard;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PriceByFormOfPayment {

    @InterfaceC55851c(CarsRentalLocationTestingTags.RENTAL_CREDIT_CARD_TAG)
    private final CreditCard creditCard;

    @InterfaceC55851c("Points")
    private final Points points;

    public PriceByFormOfPayment(Points points, CreditCard creditCard) {
        this.points = points;
        this.creditCard = creditCard;
    }

    public static /* synthetic */ PriceByFormOfPayment copy$default(PriceByFormOfPayment priceByFormOfPayment, Points points, CreditCard creditCard, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            points = priceByFormOfPayment.points;
        }
        if ((i14 & 2) != 0) {
            creditCard = priceByFormOfPayment.creditCard;
        }
        return priceByFormOfPayment.copy(points, creditCard);
    }

    /* renamed from: component1, reason: from getter */
    public final Points getPoints() {
        return this.points;
    }

    /* renamed from: component2, reason: from getter */
    public final CreditCard getCreditCard() {
        return this.creditCard;
    }

    @NotNull
    public final PriceByFormOfPayment copy(Points points, CreditCard creditCard) {
        return new PriceByFormOfPayment(points, creditCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceByFormOfPayment)) {
            return false;
        }
        PriceByFormOfPayment priceByFormOfPayment = (PriceByFormOfPayment) other;
        return Intrinsics.m123810e(this.points, priceByFormOfPayment.points) && Intrinsics.m123810e(this.creditCard, priceByFormOfPayment.creditCard);
    }

    public final CreditCard getCreditCard() {
        return this.creditCard;
    }

    public final Points getPoints() {
        return this.points;
    }

    public int hashCode() {
        Points points = this.points;
        int iHashCode = (points == null ? 0 : points.hashCode()) * 31;
        CreditCard creditCard = this.creditCard;
        return iHashCode + (creditCard != null ? creditCard.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceByFormOfPayment(points=" + this.points + ", creditCard=" + this.creditCard + ")";
    }
}
