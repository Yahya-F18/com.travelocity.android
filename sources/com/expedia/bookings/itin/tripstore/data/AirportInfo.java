package com.expedia.bookings.itin.tripstore.data;

import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinFlight.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003Jh\u0010!\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\tHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/AirportInfo;", "", "terminalMaps", "", "Lcom/expedia/bookings/itin/tripstore/data/TerminalMap;", C20311h.a.f69492b, "", C20311h.a.f69493c, UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "", "city", "airportID", "countryCode", "<init>", "(Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTerminalMaps", "()Ljava/util/List;", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getCode", "()Ljava/lang/String;", "getCity", "getAirportID", "getCountryCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/itin/tripstore/data/AirportInfo;", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AirportInfo {
    private final String airportID;
    private final String city;
    private final String code;
    private final String countryCode;
    private final Double latitude;
    private final Double longitude;
    private final List<TerminalMap> terminalMaps;

    public AirportInfo(List<TerminalMap> list, Double d14, Double d15, String str, String str2, String str3, String str4) {
        this.terminalMaps = list;
        this.latitude = d14;
        this.longitude = d15;
        this.code = str;
        this.city = str2;
        this.airportID = str3;
        this.countryCode = str4;
    }

    public static /* synthetic */ AirportInfo copy$default(AirportInfo airportInfo, List list, Double d14, Double d15, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = airportInfo.terminalMaps;
        }
        if ((i14 & 2) != 0) {
            d14 = airportInfo.latitude;
        }
        if ((i14 & 4) != 0) {
            d15 = airportInfo.longitude;
        }
        if ((i14 & 8) != 0) {
            str = airportInfo.code;
        }
        if ((i14 & 16) != 0) {
            str2 = airportInfo.city;
        }
        if ((i14 & 32) != 0) {
            str3 = airportInfo.airportID;
        }
        if ((i14 & 64) != 0) {
            str4 = airportInfo.countryCode;
        }
        String str5 = str3;
        String str6 = str4;
        String str7 = str2;
        Double d16 = d15;
        return airportInfo.copy(list, d14, d16, str, str7, str5, str6);
    }

    public final List<TerminalMap> component1() {
        return this.terminalMaps;
    }

    /* renamed from: component2, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* renamed from: component6, reason: from getter */
    public final String getAirportID() {
        return this.airportID;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final AirportInfo copy(List<TerminalMap> terminalMaps, Double latitude, Double longitude, String code, String city, String airportID, String countryCode) {
        return new AirportInfo(terminalMaps, latitude, longitude, code, city, airportID, countryCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AirportInfo)) {
            return false;
        }
        AirportInfo airportInfo = (AirportInfo) other;
        return Intrinsics.m123810e(this.terminalMaps, airportInfo.terminalMaps) && Intrinsics.m123810e(this.latitude, airportInfo.latitude) && Intrinsics.m123810e(this.longitude, airportInfo.longitude) && Intrinsics.m123810e(this.code, airportInfo.code) && Intrinsics.m123810e(this.city, airportInfo.city) && Intrinsics.m123810e(this.airportID, airportInfo.airportID) && Intrinsics.m123810e(this.countryCode, airportInfo.countryCode);
    }

    public final String getAirportID() {
        return this.airportID;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final List<TerminalMap> getTerminalMaps() {
        return this.terminalMaps;
    }

    public int hashCode() {
        List<TerminalMap> list = this.terminalMaps;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Double d14 = this.latitude;
        int iHashCode2 = (iHashCode + (d14 == null ? 0 : d14.hashCode())) * 31;
        Double d15 = this.longitude;
        int iHashCode3 = (iHashCode2 + (d15 == null ? 0 : d15.hashCode())) * 31;
        String str = this.code;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.city;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.airportID;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.countryCode;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AirportInfo(terminalMaps=" + this.terminalMaps + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", code=" + this.code + ", city=" + this.city + ", airportID=" + this.airportID + ", countryCode=" + this.countryCode + ")";
    }
}
