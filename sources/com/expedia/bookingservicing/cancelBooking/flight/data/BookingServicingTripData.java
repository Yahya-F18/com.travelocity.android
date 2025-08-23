package com.expedia.bookingservicing.cancelBooking.flight.data;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.bookingservicing.genericBooking.headsUp.BookingServicingStrategyData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingTripData.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¥\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00066"}, m122960d2 = {"Lcom/expedia/bookingservicing/cancelBooking/flight/data/BookingServicingTripData;", "", "tripId", "", "tripViewId", "tripItemId", CancelUrlParams.airRecordLocatorParam, "origin", "destination", "departure", CancelUrlParams.cancelTypeParam, CancelUrlParams.obid, "product", "strategyInput", "Lcom/expedia/bookingservicing/genericBooking/headsUp/BookingServicingStrategyData;", CancelUrlParams.orderNumber, CancelUrlParams.orderLineGuid, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookingservicing/genericBooking/headsUp/BookingServicingStrategyData;Ljava/lang/String;Ljava/lang/String;)V", "getTripId", "()Ljava/lang/String;", "getTripViewId", "getTripItemId", "getAirRecordLocator", "getOrigin", "getDestination", "getDeparture", "getCancelType", "getObid", "getProduct", "getStrategyInput", "()Lcom/expedia/bookingservicing/genericBooking/headsUp/BookingServicingStrategyData;", "getOrderNumber", "getOrderLineGuid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "", "toString", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BookingServicingTripData {
    public static final int $stable = 0;
    private final String airRecordLocator;
    private final String cancelType;
    private final String departure;
    private final String destination;
    private final String obid;
    private final String orderLineGuid;
    private final String orderNumber;
    private final String origin;
    private final String product;
    private final BookingServicingStrategyData strategyInput;
    private final String tripId;
    private final String tripItemId;
    private final String tripViewId;

    public BookingServicingTripData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, BookingServicingStrategyData bookingServicingStrategyData, String str11, String str12) {
        this.tripId = str;
        this.tripViewId = str2;
        this.tripItemId = str3;
        this.airRecordLocator = str4;
        this.origin = str5;
        this.destination = str6;
        this.departure = str7;
        this.cancelType = str8;
        this.obid = str9;
        this.product = str10;
        this.strategyInput = bookingServicingStrategyData;
        this.orderNumber = str11;
        this.orderLineGuid = str12;
    }

    public static /* synthetic */ BookingServicingTripData copy$default(BookingServicingTripData bookingServicingTripData, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, BookingServicingStrategyData bookingServicingStrategyData, String str11, String str12, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = bookingServicingTripData.tripId;
        }
        return bookingServicingTripData.copy(str, (i14 & 2) != 0 ? bookingServicingTripData.tripViewId : str2, (i14 & 4) != 0 ? bookingServicingTripData.tripItemId : str3, (i14 & 8) != 0 ? bookingServicingTripData.airRecordLocator : str4, (i14 & 16) != 0 ? bookingServicingTripData.origin : str5, (i14 & 32) != 0 ? bookingServicingTripData.destination : str6, (i14 & 64) != 0 ? bookingServicingTripData.departure : str7, (i14 & 128) != 0 ? bookingServicingTripData.cancelType : str8, (i14 & 256) != 0 ? bookingServicingTripData.obid : str9, (i14 & 512) != 0 ? bookingServicingTripData.product : str10, (i14 & 1024) != 0 ? bookingServicingTripData.strategyInput : bookingServicingStrategyData, (i14 & 2048) != 0 ? bookingServicingTripData.orderNumber : str11, (i14 & 4096) != 0 ? bookingServicingTripData.orderLineGuid : str12);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    /* renamed from: component10, reason: from getter */
    public final String getProduct() {
        return this.product;
    }

    /* renamed from: component11, reason: from getter */
    public final BookingServicingStrategyData getStrategyInput() {
        return this.strategyInput;
    }

    /* renamed from: component12, reason: from getter */
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    /* renamed from: component13, reason: from getter */
    public final String getOrderLineGuid() {
        return this.orderLineGuid;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAirRecordLocator() {
        return this.airRecordLocator;
    }

    /* renamed from: component5, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    /* renamed from: component7, reason: from getter */
    public final String getDeparture() {
        return this.departure;
    }

    /* renamed from: component8, reason: from getter */
    public final String getCancelType() {
        return this.cancelType;
    }

    /* renamed from: component9, reason: from getter */
    public final String getObid() {
        return this.obid;
    }

    @NotNull
    public final BookingServicingTripData copy(String tripId, String tripViewId, String tripItemId, String airRecordLocator, String origin, String destination, String departure, String cancelType, String obid, String product, BookingServicingStrategyData strategyInput, String orderNumber, String orderLineGuid) {
        return new BookingServicingTripData(tripId, tripViewId, tripItemId, airRecordLocator, origin, destination, departure, cancelType, obid, product, strategyInput, orderNumber, orderLineGuid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingTripData)) {
            return false;
        }
        BookingServicingTripData bookingServicingTripData = (BookingServicingTripData) other;
        return Intrinsics.m123810e(this.tripId, bookingServicingTripData.tripId) && Intrinsics.m123810e(this.tripViewId, bookingServicingTripData.tripViewId) && Intrinsics.m123810e(this.tripItemId, bookingServicingTripData.tripItemId) && Intrinsics.m123810e(this.airRecordLocator, bookingServicingTripData.airRecordLocator) && Intrinsics.m123810e(this.origin, bookingServicingTripData.origin) && Intrinsics.m123810e(this.destination, bookingServicingTripData.destination) && Intrinsics.m123810e(this.departure, bookingServicingTripData.departure) && Intrinsics.m123810e(this.cancelType, bookingServicingTripData.cancelType) && Intrinsics.m123810e(this.obid, bookingServicingTripData.obid) && Intrinsics.m123810e(this.product, bookingServicingTripData.product) && Intrinsics.m123810e(this.strategyInput, bookingServicingTripData.strategyInput) && Intrinsics.m123810e(this.orderNumber, bookingServicingTripData.orderNumber) && Intrinsics.m123810e(this.orderLineGuid, bookingServicingTripData.orderLineGuid);
    }

    public final String getAirRecordLocator() {
        return this.airRecordLocator;
    }

    public final String getCancelType() {
        return this.cancelType;
    }

    public final String getDeparture() {
        return this.departure;
    }

    public final String getDestination() {
        return this.destination;
    }

    public final String getObid() {
        return this.obid;
    }

    public final String getOrderLineGuid() {
        return this.orderLineGuid;
    }

    public final String getOrderNumber() {
        return this.orderNumber;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final String getProduct() {
        return this.product;
    }

    public final BookingServicingStrategyData getStrategyInput() {
        return this.strategyInput;
    }

    public final String getTripId() {
        return this.tripId;
    }

    public final String getTripItemId() {
        return this.tripItemId;
    }

    public final String getTripViewId() {
        return this.tripViewId;
    }

    public int hashCode() {
        String str = this.tripId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tripViewId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tripItemId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.airRecordLocator;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.origin;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.destination;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.departure;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.cancelType;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.obid;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.product;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        BookingServicingStrategyData bookingServicingStrategyData = this.strategyInput;
        int iHashCode11 = (iHashCode10 + (bookingServicingStrategyData == null ? 0 : bookingServicingStrategyData.hashCode())) * 31;
        String str11 = this.orderNumber;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.orderLineGuid;
        return iHashCode12 + (str12 != null ? str12.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingTripData(tripId=" + this.tripId + ", tripViewId=" + this.tripViewId + ", tripItemId=" + this.tripItemId + ", airRecordLocator=" + this.airRecordLocator + ", origin=" + this.origin + ", destination=" + this.destination + ", departure=" + this.departure + ", cancelType=" + this.cancelType + ", obid=" + this.obid + ", product=" + this.product + ", strategyInput=" + this.strategyInput + ", orderNumber=" + this.orderNumber + ", orderLineGuid=" + this.orderLineGuid + ")";
    }
}
