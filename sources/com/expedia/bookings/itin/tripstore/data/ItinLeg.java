package com.expedia.bookings.itin.tripstore.data;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.utils.HotelDetailConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinFlight.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\nHÆ\u0003J©\u0001\u0010:\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020\nHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 ¨\u0006A"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/ItinLeg;", "", "segments", "", "Lcom/expedia/bookings/itin/tripstore/data/Flight;", "rules", "Lcom/expedia/bookings/itin/tripstore/data/FlightOrLegRules;", "legDepartureTime", "Lcom/expedia/bookings/itin/tripstore/data/ItinTime;", "sharableFlightLegURL", "", "departingAirport", "Lcom/expedia/bookings/itin/tripstore/data/AirportInfo;", "arrivalAirport", "airlineLogoURL", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "numberOfStops", "legArrivaltime", Constants.HOTEL_FILTER_AMENITIES_KEY, "Lcom/expedia/bookings/itin/tripstore/data/AmenityGroup;", "baggageFeeInfo", "Lcom/expedia/bookings/itin/tripstore/data/BaggageFeeInfo;", "legBannerText", "<init>", "(Ljava/util/List;Lcom/expedia/bookings/itin/tripstore/data/FlightOrLegRules;Lcom/expedia/bookings/itin/tripstore/data/ItinTime;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/AirportInfo;Lcom/expedia/bookings/itin/tripstore/data/AirportInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/ItinTime;Lcom/expedia/bookings/itin/tripstore/data/AmenityGroup;Lcom/expedia/bookings/itin/tripstore/data/BaggageFeeInfo;Ljava/lang/String;)V", "getSegments", "()Ljava/util/List;", "getRules", "()Lcom/expedia/bookings/itin/tripstore/data/FlightOrLegRules;", "getLegDepartureTime", "()Lcom/expedia/bookings/itin/tripstore/data/ItinTime;", "getSharableFlightLegURL", "()Ljava/lang/String;", "getDepartingAirport", "()Lcom/expedia/bookings/itin/tripstore/data/AirportInfo;", "getArrivalAirport", "getAirlineLogoURL", "getDuration", "getNumberOfStops", "getLegArrivaltime", "getAmenities", "()Lcom/expedia/bookings/itin/tripstore/data/AmenityGroup;", "getBaggageFeeInfo", "()Lcom/expedia/bookings/itin/tripstore/data/BaggageFeeInfo;", "getLegBannerText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ItinLeg {
    private final String airlineLogoURL;
    private final AmenityGroup amenities;
    private final AirportInfo arrivalAirport;
    private final BaggageFeeInfo baggageFeeInfo;
    private final AirportInfo departingAirport;
    private final String duration;
    private final ItinTime legArrivaltime;
    private final String legBannerText;
    private final ItinTime legDepartureTime;
    private final String numberOfStops;
    private final FlightOrLegRules rules;

    @NotNull
    private final List<Flight> segments;
    private final String sharableFlightLegURL;

    public ItinLeg(@NotNull List<Flight> segments, FlightOrLegRules flightOrLegRules, ItinTime itinTime, String str, AirportInfo airportInfo, AirportInfo airportInfo2, String str2, String str3, String str4, ItinTime itinTime2, AmenityGroup amenityGroup, BaggageFeeInfo baggageFeeInfo, String str5) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        this.segments = segments;
        this.rules = flightOrLegRules;
        this.legDepartureTime = itinTime;
        this.sharableFlightLegURL = str;
        this.departingAirport = airportInfo;
        this.arrivalAirport = airportInfo2;
        this.airlineLogoURL = str2;
        this.duration = str3;
        this.numberOfStops = str4;
        this.legArrivaltime = itinTime2;
        this.amenities = amenityGroup;
        this.baggageFeeInfo = baggageFeeInfo;
        this.legBannerText = str5;
    }

    public static /* synthetic */ ItinLeg copy$default(ItinLeg itinLeg, List list, FlightOrLegRules flightOrLegRules, ItinTime itinTime, String str, AirportInfo airportInfo, AirportInfo airportInfo2, String str2, String str3, String str4, ItinTime itinTime2, AmenityGroup amenityGroup, BaggageFeeInfo baggageFeeInfo, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = itinLeg.segments;
        }
        return itinLeg.copy(list, (i14 & 2) != 0 ? itinLeg.rules : flightOrLegRules, (i14 & 4) != 0 ? itinLeg.legDepartureTime : itinTime, (i14 & 8) != 0 ? itinLeg.sharableFlightLegURL : str, (i14 & 16) != 0 ? itinLeg.departingAirport : airportInfo, (i14 & 32) != 0 ? itinLeg.arrivalAirport : airportInfo2, (i14 & 64) != 0 ? itinLeg.airlineLogoURL : str2, (i14 & 128) != 0 ? itinLeg.duration : str3, (i14 & 256) != 0 ? itinLeg.numberOfStops : str4, (i14 & 512) != 0 ? itinLeg.legArrivaltime : itinTime2, (i14 & 1024) != 0 ? itinLeg.amenities : amenityGroup, (i14 & 2048) != 0 ? itinLeg.baggageFeeInfo : baggageFeeInfo, (i14 & 4096) != 0 ? itinLeg.legBannerText : str5);
    }

    @NotNull
    public final List<Flight> component1() {
        return this.segments;
    }

    /* renamed from: component10, reason: from getter */
    public final ItinTime getLegArrivaltime() {
        return this.legArrivaltime;
    }

    /* renamed from: component11, reason: from getter */
    public final AmenityGroup getAmenities() {
        return this.amenities;
    }

    /* renamed from: component12, reason: from getter */
    public final BaggageFeeInfo getBaggageFeeInfo() {
        return this.baggageFeeInfo;
    }

    /* renamed from: component13, reason: from getter */
    public final String getLegBannerText() {
        return this.legBannerText;
    }

    /* renamed from: component2, reason: from getter */
    public final FlightOrLegRules getRules() {
        return this.rules;
    }

    /* renamed from: component3, reason: from getter */
    public final ItinTime getLegDepartureTime() {
        return this.legDepartureTime;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSharableFlightLegURL() {
        return this.sharableFlightLegURL;
    }

    /* renamed from: component5, reason: from getter */
    public final AirportInfo getDepartingAirport() {
        return this.departingAirport;
    }

    /* renamed from: component6, reason: from getter */
    public final AirportInfo getArrivalAirport() {
        return this.arrivalAirport;
    }

    /* renamed from: component7, reason: from getter */
    public final String getAirlineLogoURL() {
        return this.airlineLogoURL;
    }

    /* renamed from: component8, reason: from getter */
    public final String getDuration() {
        return this.duration;
    }

    /* renamed from: component9, reason: from getter */
    public final String getNumberOfStops() {
        return this.numberOfStops;
    }

    @NotNull
    public final ItinLeg copy(@NotNull List<Flight> segments, FlightOrLegRules rules, ItinTime legDepartureTime, String sharableFlightLegURL, AirportInfo departingAirport, AirportInfo arrivalAirport, String airlineLogoURL, String duration, String numberOfStops, ItinTime legArrivaltime, AmenityGroup amenities, BaggageFeeInfo baggageFeeInfo, String legBannerText) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        return new ItinLeg(segments, rules, legDepartureTime, sharableFlightLegURL, departingAirport, arrivalAirport, airlineLogoURL, duration, numberOfStops, legArrivaltime, amenities, baggageFeeInfo, legBannerText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItinLeg)) {
            return false;
        }
        ItinLeg itinLeg = (ItinLeg) other;
        return Intrinsics.m123810e(this.segments, itinLeg.segments) && Intrinsics.m123810e(this.rules, itinLeg.rules) && Intrinsics.m123810e(this.legDepartureTime, itinLeg.legDepartureTime) && Intrinsics.m123810e(this.sharableFlightLegURL, itinLeg.sharableFlightLegURL) && Intrinsics.m123810e(this.departingAirport, itinLeg.departingAirport) && Intrinsics.m123810e(this.arrivalAirport, itinLeg.arrivalAirport) && Intrinsics.m123810e(this.airlineLogoURL, itinLeg.airlineLogoURL) && Intrinsics.m123810e(this.duration, itinLeg.duration) && Intrinsics.m123810e(this.numberOfStops, itinLeg.numberOfStops) && Intrinsics.m123810e(this.legArrivaltime, itinLeg.legArrivaltime) && Intrinsics.m123810e(this.amenities, itinLeg.amenities) && Intrinsics.m123810e(this.baggageFeeInfo, itinLeg.baggageFeeInfo) && Intrinsics.m123810e(this.legBannerText, itinLeg.legBannerText);
    }

    public final String getAirlineLogoURL() {
        return this.airlineLogoURL;
    }

    public final AmenityGroup getAmenities() {
        return this.amenities;
    }

    public final AirportInfo getArrivalAirport() {
        return this.arrivalAirport;
    }

    public final BaggageFeeInfo getBaggageFeeInfo() {
        return this.baggageFeeInfo;
    }

    public final AirportInfo getDepartingAirport() {
        return this.departingAirport;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final ItinTime getLegArrivaltime() {
        return this.legArrivaltime;
    }

    public final String getLegBannerText() {
        return this.legBannerText;
    }

    public final ItinTime getLegDepartureTime() {
        return this.legDepartureTime;
    }

    public final String getNumberOfStops() {
        return this.numberOfStops;
    }

    public final FlightOrLegRules getRules() {
        return this.rules;
    }

    @NotNull
    public final List<Flight> getSegments() {
        return this.segments;
    }

    public final String getSharableFlightLegURL() {
        return this.sharableFlightLegURL;
    }

    public int hashCode() {
        int iHashCode = this.segments.hashCode() * 31;
        FlightOrLegRules flightOrLegRules = this.rules;
        int iHashCode2 = (iHashCode + (flightOrLegRules == null ? 0 : flightOrLegRules.hashCode())) * 31;
        ItinTime itinTime = this.legDepartureTime;
        int iHashCode3 = (iHashCode2 + (itinTime == null ? 0 : itinTime.hashCode())) * 31;
        String str = this.sharableFlightLegURL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        AirportInfo airportInfo = this.departingAirport;
        int iHashCode5 = (iHashCode4 + (airportInfo == null ? 0 : airportInfo.hashCode())) * 31;
        AirportInfo airportInfo2 = this.arrivalAirport;
        int iHashCode6 = (iHashCode5 + (airportInfo2 == null ? 0 : airportInfo2.hashCode())) * 31;
        String str2 = this.airlineLogoURL;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.duration;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.numberOfStops;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ItinTime itinTime2 = this.legArrivaltime;
        int iHashCode10 = (iHashCode9 + (itinTime2 == null ? 0 : itinTime2.hashCode())) * 31;
        AmenityGroup amenityGroup = this.amenities;
        int iHashCode11 = (iHashCode10 + (amenityGroup == null ? 0 : amenityGroup.hashCode())) * 31;
        BaggageFeeInfo baggageFeeInfo = this.baggageFeeInfo;
        int iHashCode12 = (iHashCode11 + (baggageFeeInfo == null ? 0 : baggageFeeInfo.hashCode())) * 31;
        String str5 = this.legBannerText;
        return iHashCode12 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ItinLeg(segments=" + this.segments + ", rules=" + this.rules + ", legDepartureTime=" + this.legDepartureTime + ", sharableFlightLegURL=" + this.sharableFlightLegURL + ", departingAirport=" + this.departingAirport + ", arrivalAirport=" + this.arrivalAirport + ", airlineLogoURL=" + this.airlineLogoURL + ", duration=" + this.duration + ", numberOfStops=" + this.numberOfStops + ", legArrivaltime=" + this.legArrivaltime + ", amenities=" + this.amenities + ", baggageFeeInfo=" + this.baggageFeeInfo + ", legBannerText=" + this.legBannerText + ")";
    }
}
