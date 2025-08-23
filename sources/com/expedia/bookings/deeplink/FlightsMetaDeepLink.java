package com.expedia.bookings.deeplink;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.data.flights.FlightSearchParams;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: FlightsMetaDeepLink.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010$\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R.\u0010\u001a\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001c\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0007\"\u0004\b#\u0010\t¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/FlightsMetaDeepLink;", "Lcom/expedia/bookings/deeplink/FlightDeepLink;", "<init>", "()V", "journeyIdentifier", "", "getJourneyIdentifier", "()Ljava/lang/String;", "setJourneyIdentifier", "(Ljava/lang/String;)V", AppsFlyerConstants.PRICE, "", "getPrice", "()Ljava/lang/Float;", "setPrice", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "currency", "getCurrency", "setCurrency", "tripType", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "getTripType", "()Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "setTripType", "(Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;)V", "trips", "", "", "getTrips", "()Ljava/util/List;", "setTrips", "(Ljava/util/List;)V", "piid", "getPiid", "setPiid", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FlightsMetaDeepLink extends FlightDeepLink {
    private String currency;
    private String journeyIdentifier;
    private String piid;
    private Float price;
    private FlightSearchParams.TripType tripType;
    private List<? extends Map<String, String>> trips;

    public final String getCurrency() {
        return this.currency;
    }

    public final String getJourneyIdentifier() {
        return this.journeyIdentifier;
    }

    public final String getPiid() {
        return this.piid;
    }

    public final Float getPrice() {
        return this.price;
    }

    @Override // com.expedia.bookings.deeplink.FlightDeepLink
    public FlightSearchParams.TripType getTripType() {
        return this.tripType;
    }

    public final List<Map<String, String>> getTrips() {
        return this.trips;
    }

    public final void setCurrency(String str) {
        this.currency = str;
    }

    public final void setJourneyIdentifier(String str) {
        this.journeyIdentifier = str;
    }

    public final void setPiid(String str) {
        this.piid = str;
    }

    public final void setPrice(Float f14) {
        this.price = f14;
    }

    @Override // com.expedia.bookings.deeplink.FlightDeepLink
    public void setTripType(FlightSearchParams.TripType tripType) {
        this.tripType = tripType;
    }

    public final void setTrips(List<? extends Map<String, String>> list) {
        this.trips = list;
    }
}
