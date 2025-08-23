package com.expedia.bookings.itin.tripstore.data;

import com.salesforce.marketingcloud.storage.p158db.C20311h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinLx.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016Jn\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/LxItinLocation;", "", "name1", "", "city", "addressLine1", "postalCode", "countryCode", "countrySubdivisionCode", C20311h.a.f69492b, "", C20311h.a.f69493c, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "getName1", "()Ljava/lang/String;", "getCity", "getAddressLine1", "getPostalCode", "getCountryCode", "getCountrySubdivisionCode", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)Lcom/expedia/bookings/itin/tripstore/data/LxItinLocation;", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LxItinLocation {
    private final String addressLine1;
    private final String city;
    private final String countryCode;
    private final String countrySubdivisionCode;
    private final Double latitude;
    private final Double longitude;
    private final String name1;
    private final String postalCode;

    public LxItinLocation(String str, String str2, String str3, String str4, String str5, String str6, Double d14, Double d15) {
        this.name1 = str;
        this.city = str2;
        this.addressLine1 = str3;
        this.postalCode = str4;
        this.countryCode = str5;
        this.countrySubdivisionCode = str6;
        this.latitude = d14;
        this.longitude = d15;
    }

    public static /* synthetic */ LxItinLocation copy$default(LxItinLocation lxItinLocation, String str, String str2, String str3, String str4, String str5, String str6, Double d14, Double d15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = lxItinLocation.name1;
        }
        if ((i14 & 2) != 0) {
            str2 = lxItinLocation.city;
        }
        if ((i14 & 4) != 0) {
            str3 = lxItinLocation.addressLine1;
        }
        if ((i14 & 8) != 0) {
            str4 = lxItinLocation.postalCode;
        }
        if ((i14 & 16) != 0) {
            str5 = lxItinLocation.countryCode;
        }
        if ((i14 & 32) != 0) {
            str6 = lxItinLocation.countrySubdivisionCode;
        }
        if ((i14 & 64) != 0) {
            d14 = lxItinLocation.latitude;
        }
        if ((i14 & 128) != 0) {
            d15 = lxItinLocation.longitude;
        }
        Double d16 = d14;
        Double d17 = d15;
        String str7 = str5;
        String str8 = str6;
        return lxItinLocation.copy(str, str2, str3, str4, str7, str8, d16, d17);
    }

    /* renamed from: component1, reason: from getter */
    public final String getName1() {
        return this.name1;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAddressLine1() {
        return this.addressLine1;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCountrySubdivisionCode() {
        return this.countrySubdivisionCode;
    }

    /* renamed from: component7, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component8, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final LxItinLocation copy(String name1, String city, String addressLine1, String postalCode, String countryCode, String countrySubdivisionCode, Double latitude, Double longitude) {
        return new LxItinLocation(name1, city, addressLine1, postalCode, countryCode, countrySubdivisionCode, latitude, longitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LxItinLocation)) {
            return false;
        }
        LxItinLocation lxItinLocation = (LxItinLocation) other;
        return Intrinsics.m123810e(this.name1, lxItinLocation.name1) && Intrinsics.m123810e(this.city, lxItinLocation.city) && Intrinsics.m123810e(this.addressLine1, lxItinLocation.addressLine1) && Intrinsics.m123810e(this.postalCode, lxItinLocation.postalCode) && Intrinsics.m123810e(this.countryCode, lxItinLocation.countryCode) && Intrinsics.m123810e(this.countrySubdivisionCode, lxItinLocation.countrySubdivisionCode) && Intrinsics.m123810e(this.latitude, lxItinLocation.latitude) && Intrinsics.m123810e(this.longitude, lxItinLocation.longitude);
    }

    public final String getAddressLine1() {
        return this.addressLine1;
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

    public final String getName1() {
        return this.name1;
    }

    public final String getPostalCode() {
        return this.postalCode;
    }

    public int hashCode() {
        String str = this.name1;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.city;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.addressLine1;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.postalCode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.countryCode;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.countrySubdivisionCode;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d14 = this.latitude;
        int iHashCode7 = (iHashCode6 + (d14 == null ? 0 : d14.hashCode())) * 31;
        Double d15 = this.longitude;
        return iHashCode7 + (d15 != null ? d15.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LxItinLocation(name1=" + this.name1 + ", city=" + this.city + ", addressLine1=" + this.addressLine1 + ", postalCode=" + this.postalCode + ", countryCode=" + this.countryCode + ", countrySubdivisionCode=" + this.countrySubdivisionCode + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
    }
}
