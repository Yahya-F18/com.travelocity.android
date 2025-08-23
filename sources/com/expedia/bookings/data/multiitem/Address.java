package com.expedia.bookings.data.multiitem;

import com.salesforce.marketingcloud.storage.p158db.C20311h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Address.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003JY\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001f¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/Address;", "", "firstAddressLine", "", "secondAddressLine", "city", "provinceCode", "threeLetterCountryCode", "postalCode", C20311h.a.f69492b, "", C20311h.a.f69493c, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DD)V", "getFirstAddressLine", "()Ljava/lang/String;", "setFirstAddressLine", "(Ljava/lang/String;)V", "getSecondAddressLine", "setSecondAddressLine", "getCity", "setCity", "getProvinceCode", "setProvinceCode", "getThreeLetterCountryCode", "setThreeLetterCountryCode", "getPostalCode", "setPostalCode", "getLatitude", "()D", "setLatitude", "(D)V", "getLongitude", "setLongitude", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Address {

    @NotNull
    private String city;

    @NotNull
    private String firstAddressLine;
    private double latitude;
    private double longitude;

    @NotNull
    private String postalCode;

    @NotNull
    private String provinceCode;

    @NotNull
    private String secondAddressLine;

    @NotNull
    private String threeLetterCountryCode;

    public Address(@NotNull String firstAddressLine, @NotNull String secondAddressLine, @NotNull String city, @NotNull String provinceCode, @NotNull String threeLetterCountryCode, @NotNull String postalCode, double d14, double d15) {
        Intrinsics.checkNotNullParameter(firstAddressLine, "firstAddressLine");
        Intrinsics.checkNotNullParameter(secondAddressLine, "secondAddressLine");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(provinceCode, "provinceCode");
        Intrinsics.checkNotNullParameter(threeLetterCountryCode, "threeLetterCountryCode");
        Intrinsics.checkNotNullParameter(postalCode, "postalCode");
        this.firstAddressLine = firstAddressLine;
        this.secondAddressLine = secondAddressLine;
        this.city = city;
        this.provinceCode = provinceCode;
        this.threeLetterCountryCode = threeLetterCountryCode;
        this.postalCode = postalCode;
        this.latitude = d14;
        this.longitude = d15;
    }

    public static /* synthetic */ Address copy$default(Address address, String str, String str2, String str3, String str4, String str5, String str6, double d14, double d15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = address.firstAddressLine;
        }
        if ((i14 & 2) != 0) {
            str2 = address.secondAddressLine;
        }
        if ((i14 & 4) != 0) {
            str3 = address.city;
        }
        if ((i14 & 8) != 0) {
            str4 = address.provinceCode;
        }
        if ((i14 & 16) != 0) {
            str5 = address.threeLetterCountryCode;
        }
        if ((i14 & 32) != 0) {
            str6 = address.postalCode;
        }
        if ((i14 & 64) != 0) {
            d14 = address.latitude;
        }
        if ((i14 & 128) != 0) {
            d15 = address.longitude;
        }
        double d16 = d15;
        double d17 = d14;
        String str7 = str5;
        String str8 = str6;
        return address.copy(str, str2, str3, str4, str7, str8, d17, d16);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getFirstAddressLine() {
        return this.firstAddressLine;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSecondAddressLine() {
        return this.secondAddressLine;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getProvinceCode() {
        return this.provinceCode;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getThreeLetterCountryCode() {
        return this.threeLetterCountryCode;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    /* renamed from: component7, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component8, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final Address copy(@NotNull String firstAddressLine, @NotNull String secondAddressLine, @NotNull String city, @NotNull String provinceCode, @NotNull String threeLetterCountryCode, @NotNull String postalCode, double latitude, double longitude) {
        Intrinsics.checkNotNullParameter(firstAddressLine, "firstAddressLine");
        Intrinsics.checkNotNullParameter(secondAddressLine, "secondAddressLine");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(provinceCode, "provinceCode");
        Intrinsics.checkNotNullParameter(threeLetterCountryCode, "threeLetterCountryCode");
        Intrinsics.checkNotNullParameter(postalCode, "postalCode");
        return new Address(firstAddressLine, secondAddressLine, city, provinceCode, threeLetterCountryCode, postalCode, latitude, longitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Address)) {
            return false;
        }
        Address address = (Address) other;
        return Intrinsics.m123810e(this.firstAddressLine, address.firstAddressLine) && Intrinsics.m123810e(this.secondAddressLine, address.secondAddressLine) && Intrinsics.m123810e(this.city, address.city) && Intrinsics.m123810e(this.provinceCode, address.provinceCode) && Intrinsics.m123810e(this.threeLetterCountryCode, address.threeLetterCountryCode) && Intrinsics.m123810e(this.postalCode, address.postalCode) && Double.compare(this.latitude, address.latitude) == 0 && Double.compare(this.longitude, address.longitude) == 0;
    }

    @NotNull
    public final String getCity() {
        return this.city;
    }

    @NotNull
    public final String getFirstAddressLine() {
        return this.firstAddressLine;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final String getPostalCode() {
        return this.postalCode;
    }

    @NotNull
    public final String getProvinceCode() {
        return this.provinceCode;
    }

    @NotNull
    public final String getSecondAddressLine() {
        return this.secondAddressLine;
    }

    @NotNull
    public final String getThreeLetterCountryCode() {
        return this.threeLetterCountryCode;
    }

    public int hashCode() {
        return (((((((((((((this.firstAddressLine.hashCode() * 31) + this.secondAddressLine.hashCode()) * 31) + this.city.hashCode()) * 31) + this.provinceCode.hashCode()) * 31) + this.threeLetterCountryCode.hashCode()) * 31) + this.postalCode.hashCode()) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude);
    }

    public final void setCity(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.city = str;
    }

    public final void setFirstAddressLine(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firstAddressLine = str;
    }

    public final void setLatitude(double d14) {
        this.latitude = d14;
    }

    public final void setLongitude(double d14) {
        this.longitude = d14;
    }

    public final void setPostalCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.postalCode = str;
    }

    public final void setProvinceCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.provinceCode = str;
    }

    public final void setSecondAddressLine(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secondAddressLine = str;
    }

    public final void setThreeLetterCountryCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.threeLetterCountryCode = str;
    }

    @NotNull
    public String toString() {
        return "Address(firstAddressLine=" + this.firstAddressLine + ", secondAddressLine=" + this.secondAddressLine + ", city=" + this.city + ", provinceCode=" + this.provinceCode + ", threeLetterCountryCode=" + this.threeLetterCountryCode + ", postalCode=" + this.postalCode + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
    }
}
