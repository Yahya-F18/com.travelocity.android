package com.expedia.bookings.data.travelgraph;

import kotlin.Metadata;

/* compiled from: TravelGraphFlightSearchInfo.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\t¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphFlightInfo;", "", "<init>", "()V", "airportCode", "", "getAirportCode", "()Ljava/lang/String;", "setAirportCode", "(Ljava/lang/String;)V", "metroCode", "getMetroCode", "setMetroCode", "metroRegionName", "getMetroRegionName", "setMetroRegionName", "regionName", "getRegionName", "setRegionName", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TravelGraphFlightInfo {
    private String airportCode;
    private String metroCode;
    private String metroRegionName;
    private String regionName;

    public final String getAirportCode() {
        return this.airportCode;
    }

    public final String getMetroCode() {
        return this.metroCode;
    }

    public final String getMetroRegionName() {
        return this.metroRegionName;
    }

    public final String getRegionName() {
        return this.regionName;
    }

    public final void setAirportCode(String str) {
        this.airportCode = str;
    }

    public final void setMetroCode(String str) {
        this.metroCode = str;
    }

    public final void setMetroRegionName(String str) {
        this.metroRegionName = str;
    }

    public final void setRegionName(String str) {
        this.regionName = str;
    }
}
