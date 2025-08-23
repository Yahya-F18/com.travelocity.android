package com.expedia.bookings.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TNSRegisterUserDeviceRequestBody.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JY\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/data/TNSFlight;", "", "airline", "", "arrival_date", "departure_date", "destination", "flight_no", "origin", "is_last", "", "itinId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getAirline", "()Ljava/lang/String;", "getArrival_date", "getDeparture_date", "getDestination", "getFlight_no", "getOrigin", "()Z", "getItinId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TNSFlight {

    @NotNull
    private final String airline;

    @NotNull
    private final String arrival_date;

    @NotNull
    private final String departure_date;

    @NotNull
    private final String destination;

    @NotNull
    private final String flight_no;
    private final boolean is_last;

    @NotNull
    private final String itinId;

    @NotNull
    private final String origin;

    public TNSFlight(@NotNull String airline, @NotNull String arrival_date, @NotNull String departure_date, @NotNull String destination, @NotNull String flight_no, @NotNull String origin, boolean z14, @NotNull String itinId) {
        Intrinsics.checkNotNullParameter(airline, "airline");
        Intrinsics.checkNotNullParameter(arrival_date, "arrival_date");
        Intrinsics.checkNotNullParameter(departure_date, "departure_date");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(flight_no, "flight_no");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(itinId, "itinId");
        this.airline = airline;
        this.arrival_date = arrival_date;
        this.departure_date = departure_date;
        this.destination = destination;
        this.flight_no = flight_no;
        this.origin = origin;
        this.is_last = z14;
        this.itinId = itinId;
    }

    public static /* synthetic */ TNSFlight copy$default(TNSFlight tNSFlight, String str, String str2, String str3, String str4, String str5, String str6, boolean z14, String str7, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tNSFlight.airline;
        }
        if ((i14 & 2) != 0) {
            str2 = tNSFlight.arrival_date;
        }
        if ((i14 & 4) != 0) {
            str3 = tNSFlight.departure_date;
        }
        if ((i14 & 8) != 0) {
            str4 = tNSFlight.destination;
        }
        if ((i14 & 16) != 0) {
            str5 = tNSFlight.flight_no;
        }
        if ((i14 & 32) != 0) {
            str6 = tNSFlight.origin;
        }
        if ((i14 & 64) != 0) {
            z14 = tNSFlight.is_last;
        }
        if ((i14 & 128) != 0) {
            str7 = tNSFlight.itinId;
        }
        boolean z15 = z14;
        String str8 = str7;
        String str9 = str5;
        String str10 = str6;
        return tNSFlight.copy(str, str2, str3, str4, str9, str10, z15, str8);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAirline() {
        return this.airline;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getArrival_date() {
        return this.arrival_date;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDeparture_date() {
        return this.departure_date;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getFlight_no() {
        return this.flight_no;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIs_last() {
        return this.is_last;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getItinId() {
        return this.itinId;
    }

    @NotNull
    public final TNSFlight copy(@NotNull String airline, @NotNull String arrival_date, @NotNull String departure_date, @NotNull String destination, @NotNull String flight_no, @NotNull String origin, boolean is_last, @NotNull String itinId) {
        Intrinsics.checkNotNullParameter(airline, "airline");
        Intrinsics.checkNotNullParameter(arrival_date, "arrival_date");
        Intrinsics.checkNotNullParameter(departure_date, "departure_date");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(flight_no, "flight_no");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(itinId, "itinId");
        return new TNSFlight(airline, arrival_date, departure_date, destination, flight_no, origin, is_last, itinId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TNSFlight)) {
            return false;
        }
        TNSFlight tNSFlight = (TNSFlight) other;
        return Intrinsics.m123810e(this.airline, tNSFlight.airline) && Intrinsics.m123810e(this.arrival_date, tNSFlight.arrival_date) && Intrinsics.m123810e(this.departure_date, tNSFlight.departure_date) && Intrinsics.m123810e(this.destination, tNSFlight.destination) && Intrinsics.m123810e(this.flight_no, tNSFlight.flight_no) && Intrinsics.m123810e(this.origin, tNSFlight.origin) && this.is_last == tNSFlight.is_last && Intrinsics.m123810e(this.itinId, tNSFlight.itinId);
    }

    @NotNull
    public final String getAirline() {
        return this.airline;
    }

    @NotNull
    public final String getArrival_date() {
        return this.arrival_date;
    }

    @NotNull
    public final String getDeparture_date() {
        return this.departure_date;
    }

    @NotNull
    public final String getDestination() {
        return this.destination;
    }

    @NotNull
    public final String getFlight_no() {
        return this.flight_no;
    }

    @NotNull
    public final String getItinId() {
        return this.itinId;
    }

    @NotNull
    public final String getOrigin() {
        return this.origin;
    }

    public int hashCode() {
        return (((((((((((((this.airline.hashCode() * 31) + this.arrival_date.hashCode()) * 31) + this.departure_date.hashCode()) * 31) + this.destination.hashCode()) * 31) + this.flight_no.hashCode()) * 31) + this.origin.hashCode()) * 31) + Boolean.hashCode(this.is_last)) * 31) + this.itinId.hashCode();
    }

    public final boolean is_last() {
        return this.is_last;
    }

    @NotNull
    public String toString() {
        return "TNSFlight(airline=" + this.airline + ", arrival_date=" + this.arrival_date + ", departure_date=" + this.departure_date + ", destination=" + this.destination + ", flight_no=" + this.flight_no + ", origin=" + this.origin + ", is_last=" + this.is_last + ", itinId=" + this.itinId + ")";
    }
}
