package com.expedia.bookings.itin.tripstore.data;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinLx.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bó\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\b\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010G\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010K\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\bHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\bHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010 HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\"HÆ\u0003J¡\u0002\u0010Z\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"HÆ\u0001J\u0013\u0010[\u001a\u00020\\2\b\u0010]\u001a\u0004\u0018\u00010^HÖ\u0003J\t\u0010_\u001a\u00020`HÖ\u0001J\t\u0010a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010+R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010&R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010&R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010&R\u0019\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b8\u0010+R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010:R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010&R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010&R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010&R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010&R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bB\u0010C¨\u0006b"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/ItinLx;", "Lcom/expedia/bookings/itin/tripstore/data/ItinProduct;", "uniqueID", "", "bookingStatus", "Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;", "bookingStatusMessage", "redemptionLocations", "", "Lcom/expedia/bookings/itin/tripstore/data/LxItinLocation;", "activityLocation", "activityId", AppsFlyerConstants.TRAVELER_COUNT, "travelers", "Lcom/expedia/bookings/itin/tripstore/data/Traveler;", AppsFlyerConstants.PRICE, "Lcom/expedia/bookings/itin/tripstore/data/LxPrice;", "voucherPrintURL", "lxVoucherPrintURL", "highResImage", "Lcom/expedia/bookings/itin/tripstore/data/ItinImage;", "activityTitle", "vendorCustomerServiceOffices", "Lcom/expedia/bookings/itin/tripstore/data/VendorCustomerServiceOffices;", "startTime", "Lcom/expedia/bookings/itin/tripstore/data/ItinTime;", "endTime", CancelUrlParams.orderNumber, "paymentModel", "regionId", "destinationRegionId", "termsAndConditions", "Lcom/expedia/bookings/itin/tripstore/data/TermsAndConditions;", "cleanlinessInfo", "Lcom/expedia/bookings/itin/tripstore/data/CleanlinessInfo;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/itin/tripstore/data/LxItinLocation;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/itin/tripstore/data/LxPrice;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/ItinImage;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/itin/tripstore/data/ItinTime;Lcom/expedia/bookings/itin/tripstore/data/ItinTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/TermsAndConditions;Lcom/expedia/bookings/itin/tripstore/data/CleanlinessInfo;)V", "getUniqueID", "()Ljava/lang/String;", "getBookingStatus", "()Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;", "getBookingStatusMessage", "getRedemptionLocations", "()Ljava/util/List;", "getActivityLocation", "()Lcom/expedia/bookings/itin/tripstore/data/LxItinLocation;", "getActivityId", "getTravelerCount", "getTravelers", "getPrice", "()Lcom/expedia/bookings/itin/tripstore/data/LxPrice;", "getVoucherPrintURL", "getLxVoucherPrintURL", "getHighResImage", "()Lcom/expedia/bookings/itin/tripstore/data/ItinImage;", "getActivityTitle", "getVendorCustomerServiceOffices", "getStartTime", "()Lcom/expedia/bookings/itin/tripstore/data/ItinTime;", "getEndTime", "getOrderNumber", "getPaymentModel", "getRegionId", "getDestinationRegionId", "getTermsAndConditions", "()Lcom/expedia/bookings/itin/tripstore/data/TermsAndConditions;", "getCleanlinessInfo", "()Lcom/expedia/bookings/itin/tripstore/data/CleanlinessInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ItinLx implements ItinProduct {
    private final String activityId;
    private final LxItinLocation activityLocation;
    private final String activityTitle;

    @NotNull
    private final BookingStatus bookingStatus;
    private final String bookingStatusMessage;
    private final CleanlinessInfo cleanlinessInfo;
    private final String destinationRegionId;
    private final ItinTime endTime;
    private final ItinImage highResImage;
    private final String lxVoucherPrintURL;
    private final String orderNumber;
    private final String paymentModel;
    private final LxPrice price;
    private final List<LxItinLocation> redemptionLocations;
    private final String regionId;
    private final ItinTime startTime;
    private final TermsAndConditions termsAndConditions;
    private final String travelerCount;
    private final List<Traveler> travelers;
    private final String uniqueID;
    private final List<VendorCustomerServiceOffices> vendorCustomerServiceOffices;
    private final String voucherPrintURL;

    public ItinLx(String str, @NotNull BookingStatus bookingStatus, String str2, List<LxItinLocation> list, LxItinLocation lxItinLocation, String str3, String str4, List<Traveler> list2, LxPrice lxPrice, String str5, String str6, ItinImage itinImage, String str7, List<VendorCustomerServiceOffices> list3, ItinTime itinTime, ItinTime itinTime2, String str8, String str9, String str10, String str11, TermsAndConditions termsAndConditions, CleanlinessInfo cleanlinessInfo) {
        Intrinsics.checkNotNullParameter(bookingStatus, "bookingStatus");
        this.uniqueID = str;
        this.bookingStatus = bookingStatus;
        this.bookingStatusMessage = str2;
        this.redemptionLocations = list;
        this.activityLocation = lxItinLocation;
        this.activityId = str3;
        this.travelerCount = str4;
        this.travelers = list2;
        this.price = lxPrice;
        this.voucherPrintURL = str5;
        this.lxVoucherPrintURL = str6;
        this.highResImage = itinImage;
        this.activityTitle = str7;
        this.vendorCustomerServiceOffices = list3;
        this.startTime = itinTime;
        this.endTime = itinTime2;
        this.orderNumber = str8;
        this.paymentModel = str9;
        this.regionId = str10;
        this.destinationRegionId = str11;
        this.termsAndConditions = termsAndConditions;
        this.cleanlinessInfo = cleanlinessInfo;
    }

    public static /* synthetic */ ItinLx copy$default(ItinLx itinLx, String str, BookingStatus bookingStatus, String str2, List list, LxItinLocation lxItinLocation, String str3, String str4, List list2, LxPrice lxPrice, String str5, String str6, ItinImage itinImage, String str7, List list3, ItinTime itinTime, ItinTime itinTime2, String str8, String str9, String str10, String str11, TermsAndConditions termsAndConditions, CleanlinessInfo cleanlinessInfo, int i14, Object obj) {
        CleanlinessInfo cleanlinessInfo2;
        TermsAndConditions termsAndConditions2;
        String str12 = (i14 & 1) != 0 ? itinLx.uniqueID : str;
        BookingStatus bookingStatus2 = (i14 & 2) != 0 ? itinLx.bookingStatus : bookingStatus;
        String str13 = (i14 & 4) != 0 ? itinLx.bookingStatusMessage : str2;
        List list4 = (i14 & 8) != 0 ? itinLx.redemptionLocations : list;
        LxItinLocation lxItinLocation2 = (i14 & 16) != 0 ? itinLx.activityLocation : lxItinLocation;
        String str14 = (i14 & 32) != 0 ? itinLx.activityId : str3;
        String str15 = (i14 & 64) != 0 ? itinLx.travelerCount : str4;
        List list5 = (i14 & 128) != 0 ? itinLx.travelers : list2;
        LxPrice lxPrice2 = (i14 & 256) != 0 ? itinLx.price : lxPrice;
        String str16 = (i14 & 512) != 0 ? itinLx.voucherPrintURL : str5;
        String str17 = (i14 & 1024) != 0 ? itinLx.lxVoucherPrintURL : str6;
        ItinImage itinImage2 = (i14 & 2048) != 0 ? itinLx.highResImage : itinImage;
        String str18 = (i14 & 4096) != 0 ? itinLx.activityTitle : str7;
        List list6 = (i14 & Segment.SIZE) != 0 ? itinLx.vendorCustomerServiceOffices : list3;
        String str19 = str12;
        ItinTime itinTime3 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? itinLx.startTime : itinTime;
        ItinTime itinTime4 = (i14 & 32768) != 0 ? itinLx.endTime : itinTime2;
        String str20 = (i14 & 65536) != 0 ? itinLx.orderNumber : str8;
        String str21 = (i14 & 131072) != 0 ? itinLx.paymentModel : str9;
        String str22 = (i14 & 262144) != 0 ? itinLx.regionId : str10;
        String str23 = (i14 & 524288) != 0 ? itinLx.destinationRegionId : str11;
        TermsAndConditions termsAndConditions3 = (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? itinLx.termsAndConditions : termsAndConditions;
        if ((i14 & 2097152) != 0) {
            termsAndConditions2 = termsAndConditions3;
            cleanlinessInfo2 = itinLx.cleanlinessInfo;
        } else {
            cleanlinessInfo2 = cleanlinessInfo;
            termsAndConditions2 = termsAndConditions3;
        }
        return itinLx.copy(str19, bookingStatus2, str13, list4, lxItinLocation2, str14, str15, list5, lxPrice2, str16, str17, itinImage2, str18, list6, itinTime3, itinTime4, str20, str21, str22, str23, termsAndConditions2, cleanlinessInfo2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUniqueID() {
        return this.uniqueID;
    }

    /* renamed from: component10, reason: from getter */
    public final String getVoucherPrintURL() {
        return this.voucherPrintURL;
    }

    /* renamed from: component11, reason: from getter */
    public final String getLxVoucherPrintURL() {
        return this.lxVoucherPrintURL;
    }

    /* renamed from: component12, reason: from getter */
    public final ItinImage getHighResImage() {
        return this.highResImage;
    }

    /* renamed from: component13, reason: from getter */
    public final String getActivityTitle() {
        return this.activityTitle;
    }

    public final List<VendorCustomerServiceOffices> component14() {
        return this.vendorCustomerServiceOffices;
    }

    /* renamed from: component15, reason: from getter */
    public final ItinTime getStartTime() {
        return this.startTime;
    }

    /* renamed from: component16, reason: from getter */
    public final ItinTime getEndTime() {
        return this.endTime;
    }

    /* renamed from: component17, reason: from getter */
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    /* renamed from: component18, reason: from getter */
    public final String getPaymentModel() {
        return this.paymentModel;
    }

    /* renamed from: component19, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final BookingStatus getBookingStatus() {
        return this.bookingStatus;
    }

    /* renamed from: component20, reason: from getter */
    public final String getDestinationRegionId() {
        return this.destinationRegionId;
    }

    /* renamed from: component21, reason: from getter */
    public final TermsAndConditions getTermsAndConditions() {
        return this.termsAndConditions;
    }

    /* renamed from: component22, reason: from getter */
    public final CleanlinessInfo getCleanlinessInfo() {
        return this.cleanlinessInfo;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBookingStatusMessage() {
        return this.bookingStatusMessage;
    }

    public final List<LxItinLocation> component4() {
        return this.redemptionLocations;
    }

    /* renamed from: component5, reason: from getter */
    public final LxItinLocation getActivityLocation() {
        return this.activityLocation;
    }

    /* renamed from: component6, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    /* renamed from: component7, reason: from getter */
    public final String getTravelerCount() {
        return this.travelerCount;
    }

    public final List<Traveler> component8() {
        return this.travelers;
    }

    /* renamed from: component9, reason: from getter */
    public final LxPrice getPrice() {
        return this.price;
    }

    @NotNull
    public final ItinLx copy(String uniqueID, @NotNull BookingStatus bookingStatus, String bookingStatusMessage, List<LxItinLocation> redemptionLocations, LxItinLocation activityLocation, String activityId, String travelerCount, List<Traveler> travelers, LxPrice price, String voucherPrintURL, String lxVoucherPrintURL, ItinImage highResImage, String activityTitle, List<VendorCustomerServiceOffices> vendorCustomerServiceOffices, ItinTime startTime, ItinTime endTime, String orderNumber, String paymentModel, String regionId, String destinationRegionId, TermsAndConditions termsAndConditions, CleanlinessInfo cleanlinessInfo) {
        Intrinsics.checkNotNullParameter(bookingStatus, "bookingStatus");
        return new ItinLx(uniqueID, bookingStatus, bookingStatusMessage, redemptionLocations, activityLocation, activityId, travelerCount, travelers, price, voucherPrintURL, lxVoucherPrintURL, highResImage, activityTitle, vendorCustomerServiceOffices, startTime, endTime, orderNumber, paymentModel, regionId, destinationRegionId, termsAndConditions, cleanlinessInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItinLx)) {
            return false;
        }
        ItinLx itinLx = (ItinLx) other;
        return Intrinsics.m123810e(this.uniqueID, itinLx.uniqueID) && this.bookingStatus == itinLx.bookingStatus && Intrinsics.m123810e(this.bookingStatusMessage, itinLx.bookingStatusMessage) && Intrinsics.m123810e(this.redemptionLocations, itinLx.redemptionLocations) && Intrinsics.m123810e(this.activityLocation, itinLx.activityLocation) && Intrinsics.m123810e(this.activityId, itinLx.activityId) && Intrinsics.m123810e(this.travelerCount, itinLx.travelerCount) && Intrinsics.m123810e(this.travelers, itinLx.travelers) && Intrinsics.m123810e(this.price, itinLx.price) && Intrinsics.m123810e(this.voucherPrintURL, itinLx.voucherPrintURL) && Intrinsics.m123810e(this.lxVoucherPrintURL, itinLx.lxVoucherPrintURL) && Intrinsics.m123810e(this.highResImage, itinLx.highResImage) && Intrinsics.m123810e(this.activityTitle, itinLx.activityTitle) && Intrinsics.m123810e(this.vendorCustomerServiceOffices, itinLx.vendorCustomerServiceOffices) && Intrinsics.m123810e(this.startTime, itinLx.startTime) && Intrinsics.m123810e(this.endTime, itinLx.endTime) && Intrinsics.m123810e(this.orderNumber, itinLx.orderNumber) && Intrinsics.m123810e(this.paymentModel, itinLx.paymentModel) && Intrinsics.m123810e(this.regionId, itinLx.regionId) && Intrinsics.m123810e(this.destinationRegionId, itinLx.destinationRegionId) && Intrinsics.m123810e(this.termsAndConditions, itinLx.termsAndConditions) && Intrinsics.m123810e(this.cleanlinessInfo, itinLx.cleanlinessInfo);
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final LxItinLocation getActivityLocation() {
        return this.activityLocation;
    }

    public final String getActivityTitle() {
        return this.activityTitle;
    }

    @NotNull
    public final BookingStatus getBookingStatus() {
        return this.bookingStatus;
    }

    public final String getBookingStatusMessage() {
        return this.bookingStatusMessage;
    }

    public final CleanlinessInfo getCleanlinessInfo() {
        return this.cleanlinessInfo;
    }

    public final String getDestinationRegionId() {
        return this.destinationRegionId;
    }

    @Override // com.expedia.bookings.itin.tripstore.data.ItinProduct
    public ItinTime getEndTime() {
        return this.endTime;
    }

    public final ItinImage getHighResImage() {
        return this.highResImage;
    }

    public final String getLxVoucherPrintURL() {
        return this.lxVoucherPrintURL;
    }

    public final String getOrderNumber() {
        return this.orderNumber;
    }

    public final String getPaymentModel() {
        return this.paymentModel;
    }

    public final LxPrice getPrice() {
        return this.price;
    }

    public final List<LxItinLocation> getRedemptionLocations() {
        return this.redemptionLocations;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    @Override // com.expedia.bookings.itin.tripstore.data.ItinProduct
    public ItinTime getStartTime() {
        return this.startTime;
    }

    public final TermsAndConditions getTermsAndConditions() {
        return this.termsAndConditions;
    }

    public final String getTravelerCount() {
        return this.travelerCount;
    }

    public final List<Traveler> getTravelers() {
        return this.travelers;
    }

    @Override // com.expedia.bookings.itin.tripstore.data.ItinProduct
    public String getUniqueID() {
        return this.uniqueID;
    }

    public final List<VendorCustomerServiceOffices> getVendorCustomerServiceOffices() {
        return this.vendorCustomerServiceOffices;
    }

    public final String getVoucherPrintURL() {
        return this.voucherPrintURL;
    }

    public int hashCode() {
        String str = this.uniqueID;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.bookingStatus.hashCode()) * 31;
        String str2 = this.bookingStatusMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<LxItinLocation> list = this.redemptionLocations;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        LxItinLocation lxItinLocation = this.activityLocation;
        int iHashCode4 = (iHashCode3 + (lxItinLocation == null ? 0 : lxItinLocation.hashCode())) * 31;
        String str3 = this.activityId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.travelerCount;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<Traveler> list2 = this.travelers;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        LxPrice lxPrice = this.price;
        int iHashCode8 = (iHashCode7 + (lxPrice == null ? 0 : lxPrice.hashCode())) * 31;
        String str5 = this.voucherPrintURL;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.lxVoucherPrintURL;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ItinImage itinImage = this.highResImage;
        int iHashCode11 = (iHashCode10 + (itinImage == null ? 0 : itinImage.hashCode())) * 31;
        String str7 = this.activityTitle;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<VendorCustomerServiceOffices> list3 = this.vendorCustomerServiceOffices;
        int iHashCode13 = (iHashCode12 + (list3 == null ? 0 : list3.hashCode())) * 31;
        ItinTime itinTime = this.startTime;
        int iHashCode14 = (iHashCode13 + (itinTime == null ? 0 : itinTime.hashCode())) * 31;
        ItinTime itinTime2 = this.endTime;
        int iHashCode15 = (iHashCode14 + (itinTime2 == null ? 0 : itinTime2.hashCode())) * 31;
        String str8 = this.orderNumber;
        int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.paymentModel;
        int iHashCode17 = (iHashCode16 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.regionId;
        int iHashCode18 = (iHashCode17 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.destinationRegionId;
        int iHashCode19 = (iHashCode18 + (str11 == null ? 0 : str11.hashCode())) * 31;
        TermsAndConditions termsAndConditions = this.termsAndConditions;
        int iHashCode20 = (iHashCode19 + (termsAndConditions == null ? 0 : termsAndConditions.hashCode())) * 31;
        CleanlinessInfo cleanlinessInfo = this.cleanlinessInfo;
        return iHashCode20 + (cleanlinessInfo != null ? cleanlinessInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ItinLx(uniqueID=" + this.uniqueID + ", bookingStatus=" + this.bookingStatus + ", bookingStatusMessage=" + this.bookingStatusMessage + ", redemptionLocations=" + this.redemptionLocations + ", activityLocation=" + this.activityLocation + ", activityId=" + this.activityId + ", travelerCount=" + this.travelerCount + ", travelers=" + this.travelers + ", price=" + this.price + ", voucherPrintURL=" + this.voucherPrintURL + ", lxVoucherPrintURL=" + this.lxVoucherPrintURL + ", highResImage=" + this.highResImage + ", activityTitle=" + this.activityTitle + ", vendorCustomerServiceOffices=" + this.vendorCustomerServiceOffices + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", orderNumber=" + this.orderNumber + ", paymentModel=" + this.paymentModel + ", regionId=" + this.regionId + ", destinationRegionId=" + this.destinationRegionId + ", termsAndConditions=" + this.termsAndConditions + ", cleanlinessInfo=" + this.cleanlinessInfo + ")";
    }
}
