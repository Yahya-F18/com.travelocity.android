package com.expedia.p125lx.common;

import com.salesforce.marketingcloud.storage.p158db.C20311h;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: HotelItin.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jz\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006."}, m122960d2 = {"Lcom/expedia/lx/common/HotelItin;", "", "name", "", C20311h.a.f69492b, "", C20311h.a.f69493c, "regionId", "checkInDate", "Lorg/joda/time/LocalDate;", "checkOutDate", "city", "countrySubdivisionCode", "countryCode", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getRegionId", "getCheckInDate", "()Lorg/joda/time/LocalDate;", "getCheckOutDate", "getCity", "getCountrySubdivisionCode", "getCountryCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/lx/common/HotelItin;", "equals", "", "other", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class HotelItin {
    public static final int $stable = 8;
    private final LocalDate checkInDate;
    private final LocalDate checkOutDate;
    private final String city;
    private final String countryCode;
    private final String countrySubdivisionCode;
    private final Double latitude;
    private final Double longitude;
    private final String name;
    private final String regionId;

    public HotelItin(String str, Double d14, Double d15, String str2, LocalDate localDate, LocalDate localDate2, String str3, String str4, String str5) {
        this.name = str;
        this.latitude = d14;
        this.longitude = d15;
        this.regionId = str2;
        this.checkInDate = localDate;
        this.checkOutDate = localDate2;
        this.city = str3;
        this.countrySubdivisionCode = str4;
        this.countryCode = str5;
    }

    public static /* synthetic */ HotelItin copy$default(HotelItin hotelItin, String str, Double d14, Double d15, String str2, LocalDate localDate, LocalDate localDate2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = hotelItin.name;
        }
        if ((i14 & 2) != 0) {
            d14 = hotelItin.latitude;
        }
        if ((i14 & 4) != 0) {
            d15 = hotelItin.longitude;
        }
        if ((i14 & 8) != 0) {
            str2 = hotelItin.regionId;
        }
        if ((i14 & 16) != 0) {
            localDate = hotelItin.checkInDate;
        }
        if ((i14 & 32) != 0) {
            localDate2 = hotelItin.checkOutDate;
        }
        if ((i14 & 64) != 0) {
            str3 = hotelItin.city;
        }
        if ((i14 & 128) != 0) {
            str4 = hotelItin.countrySubdivisionCode;
        }
        if ((i14 & 256) != 0) {
            str5 = hotelItin.countryCode;
        }
        String str6 = str4;
        String str7 = str5;
        LocalDate localDate3 = localDate2;
        String str8 = str3;
        LocalDate localDate4 = localDate;
        Double d16 = d15;
        return hotelItin.copy(str, d14, d16, str2, localDate4, localDate3, str8, str6, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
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
    public final String getRegionId() {
        return this.regionId;
    }

    /* renamed from: component5, reason: from getter */
    public final LocalDate getCheckInDate() {
        return this.checkInDate;
    }

    /* renamed from: component6, reason: from getter */
    public final LocalDate getCheckOutDate() {
        return this.checkOutDate;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* renamed from: component8, reason: from getter */
    public final String getCountrySubdivisionCode() {
        return this.countrySubdivisionCode;
    }

    /* renamed from: component9, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final HotelItin copy(String name, Double latitude, Double longitude, String regionId, LocalDate checkInDate, LocalDate checkOutDate, String city, String countrySubdivisionCode, String countryCode) {
        return new HotelItin(name, latitude, longitude, regionId, checkInDate, checkOutDate, city, countrySubdivisionCode, countryCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelItin)) {
            return false;
        }
        HotelItin hotelItin = (HotelItin) other;
        return Intrinsics.m123810e(this.name, hotelItin.name) && Intrinsics.m123810e(this.latitude, hotelItin.latitude) && Intrinsics.m123810e(this.longitude, hotelItin.longitude) && Intrinsics.m123810e(this.regionId, hotelItin.regionId) && Intrinsics.m123810e(this.checkInDate, hotelItin.checkInDate) && Intrinsics.m123810e(this.checkOutDate, hotelItin.checkOutDate) && Intrinsics.m123810e(this.city, hotelItin.city) && Intrinsics.m123810e(this.countrySubdivisionCode, hotelItin.countrySubdivisionCode) && Intrinsics.m123810e(this.countryCode, hotelItin.countryCode);
    }

    public final LocalDate getCheckInDate() {
        return this.checkInDate;
    }

    public final LocalDate getCheckOutDate() {
        return this.checkOutDate;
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

    public final String getRegionId() {
        return this.regionId;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d14 = this.latitude;
        int iHashCode2 = (iHashCode + (d14 == null ? 0 : d14.hashCode())) * 31;
        Double d15 = this.longitude;
        int iHashCode3 = (iHashCode2 + (d15 == null ? 0 : d15.hashCode())) * 31;
        String str2 = this.regionId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LocalDate localDate = this.checkInDate;
        int iHashCode5 = (iHashCode4 + (localDate == null ? 0 : localDate.hashCode())) * 31;
        LocalDate localDate2 = this.checkOutDate;
        int iHashCode6 = (iHashCode5 + (localDate2 == null ? 0 : localDate2.hashCode())) * 31;
        String str3 = this.city;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.countrySubdivisionCode;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.countryCode;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HotelItin(name=" + this.name + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", regionId=" + this.regionId + ", checkInDate=" + this.checkInDate + ", checkOutDate=" + this.checkOutDate + ", city=" + this.city + ", countrySubdivisionCode=" + this.countrySubdivisionCode + ", countryCode=" + this.countryCode + ")";
    }

    public /* synthetic */ HotelItin(String str, Double d14, Double d15, String str2, LocalDate localDate, LocalDate localDate2, String str3, String str4, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, d14, d15, str2, localDate, localDate2, (i14 & 64) != 0 ? null : str3, (i14 & 128) != 0 ? null : str4, (i14 & 256) != 0 ? null : str5);
    }
}
