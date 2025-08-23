package com.expedia.bookings.itin.tripstore.data;

import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinCar.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/CarVendor;", "", "longName", "", "phoneNumber", "localPhoneNumber", "shortName", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "logoURL", "checkInUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLongName", "()Ljava/lang/String;", "getPhoneNumber", "getLocalPhoneNumber", "getShortName", "getCode", "getLogoURL", "getCheckInUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CarVendor {
    private final String checkInUrl;
    private final String code;
    private final String localPhoneNumber;
    private final String logoURL;
    private final String longName;
    private final String phoneNumber;
    private final String shortName;

    public CarVendor(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.longName = str;
        this.phoneNumber = str2;
        this.localPhoneNumber = str3;
        this.shortName = str4;
        this.code = str5;
        this.logoURL = str6;
        this.checkInUrl = str7;
    }

    public static /* synthetic */ CarVendor copy$default(CarVendor carVendor, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = carVendor.longName;
        }
        if ((i14 & 2) != 0) {
            str2 = carVendor.phoneNumber;
        }
        if ((i14 & 4) != 0) {
            str3 = carVendor.localPhoneNumber;
        }
        if ((i14 & 8) != 0) {
            str4 = carVendor.shortName;
        }
        if ((i14 & 16) != 0) {
            str5 = carVendor.code;
        }
        if ((i14 & 32) != 0) {
            str6 = carVendor.logoURL;
        }
        if ((i14 & 64) != 0) {
            str7 = carVendor.checkInUrl;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return carVendor.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLongName() {
        return this.longName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLocalPhoneNumber() {
        return this.localPhoneNumber;
    }

    /* renamed from: component4, reason: from getter */
    public final String getShortName() {
        return this.shortName;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLogoURL() {
        return this.logoURL;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCheckInUrl() {
        return this.checkInUrl;
    }

    @NotNull
    public final CarVendor copy(String longName, String phoneNumber, String localPhoneNumber, String shortName, String code, String logoURL, String checkInUrl) {
        return new CarVendor(longName, phoneNumber, localPhoneNumber, shortName, code, logoURL, checkInUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarVendor)) {
            return false;
        }
        CarVendor carVendor = (CarVendor) other;
        return Intrinsics.m123810e(this.longName, carVendor.longName) && Intrinsics.m123810e(this.phoneNumber, carVendor.phoneNumber) && Intrinsics.m123810e(this.localPhoneNumber, carVendor.localPhoneNumber) && Intrinsics.m123810e(this.shortName, carVendor.shortName) && Intrinsics.m123810e(this.code, carVendor.code) && Intrinsics.m123810e(this.logoURL, carVendor.logoURL) && Intrinsics.m123810e(this.checkInUrl, carVendor.checkInUrl);
    }

    public final String getCheckInUrl() {
        return this.checkInUrl;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getLocalPhoneNumber() {
        return this.localPhoneNumber;
    }

    public final String getLogoURL() {
        return this.logoURL;
    }

    public final String getLongName() {
        return this.longName;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getShortName() {
        return this.shortName;
    }

    public int hashCode() {
        String str = this.longName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.phoneNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.localPhoneNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.shortName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.code;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.logoURL;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.checkInUrl;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarVendor(longName=" + this.longName + ", phoneNumber=" + this.phoneNumber + ", localPhoneNumber=" + this.localPhoneNumber + ", shortName=" + this.shortName + ", code=" + this.code + ", logoURL=" + this.logoURL + ", checkInUrl=" + this.checkInUrl + ")";
    }
}
