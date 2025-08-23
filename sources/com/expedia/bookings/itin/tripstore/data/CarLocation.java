package com.expedia.bookings.itin.tripstore.data;

import com.salesforce.marketingcloud.storage.p158db.C20311h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinCar.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0086\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u000eHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001e¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/CarLocation;", "", "locationDescription", "", "cityName", "provinceStateName", "addressLine1", "postalCode", "countryCode", C20311h.a.f69492b, "", C20311h.a.f69493c, "locationCode", "regionId", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Integer;)V", "getLocationDescription", "()Ljava/lang/String;", "getCityName", "getProvinceStateName", "getAddressLine1", "getPostalCode", "getCountryCode", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getLocationCode", "getRegionId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Integer;)Lcom/expedia/bookings/itin/tripstore/data/CarLocation;", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CarLocation {
    private final String addressLine1;
    private final String cityName;
    private final String countryCode;
    private final Double latitude;
    private final String locationCode;
    private final String locationDescription;
    private final Double longitude;
    private final String postalCode;
    private final String provinceStateName;
    private final Integer regionId;

    public CarLocation(String str, String str2, String str3, String str4, String str5, String str6, Double d14, Double d15, String str7, Integer num) {
        this.locationDescription = str;
        this.cityName = str2;
        this.provinceStateName = str3;
        this.addressLine1 = str4;
        this.postalCode = str5;
        this.countryCode = str6;
        this.latitude = d14;
        this.longitude = d15;
        this.locationCode = str7;
        this.regionId = num;
    }

    public static /* synthetic */ CarLocation copy$default(CarLocation carLocation, String str, String str2, String str3, String str4, String str5, String str6, Double d14, Double d15, String str7, Integer num, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = carLocation.locationDescription;
        }
        if ((i14 & 2) != 0) {
            str2 = carLocation.cityName;
        }
        if ((i14 & 4) != 0) {
            str3 = carLocation.provinceStateName;
        }
        if ((i14 & 8) != 0) {
            str4 = carLocation.addressLine1;
        }
        if ((i14 & 16) != 0) {
            str5 = carLocation.postalCode;
        }
        if ((i14 & 32) != 0) {
            str6 = carLocation.countryCode;
        }
        if ((i14 & 64) != 0) {
            d14 = carLocation.latitude;
        }
        if ((i14 & 128) != 0) {
            d15 = carLocation.longitude;
        }
        if ((i14 & 256) != 0) {
            str7 = carLocation.locationCode;
        }
        if ((i14 & 512) != 0) {
            num = carLocation.regionId;
        }
        String str8 = str7;
        Integer num2 = num;
        Double d16 = d14;
        Double d17 = d15;
        String str9 = str5;
        String str10 = str6;
        return carLocation.copy(str, str2, str3, str4, str9, str10, d16, d17, str8, num2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLocationDescription() {
        return this.locationDescription;
    }

    /* renamed from: component10, reason: from getter */
    public final Integer getRegionId() {
        return this.regionId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCityName() {
        return this.cityName;
    }

    /* renamed from: component3, reason: from getter */
    public final String getProvinceStateName() {
        return this.provinceStateName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAddressLine1() {
        return this.addressLine1;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* renamed from: component7, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component8, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* renamed from: component9, reason: from getter */
    public final String getLocationCode() {
        return this.locationCode;
    }

    @NotNull
    public final CarLocation copy(String locationDescription, String cityName, String provinceStateName, String addressLine1, String postalCode, String countryCode, Double latitude, Double longitude, String locationCode, Integer regionId) {
        return new CarLocation(locationDescription, cityName, provinceStateName, addressLine1, postalCode, countryCode, latitude, longitude, locationCode, regionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarLocation)) {
            return false;
        }
        CarLocation carLocation = (CarLocation) other;
        return Intrinsics.m123810e(this.locationDescription, carLocation.locationDescription) && Intrinsics.m123810e(this.cityName, carLocation.cityName) && Intrinsics.m123810e(this.provinceStateName, carLocation.provinceStateName) && Intrinsics.m123810e(this.addressLine1, carLocation.addressLine1) && Intrinsics.m123810e(this.postalCode, carLocation.postalCode) && Intrinsics.m123810e(this.countryCode, carLocation.countryCode) && Intrinsics.m123810e(this.latitude, carLocation.latitude) && Intrinsics.m123810e(this.longitude, carLocation.longitude) && Intrinsics.m123810e(this.locationCode, carLocation.locationCode) && Intrinsics.m123810e(this.regionId, carLocation.regionId);
    }

    public final String getAddressLine1() {
        return this.addressLine1;
    }

    public final String getCityName() {
        return this.cityName;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final String getLocationCode() {
        return this.locationCode;
    }

    public final String getLocationDescription() {
        return this.locationDescription;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final String getPostalCode() {
        return this.postalCode;
    }

    public final String getProvinceStateName() {
        return this.provinceStateName;
    }

    public final Integer getRegionId() {
        return this.regionId;
    }

    public int hashCode() {
        String str = this.locationDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cityName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.provinceStateName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.addressLine1;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.postalCode;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.countryCode;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d14 = this.latitude;
        int iHashCode7 = (iHashCode6 + (d14 == null ? 0 : d14.hashCode())) * 31;
        Double d15 = this.longitude;
        int iHashCode8 = (iHashCode7 + (d15 == null ? 0 : d15.hashCode())) * 31;
        String str7 = this.locationCode;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.regionId;
        return iHashCode9 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarLocation(locationDescription=" + this.locationDescription + ", cityName=" + this.cityName + ", provinceStateName=" + this.provinceStateName + ", addressLine1=" + this.addressLine1 + ", postalCode=" + this.postalCode + ", countryCode=" + this.countryCode + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", locationCode=" + this.locationCode + ", regionId=" + this.regionId + ")";
    }
}
