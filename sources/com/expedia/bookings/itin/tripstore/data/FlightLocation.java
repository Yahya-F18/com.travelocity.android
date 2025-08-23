package com.expedia.bookings.itin.tripstore.data;

import com.salesforce.marketingcloud.storage.p158db.C20311h;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinFlight.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003Jt\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/FlightLocation;", "", "airportCode", "", "city", "countryCode", "countrySubdivisionCode", C20311h.a.f69492b, "", C20311h.a.f69493c, "name", "terminalMaps", "", "Lcom/expedia/bookings/itin/tripstore/data/TerminalMap;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/util/List;)V", "getAirportCode", "()Ljava/lang/String;", "getCity", "getCountryCode", "getCountrySubdivisionCode", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getName", "getTerminalMaps", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/util/List;)Lcom/expedia/bookings/itin/tripstore/data/FlightLocation;", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FlightLocation {
    private final String airportCode;
    private final String city;
    private final String countryCode;
    private final String countrySubdivisionCode;
    private final Double latitude;
    private final Double longitude;
    private final String name;
    private final List<TerminalMap> terminalMaps;

    public FlightLocation(String str, String str2, String str3, String str4, Double d14, Double d15, String str5, List<TerminalMap> list) {
        this.airportCode = str;
        this.city = str2;
        this.countryCode = str3;
        this.countrySubdivisionCode = str4;
        this.latitude = d14;
        this.longitude = d15;
        this.name = str5;
        this.terminalMaps = list;
    }

    public static /* synthetic */ FlightLocation copy$default(FlightLocation flightLocation, String str, String str2, String str3, String str4, Double d14, Double d15, String str5, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flightLocation.airportCode;
        }
        if ((i14 & 2) != 0) {
            str2 = flightLocation.city;
        }
        if ((i14 & 4) != 0) {
            str3 = flightLocation.countryCode;
        }
        if ((i14 & 8) != 0) {
            str4 = flightLocation.countrySubdivisionCode;
        }
        if ((i14 & 16) != 0) {
            d14 = flightLocation.latitude;
        }
        if ((i14 & 32) != 0) {
            d15 = flightLocation.longitude;
        }
        if ((i14 & 64) != 0) {
            str5 = flightLocation.name;
        }
        if ((i14 & 128) != 0) {
            list = flightLocation.terminalMaps;
        }
        String str6 = str5;
        List list2 = list;
        Double d16 = d14;
        Double d17 = d15;
        return flightLocation.copy(str, str2, str3, str4, d16, d17, str6, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAirportCode() {
        return this.airportCode;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCountrySubdivisionCode() {
        return this.countrySubdivisionCode;
    }

    /* renamed from: component5, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component6, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* renamed from: component7, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<TerminalMap> component8() {
        return this.terminalMaps;
    }

    @NotNull
    public final FlightLocation copy(String airportCode, String city, String countryCode, String countrySubdivisionCode, Double latitude, Double longitude, String name, List<TerminalMap> terminalMaps) {
        return new FlightLocation(airportCode, city, countryCode, countrySubdivisionCode, latitude, longitude, name, terminalMaps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightLocation)) {
            return false;
        }
        FlightLocation flightLocation = (FlightLocation) other;
        return Intrinsics.m123810e(this.airportCode, flightLocation.airportCode) && Intrinsics.m123810e(this.city, flightLocation.city) && Intrinsics.m123810e(this.countryCode, flightLocation.countryCode) && Intrinsics.m123810e(this.countrySubdivisionCode, flightLocation.countrySubdivisionCode) && Intrinsics.m123810e(this.latitude, flightLocation.latitude) && Intrinsics.m123810e(this.longitude, flightLocation.longitude) && Intrinsics.m123810e(this.name, flightLocation.name) && Intrinsics.m123810e(this.terminalMaps, flightLocation.terminalMaps);
    }

    public final String getAirportCode() {
        return this.airportCode;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCountrySubdivisionCode() {
        return this.countrySubdivisionCode;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final String getName() {
        return this.name;
    }

    public final List<TerminalMap> getTerminalMaps() {
        return this.terminalMaps;
    }

    public int hashCode() {
        String str = this.airportCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.city;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.countryCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.countrySubdivisionCode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d14 = this.latitude;
        int iHashCode5 = (iHashCode4 + (d14 == null ? 0 : d14.hashCode())) * 31;
        Double d15 = this.longitude;
        int iHashCode6 = (iHashCode5 + (d15 == null ? 0 : d15.hashCode())) * 31;
        String str5 = this.name;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<TerminalMap> list = this.terminalMaps;
        return iHashCode7 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightLocation(airportCode=" + this.airportCode + ", city=" + this.city + ", countryCode=" + this.countryCode + ", countrySubdivisionCode=" + this.countrySubdivisionCode + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", name=" + this.name + ", terminalMaps=" + this.terminalMaps + ")";
    }
}
