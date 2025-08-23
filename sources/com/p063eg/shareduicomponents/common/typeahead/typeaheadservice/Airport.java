package com.p063eg.shareduicomponents.common.typeahead.typeaheadservice;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Airport;", "", "airportCode", "", "airportId", "metrocode", "multicity", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAirportCode", "()Ljava/lang/String;", "getAirportId", "getMetrocode", "getMulticity", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class Airport {
    public static final int $stable = 0;
    private final String airportCode;
    private final String airportId;
    private final String metrocode;
    private final String multicity;

    public Airport() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ Airport copy$default(Airport airport, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = airport.airportCode;
        }
        if ((i14 & 2) != 0) {
            str2 = airport.airportId;
        }
        if ((i14 & 4) != 0) {
            str3 = airport.metrocode;
        }
        if ((i14 & 8) != 0) {
            str4 = airport.multicity;
        }
        return airport.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAirportCode() {
        return this.airportCode;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAirportId() {
        return this.airportId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getMetrocode() {
        return this.metrocode;
    }

    /* renamed from: component4, reason: from getter */
    public final String getMulticity() {
        return this.multicity;
    }

    @NotNull
    public final Airport copy(String airportCode, String airportId, String metrocode, String multicity) {
        return new Airport(airportCode, airportId, metrocode, multicity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Airport)) {
            return false;
        }
        Airport airport = (Airport) other;
        return Intrinsics.m123810e(this.airportCode, airport.airportCode) && Intrinsics.m123810e(this.airportId, airport.airportId) && Intrinsics.m123810e(this.metrocode, airport.metrocode) && Intrinsics.m123810e(this.multicity, airport.multicity);
    }

    public final String getAirportCode() {
        return this.airportCode;
    }

    public final String getAirportId() {
        return this.airportId;
    }

    public final String getMetrocode() {
        return this.metrocode;
    }

    public final String getMulticity() {
        return this.multicity;
    }

    public int hashCode() {
        String str = this.airportCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.airportId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.metrocode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.multicity;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Airport(airportCode=" + this.airportCode + ", airportId=" + this.airportId + ", metrocode=" + this.metrocode + ", multicity=" + this.multicity + ")";
    }

    public Airport(String str, String str2, String str3, String str4) {
        this.airportCode = str;
        this.airportId = str2;
        this.metrocode = str3;
        this.multicity = str4;
    }

    public /* synthetic */ Airport(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4);
    }
}
