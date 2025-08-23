package com.expedia.bookings.data.travelgraph;

import kotlin.Metadata;

/* compiled from: TravelGraphOfferSummary.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphOffer;", "", "<init>", "()V", "durationInMinutes", "", "getDurationInMinutes", "()Ljava/lang/Integer;", "setDurationInMinutes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "numberOfSeatsLeft", "getNumberOfSeatsLeft", "setNumberOfSeatsLeft", "offerToken", "", "getOfferToken", "()Ljava/lang/String;", "setOfferToken", "(Ljava/lang/String;)V", "pricePerPerson", "Lcom/expedia/bookings/data/travelgraph/TravelGraphPrice;", "getPricePerPerson", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphPrice;", "setPricePerPerson", "(Lcom/expedia/bookings/data/travelgraph/TravelGraphPrice;)V", "totalPrice", "getTotalPrice", "setTotalPrice", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TravelGraphOffer {
    private Integer durationInMinutes;
    private Integer numberOfSeatsLeft;
    private String offerToken;
    private TravelGraphPrice pricePerPerson;
    private TravelGraphPrice totalPrice;

    public final Integer getDurationInMinutes() {
        return this.durationInMinutes;
    }

    public final Integer getNumberOfSeatsLeft() {
        return this.numberOfSeatsLeft;
    }

    public final String getOfferToken() {
        return this.offerToken;
    }

    public final TravelGraphPrice getPricePerPerson() {
        return this.pricePerPerson;
    }

    public final TravelGraphPrice getTotalPrice() {
        return this.totalPrice;
    }

    public final void setDurationInMinutes(Integer num) {
        this.durationInMinutes = num;
    }

    public final void setNumberOfSeatsLeft(Integer num) {
        this.numberOfSeatsLeft = num;
    }

    public final void setOfferToken(String str) {
        this.offerToken = str;
    }

    public final void setPricePerPerson(TravelGraphPrice travelGraphPrice) {
        this.pricePerPerson = travelGraphPrice;
    }

    public final void setTotalPrice(TravelGraphPrice travelGraphPrice) {
        this.totalPrice = travelGraphPrice;
    }
}
