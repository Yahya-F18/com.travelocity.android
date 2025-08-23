package com.expedia.bookings.data.travelgraph;

import kotlin.Metadata;

/* compiled from: TravelGraphOfferSummary.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphOfferSummary;", "", "<init>", "()V", "bestOffer", "Lcom/expedia/bookings/data/travelgraph/TravelGraphOffer;", "getBestOffer", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphOffer;", "setBestOffer", "(Lcom/expedia/bookings/data/travelgraph/TravelGraphOffer;)V", "cheapestOffer", "getCheapestOffer", "setCheapestOffer", "shortestOffer", "getShortestOffer", "setShortestOffer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TravelGraphOfferSummary {
    private TravelGraphOffer bestOffer;
    private TravelGraphOffer cheapestOffer;
    private TravelGraphOffer shortestOffer;

    public final TravelGraphOffer getBestOffer() {
        return this.bestOffer;
    }

    public final TravelGraphOffer getCheapestOffer() {
        return this.cheapestOffer;
    }

    public final TravelGraphOffer getShortestOffer() {
        return this.shortestOffer;
    }

    public final void setBestOffer(TravelGraphOffer travelGraphOffer) {
        this.bestOffer = travelGraphOffer;
    }

    public final void setCheapestOffer(TravelGraphOffer travelGraphOffer) {
        this.cheapestOffer = travelGraphOffer;
    }

    public final void setShortestOffer(TravelGraphOffer travelGraphOffer) {
        this.shortestOffer = travelGraphOffer;
    }
}
