package com.expedia.bookings.itin.tripstore.data;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinHotel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B¿\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010$J\u0010\u00107\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00109\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u0011\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jä\u0001\u0010A\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010BJ\u0013\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020GHÖ\u0001J\t\u0010H\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010%\u001a\u0004\b&\u0010$R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001aR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001aR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001aR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001a¨\u0006I"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/HotelPropertyInfo;", "", "name", "", PlaceTypes.ADDRESS, "Lcom/expedia/bookings/itin/tripstore/data/Address;", "localizationLanguage", "fees", "", "mandatoryFees", C20311h.a.f69492b, "", C20311h.a.f69493c, "regionId", "specialCheckInInstructions", "checkInPolicies", "photoThumbnailURL", "checkInStartTimePolicy", "Lcom/expedia/bookings/itin/tripstore/data/TimePolicy;", "checkOutTimePolicy", "localPhone", "starRating", "totalReviews", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/Address;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/TimePolicy;Lcom/expedia/bookings/itin/tripstore/data/TimePolicy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getAddress", "()Lcom/expedia/bookings/itin/tripstore/data/Address;", "getLocalizationLanguage", "setLocalizationLanguage", "(Ljava/lang/String;)V", "getFees", "()Ljava/util/List;", "getMandatoryFees", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getRegionId", "getSpecialCheckInInstructions", "getCheckInPolicies", "getPhotoThumbnailURL", "getCheckInStartTimePolicy", "()Lcom/expedia/bookings/itin/tripstore/data/TimePolicy;", "getCheckOutTimePolicy", "getLocalPhone", "getStarRating", "getTotalReviews", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/Address;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/TimePolicy;Lcom/expedia/bookings/itin/tripstore/data/TimePolicy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/itin/tripstore/data/HotelPropertyInfo;", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HotelPropertyInfo {

    @NotNull
    private final Address address;
    private final List<String> checkInPolicies;
    private final TimePolicy checkInStartTimePolicy;
    private final TimePolicy checkOutTimePolicy;
    private final List<String> fees;
    private final Double latitude;
    private final String localPhone;
    private String localizationLanguage;
    private final Double longitude;
    private final List<String> mandatoryFees;
    private final String name;
    private final String photoThumbnailURL;
    private final String regionId;
    private final List<String> specialCheckInInstructions;
    private final String starRating;
    private final String totalReviews;

    public HotelPropertyInfo(String str, @NotNull Address address, String str2, List<String> list, List<String> list2, Double d14, Double d15, String str3, List<String> list3, List<String> list4, String str4, TimePolicy timePolicy, TimePolicy timePolicy2, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(address, "address");
        this.name = str;
        this.address = address;
        this.localizationLanguage = str2;
        this.fees = list;
        this.mandatoryFees = list2;
        this.latitude = d14;
        this.longitude = d15;
        this.regionId = str3;
        this.specialCheckInInstructions = list3;
        this.checkInPolicies = list4;
        this.photoThumbnailURL = str4;
        this.checkInStartTimePolicy = timePolicy;
        this.checkOutTimePolicy = timePolicy2;
        this.localPhone = str5;
        this.starRating = str6;
        this.totalReviews = str7;
    }

    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<String> component10() {
        return this.checkInPolicies;
    }

    /* renamed from: component11, reason: from getter */
    public final String getPhotoThumbnailURL() {
        return this.photoThumbnailURL;
    }

    /* renamed from: component12, reason: from getter */
    public final TimePolicy getCheckInStartTimePolicy() {
        return this.checkInStartTimePolicy;
    }

    /* renamed from: component13, reason: from getter */
    public final TimePolicy getCheckOutTimePolicy() {
        return this.checkOutTimePolicy;
    }

    /* renamed from: component14, reason: from getter */
    public final String getLocalPhone() {
        return this.localPhone;
    }

    /* renamed from: component15, reason: from getter */
    public final String getStarRating() {
        return this.starRating;
    }

    /* renamed from: component16, reason: from getter */
    public final String getTotalReviews() {
        return this.totalReviews;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Address getAddress() {
        return this.address;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLocalizationLanguage() {
        return this.localizationLanguage;
    }

    public final List<String> component4() {
        return this.fees;
    }

    public final List<String> component5() {
        return this.mandatoryFees;
    }

    /* renamed from: component6, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component7, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* renamed from: component8, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    public final List<String> component9() {
        return this.specialCheckInInstructions;
    }

    @NotNull
    public final HotelPropertyInfo copy(String name, @NotNull Address address, String localizationLanguage, List<String> fees, List<String> mandatoryFees, Double latitude, Double longitude, String regionId, List<String> specialCheckInInstructions, List<String> checkInPolicies, String photoThumbnailURL, TimePolicy checkInStartTimePolicy, TimePolicy checkOutTimePolicy, String localPhone, String starRating, String totalReviews) {
        Intrinsics.checkNotNullParameter(address, "address");
        return new HotelPropertyInfo(name, address, localizationLanguage, fees, mandatoryFees, latitude, longitude, regionId, specialCheckInInstructions, checkInPolicies, photoThumbnailURL, checkInStartTimePolicy, checkOutTimePolicy, localPhone, starRating, totalReviews);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelPropertyInfo)) {
            return false;
        }
        HotelPropertyInfo hotelPropertyInfo = (HotelPropertyInfo) other;
        return Intrinsics.m123810e(this.name, hotelPropertyInfo.name) && Intrinsics.m123810e(this.address, hotelPropertyInfo.address) && Intrinsics.m123810e(this.localizationLanguage, hotelPropertyInfo.localizationLanguage) && Intrinsics.m123810e(this.fees, hotelPropertyInfo.fees) && Intrinsics.m123810e(this.mandatoryFees, hotelPropertyInfo.mandatoryFees) && Intrinsics.m123810e(this.latitude, hotelPropertyInfo.latitude) && Intrinsics.m123810e(this.longitude, hotelPropertyInfo.longitude) && Intrinsics.m123810e(this.regionId, hotelPropertyInfo.regionId) && Intrinsics.m123810e(this.specialCheckInInstructions, hotelPropertyInfo.specialCheckInInstructions) && Intrinsics.m123810e(this.checkInPolicies, hotelPropertyInfo.checkInPolicies) && Intrinsics.m123810e(this.photoThumbnailURL, hotelPropertyInfo.photoThumbnailURL) && Intrinsics.m123810e(this.checkInStartTimePolicy, hotelPropertyInfo.checkInStartTimePolicy) && Intrinsics.m123810e(this.checkOutTimePolicy, hotelPropertyInfo.checkOutTimePolicy) && Intrinsics.m123810e(this.localPhone, hotelPropertyInfo.localPhone) && Intrinsics.m123810e(this.starRating, hotelPropertyInfo.starRating) && Intrinsics.m123810e(this.totalReviews, hotelPropertyInfo.totalReviews);
    }

    @NotNull
    public final Address getAddress() {
        return this.address;
    }

    public final List<String> getCheckInPolicies() {
        return this.checkInPolicies;
    }

    public final TimePolicy getCheckInStartTimePolicy() {
        return this.checkInStartTimePolicy;
    }

    public final TimePolicy getCheckOutTimePolicy() {
        return this.checkOutTimePolicy;
    }

    public final List<String> getFees() {
        return this.fees;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final String getLocalPhone() {
        return this.localPhone;
    }

    public final String getLocalizationLanguage() {
        return this.localizationLanguage;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final List<String> getMandatoryFees() {
        return this.mandatoryFees;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPhotoThumbnailURL() {
        return this.photoThumbnailURL;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final List<String> getSpecialCheckInInstructions() {
        return this.specialCheckInInstructions;
    }

    public final String getStarRating() {
        return this.starRating;
    }

    public final String getTotalReviews() {
        return this.totalReviews;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.address.hashCode()) * 31;
        String str2 = this.localizationLanguage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.fees;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.mandatoryFees;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Double d14 = this.latitude;
        int iHashCode5 = (iHashCode4 + (d14 == null ? 0 : d14.hashCode())) * 31;
        Double d15 = this.longitude;
        int iHashCode6 = (iHashCode5 + (d15 == null ? 0 : d15.hashCode())) * 31;
        String str3 = this.regionId;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list3 = this.specialCheckInInstructions;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.checkInPolicies;
        int iHashCode9 = (iHashCode8 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str4 = this.photoThumbnailURL;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        TimePolicy timePolicy = this.checkInStartTimePolicy;
        int iHashCode11 = (iHashCode10 + (timePolicy == null ? 0 : timePolicy.hashCode())) * 31;
        TimePolicy timePolicy2 = this.checkOutTimePolicy;
        int iHashCode12 = (iHashCode11 + (timePolicy2 == null ? 0 : timePolicy2.hashCode())) * 31;
        String str5 = this.localPhone;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.starRating;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.totalReviews;
        return iHashCode14 + (str7 != null ? str7.hashCode() : 0);
    }

    public final void setLocalizationLanguage(String str) {
        this.localizationLanguage = str;
    }

    @NotNull
    public String toString() {
        return "HotelPropertyInfo(name=" + this.name + ", address=" + this.address + ", localizationLanguage=" + this.localizationLanguage + ", fees=" + this.fees + ", mandatoryFees=" + this.mandatoryFees + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", regionId=" + this.regionId + ", specialCheckInInstructions=" + this.specialCheckInInstructions + ", checkInPolicies=" + this.checkInPolicies + ", photoThumbnailURL=" + this.photoThumbnailURL + ", checkInStartTimePolicy=" + this.checkInStartTimePolicy + ", checkOutTimePolicy=" + this.checkOutTimePolicy + ", localPhone=" + this.localPhone + ", starRating=" + this.starRating + ", totalReviews=" + this.totalReviews + ")";
    }

    public /* synthetic */ HotelPropertyInfo(String str, Address address, String str2, List list, List list2, Double d14, Double d15, String str3, List list3, List list4, String str4, TimePolicy timePolicy, TimePolicy timePolicy2, String str5, String str6, String str7, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, address, str2, list, list2, d14, d15, str3, list3, list4, str4, timePolicy, timePolicy2, str5, str6, (i14 & 32768) != 0 ? "" : str7);
    }
}
