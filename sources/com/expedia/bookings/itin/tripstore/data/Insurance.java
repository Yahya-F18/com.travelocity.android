package com.expedia.bookings.itin.tripstore.data;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B£\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u00107\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003JÈ\u0001\u0010A\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010BJ\u0013\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020\u000bHÖ\u0001J\t\u0010G\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001eR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001eR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001eR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001e¨\u0006H"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/Insurance;", "", AppsFlyerConstants.PRICE, "Lcom/expedia/bookings/itin/tripstore/data/TotalTripPrice;", TabElement.JSON_PROPERTY_DISPLAY_NAME, "", "insuranceRefunds", "", "Lcom/expedia/bookings/itin/tripstore/data/InsuranceRefund;", "insuranceTypeId", "travellerCount", "", "bookingStatus", "Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;", CancelUrlParams.orderNumber, "coverageStartTime", "Lcom/expedia/bookings/itin/tripstore/data/Time;", "coverageEndTime", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/expedia/bookings/itin/tripstore/data/InsuranceLineOfBusiness;", "insuredItemUniqueID", "policyID", "termsURL", "claimsURL", "webCancelPathURL", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/TotalTripPrice;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/Time;Lcom/expedia/bookings/itin/tripstore/data/Time;Lcom/expedia/bookings/itin/tripstore/data/InsuranceLineOfBusiness;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPrice", "()Lcom/expedia/bookings/itin/tripstore/data/TotalTripPrice;", "getDisplayName", "()Ljava/lang/String;", "getInsuranceRefunds", "()Ljava/util/List;", "getInsuranceTypeId", "getTravellerCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBookingStatus", "()Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;", "getOrderNumber", "getCoverageStartTime", "()Lcom/expedia/bookings/itin/tripstore/data/Time;", "getCoverageEndTime", "getLineOfBusiness", "()Lcom/expedia/bookings/itin/tripstore/data/InsuranceLineOfBusiness;", "getInsuredItemUniqueID", "getPolicyID", "getTermsURL", "getClaimsURL", "getWebCancelPathURL", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Lcom/expedia/bookings/itin/tripstore/data/TotalTripPrice;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/Time;Lcom/expedia/bookings/itin/tripstore/data/Time;Lcom/expedia/bookings/itin/tripstore/data/InsuranceLineOfBusiness;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/itin/tripstore/data/Insurance;", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Insurance {
    private final BookingStatus bookingStatus;
    private final String claimsURL;
    private final Time coverageEndTime;
    private final Time coverageStartTime;
    private final String displayName;
    private final List<InsuranceRefund> insuranceRefunds;
    private final String insuranceTypeId;
    private final String insuredItemUniqueID;
    private final InsuranceLineOfBusiness lineOfBusiness;
    private final String orderNumber;
    private final String policyID;
    private final TotalTripPrice price;
    private final String termsURL;
    private final Integer travellerCount;
    private final String webCancelPathURL;

    public Insurance(TotalTripPrice totalTripPrice, String str, List<InsuranceRefund> list, String str2, Integer num, BookingStatus bookingStatus, String str3, Time time, Time time2, InsuranceLineOfBusiness insuranceLineOfBusiness, String str4, String str5, String str6, String str7, String str8) {
        this.price = totalTripPrice;
        this.displayName = str;
        this.insuranceRefunds = list;
        this.insuranceTypeId = str2;
        this.travellerCount = num;
        this.bookingStatus = bookingStatus;
        this.orderNumber = str3;
        this.coverageStartTime = time;
        this.coverageEndTime = time2;
        this.lineOfBusiness = insuranceLineOfBusiness;
        this.insuredItemUniqueID = str4;
        this.policyID = str5;
        this.termsURL = str6;
        this.claimsURL = str7;
        this.webCancelPathURL = str8;
    }

    /* renamed from: component1, reason: from getter */
    public final TotalTripPrice getPrice() {
        return this.price;
    }

    /* renamed from: component10, reason: from getter */
    public final InsuranceLineOfBusiness getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    /* renamed from: component11, reason: from getter */
    public final String getInsuredItemUniqueID() {
        return this.insuredItemUniqueID;
    }

    /* renamed from: component12, reason: from getter */
    public final String getPolicyID() {
        return this.policyID;
    }

    /* renamed from: component13, reason: from getter */
    public final String getTermsURL() {
        return this.termsURL;
    }

    /* renamed from: component14, reason: from getter */
    public final String getClaimsURL() {
        return this.claimsURL;
    }

    /* renamed from: component15, reason: from getter */
    public final String getWebCancelPathURL() {
        return this.webCancelPathURL;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    public final List<InsuranceRefund> component3() {
        return this.insuranceRefunds;
    }

    /* renamed from: component4, reason: from getter */
    public final String getInsuranceTypeId() {
        return this.insuranceTypeId;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getTravellerCount() {
        return this.travellerCount;
    }

    /* renamed from: component6, reason: from getter */
    public final BookingStatus getBookingStatus() {
        return this.bookingStatus;
    }

    /* renamed from: component7, reason: from getter */
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    /* renamed from: component8, reason: from getter */
    public final Time getCoverageStartTime() {
        return this.coverageStartTime;
    }

    /* renamed from: component9, reason: from getter */
    public final Time getCoverageEndTime() {
        return this.coverageEndTime;
    }

    @NotNull
    public final Insurance copy(TotalTripPrice price, String displayName, List<InsuranceRefund> insuranceRefunds, String insuranceTypeId, Integer travellerCount, BookingStatus bookingStatus, String orderNumber, Time coverageStartTime, Time coverageEndTime, InsuranceLineOfBusiness lineOfBusiness, String insuredItemUniqueID, String policyID, String termsURL, String claimsURL, String webCancelPathURL) {
        return new Insurance(price, displayName, insuranceRefunds, insuranceTypeId, travellerCount, bookingStatus, orderNumber, coverageStartTime, coverageEndTime, lineOfBusiness, insuredItemUniqueID, policyID, termsURL, claimsURL, webCancelPathURL);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Insurance)) {
            return false;
        }
        Insurance insurance = (Insurance) other;
        return Intrinsics.m123810e(this.price, insurance.price) && Intrinsics.m123810e(this.displayName, insurance.displayName) && Intrinsics.m123810e(this.insuranceRefunds, insurance.insuranceRefunds) && Intrinsics.m123810e(this.insuranceTypeId, insurance.insuranceTypeId) && Intrinsics.m123810e(this.travellerCount, insurance.travellerCount) && this.bookingStatus == insurance.bookingStatus && Intrinsics.m123810e(this.orderNumber, insurance.orderNumber) && Intrinsics.m123810e(this.coverageStartTime, insurance.coverageStartTime) && Intrinsics.m123810e(this.coverageEndTime, insurance.coverageEndTime) && this.lineOfBusiness == insurance.lineOfBusiness && Intrinsics.m123810e(this.insuredItemUniqueID, insurance.insuredItemUniqueID) && Intrinsics.m123810e(this.policyID, insurance.policyID) && Intrinsics.m123810e(this.termsURL, insurance.termsURL) && Intrinsics.m123810e(this.claimsURL, insurance.claimsURL) && Intrinsics.m123810e(this.webCancelPathURL, insurance.webCancelPathURL);
    }

    public final BookingStatus getBookingStatus() {
        return this.bookingStatus;
    }

    public final String getClaimsURL() {
        return this.claimsURL;
    }

    public final Time getCoverageEndTime() {
        return this.coverageEndTime;
    }

    public final Time getCoverageStartTime() {
        return this.coverageStartTime;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final List<InsuranceRefund> getInsuranceRefunds() {
        return this.insuranceRefunds;
    }

    public final String getInsuranceTypeId() {
        return this.insuranceTypeId;
    }

    public final String getInsuredItemUniqueID() {
        return this.insuredItemUniqueID;
    }

    public final InsuranceLineOfBusiness getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    public final String getOrderNumber() {
        return this.orderNumber;
    }

    public final String getPolicyID() {
        return this.policyID;
    }

    public final TotalTripPrice getPrice() {
        return this.price;
    }

    public final String getTermsURL() {
        return this.termsURL;
    }

    public final Integer getTravellerCount() {
        return this.travellerCount;
    }

    public final String getWebCancelPathURL() {
        return this.webCancelPathURL;
    }

    public int hashCode() {
        TotalTripPrice totalTripPrice = this.price;
        int iHashCode = (totalTripPrice == null ? 0 : totalTripPrice.hashCode()) * 31;
        String str = this.displayName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<InsuranceRefund> list = this.insuranceRefunds;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.insuranceTypeId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.travellerCount;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        BookingStatus bookingStatus = this.bookingStatus;
        int iHashCode6 = (iHashCode5 + (bookingStatus == null ? 0 : bookingStatus.hashCode())) * 31;
        String str3 = this.orderNumber;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Time time = this.coverageStartTime;
        int iHashCode8 = (iHashCode7 + (time == null ? 0 : time.hashCode())) * 31;
        Time time2 = this.coverageEndTime;
        int iHashCode9 = (iHashCode8 + (time2 == null ? 0 : time2.hashCode())) * 31;
        InsuranceLineOfBusiness insuranceLineOfBusiness = this.lineOfBusiness;
        int iHashCode10 = (iHashCode9 + (insuranceLineOfBusiness == null ? 0 : insuranceLineOfBusiness.hashCode())) * 31;
        String str4 = this.insuredItemUniqueID;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.policyID;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.termsURL;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.claimsURL;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.webCancelPathURL;
        return iHashCode14 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Insurance(price=" + this.price + ", displayName=" + this.displayName + ", insuranceRefunds=" + this.insuranceRefunds + ", insuranceTypeId=" + this.insuranceTypeId + ", travellerCount=" + this.travellerCount + ", bookingStatus=" + this.bookingStatus + ", orderNumber=" + this.orderNumber + ", coverageStartTime=" + this.coverageStartTime + ", coverageEndTime=" + this.coverageEndTime + ", lineOfBusiness=" + this.lineOfBusiness + ", insuredItemUniqueID=" + this.insuredItemUniqueID + ", policyID=" + this.policyID + ", termsURL=" + this.termsURL + ", claimsURL=" + this.claimsURL + ", webCancelPathURL=" + this.webCancelPathURL + ")";
    }
}
