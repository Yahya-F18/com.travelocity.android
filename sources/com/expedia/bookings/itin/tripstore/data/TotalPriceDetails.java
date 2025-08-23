package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinHotel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B³\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\bHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÕ\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019¨\u0006A"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TotalPriceDetails;", "", "primaryCurrencyCode", "", "totalPOSCurrencyCode", "totalFormatted", "mandatoryHotelFeesFormatted", "priceDetailsPerDay", "", "Lcom/expedia/bookings/itin/tripstore/data/HotelRoomPriceDetails;", "base", "extraGuestChargesFormatted", "taxesAndFeesFormatted", "adjustmentForCouponFormatted", "totalPOSFormatted", "total", "totalExpediaCollectAmountFormatted", "averagePricePerDay", "chargedTotalFormatted", "hotelFeeDetailsList", "Lcom/expedia/bookings/itin/tripstore/data/HotelFeeDetails;", "ecAgencyDisclaimer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getPrimaryCurrencyCode", "()Ljava/lang/String;", "getTotalPOSCurrencyCode", "getTotalFormatted", "getMandatoryHotelFeesFormatted", "getPriceDetailsPerDay", "()Ljava/util/List;", "getBase", "getExtraGuestChargesFormatted", "getTaxesAndFeesFormatted", "getAdjustmentForCouponFormatted", "getTotalPOSFormatted", "getTotal", "getTotalExpediaCollectAmountFormatted", "getAveragePricePerDay", "getChargedTotalFormatted", "getHotelFeeDetailsList", "getEcAgencyDisclaimer", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TotalPriceDetails {
    private final String adjustmentForCouponFormatted;
    private final String averagePricePerDay;
    private final String base;
    private final String chargedTotalFormatted;
    private final String ecAgencyDisclaimer;
    private final String extraGuestChargesFormatted;
    private final List<HotelFeeDetails> hotelFeeDetailsList;
    private final String mandatoryHotelFeesFormatted;
    private final List<HotelRoomPriceDetails> priceDetailsPerDay;
    private final String primaryCurrencyCode;
    private final String taxesAndFeesFormatted;
    private final String total;
    private final String totalExpediaCollectAmountFormatted;
    private final String totalFormatted;
    private final String totalPOSCurrencyCode;
    private final String totalPOSFormatted;

    public TotalPriceDetails(String str, String str2, String str3, String str4, List<HotelRoomPriceDetails> list, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, List<HotelFeeDetails> list2, String str14) {
        this.primaryCurrencyCode = str;
        this.totalPOSCurrencyCode = str2;
        this.totalFormatted = str3;
        this.mandatoryHotelFeesFormatted = str4;
        this.priceDetailsPerDay = list;
        this.base = str5;
        this.extraGuestChargesFormatted = str6;
        this.taxesAndFeesFormatted = str7;
        this.adjustmentForCouponFormatted = str8;
        this.totalPOSFormatted = str9;
        this.total = str10;
        this.totalExpediaCollectAmountFormatted = str11;
        this.averagePricePerDay = str12;
        this.chargedTotalFormatted = str13;
        this.hotelFeeDetailsList = list2;
        this.ecAgencyDisclaimer = str14;
    }

    /* renamed from: component1, reason: from getter */
    public final String getPrimaryCurrencyCode() {
        return this.primaryCurrencyCode;
    }

    /* renamed from: component10, reason: from getter */
    public final String getTotalPOSFormatted() {
        return this.totalPOSFormatted;
    }

    /* renamed from: component11, reason: from getter */
    public final String getTotal() {
        return this.total;
    }

    /* renamed from: component12, reason: from getter */
    public final String getTotalExpediaCollectAmountFormatted() {
        return this.totalExpediaCollectAmountFormatted;
    }

    /* renamed from: component13, reason: from getter */
    public final String getAveragePricePerDay() {
        return this.averagePricePerDay;
    }

    /* renamed from: component14, reason: from getter */
    public final String getChargedTotalFormatted() {
        return this.chargedTotalFormatted;
    }

    public final List<HotelFeeDetails> component15() {
        return this.hotelFeeDetailsList;
    }

    /* renamed from: component16, reason: from getter */
    public final String getEcAgencyDisclaimer() {
        return this.ecAgencyDisclaimer;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTotalPOSCurrencyCode() {
        return this.totalPOSCurrencyCode;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTotalFormatted() {
        return this.totalFormatted;
    }

    /* renamed from: component4, reason: from getter */
    public final String getMandatoryHotelFeesFormatted() {
        return this.mandatoryHotelFeesFormatted;
    }

    public final List<HotelRoomPriceDetails> component5() {
        return this.priceDetailsPerDay;
    }

    /* renamed from: component6, reason: from getter */
    public final String getBase() {
        return this.base;
    }

    /* renamed from: component7, reason: from getter */
    public final String getExtraGuestChargesFormatted() {
        return this.extraGuestChargesFormatted;
    }

    /* renamed from: component8, reason: from getter */
    public final String getTaxesAndFeesFormatted() {
        return this.taxesAndFeesFormatted;
    }

    /* renamed from: component9, reason: from getter */
    public final String getAdjustmentForCouponFormatted() {
        return this.adjustmentForCouponFormatted;
    }

    @NotNull
    public final TotalPriceDetails copy(String primaryCurrencyCode, String totalPOSCurrencyCode, String totalFormatted, String mandatoryHotelFeesFormatted, List<HotelRoomPriceDetails> priceDetailsPerDay, String base, String extraGuestChargesFormatted, String taxesAndFeesFormatted, String adjustmentForCouponFormatted, String totalPOSFormatted, String total, String totalExpediaCollectAmountFormatted, String averagePricePerDay, String chargedTotalFormatted, List<HotelFeeDetails> hotelFeeDetailsList, String ecAgencyDisclaimer) {
        return new TotalPriceDetails(primaryCurrencyCode, totalPOSCurrencyCode, totalFormatted, mandatoryHotelFeesFormatted, priceDetailsPerDay, base, extraGuestChargesFormatted, taxesAndFeesFormatted, adjustmentForCouponFormatted, totalPOSFormatted, total, totalExpediaCollectAmountFormatted, averagePricePerDay, chargedTotalFormatted, hotelFeeDetailsList, ecAgencyDisclaimer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TotalPriceDetails)) {
            return false;
        }
        TotalPriceDetails totalPriceDetails = (TotalPriceDetails) other;
        return Intrinsics.m123810e(this.primaryCurrencyCode, totalPriceDetails.primaryCurrencyCode) && Intrinsics.m123810e(this.totalPOSCurrencyCode, totalPriceDetails.totalPOSCurrencyCode) && Intrinsics.m123810e(this.totalFormatted, totalPriceDetails.totalFormatted) && Intrinsics.m123810e(this.mandatoryHotelFeesFormatted, totalPriceDetails.mandatoryHotelFeesFormatted) && Intrinsics.m123810e(this.priceDetailsPerDay, totalPriceDetails.priceDetailsPerDay) && Intrinsics.m123810e(this.base, totalPriceDetails.base) && Intrinsics.m123810e(this.extraGuestChargesFormatted, totalPriceDetails.extraGuestChargesFormatted) && Intrinsics.m123810e(this.taxesAndFeesFormatted, totalPriceDetails.taxesAndFeesFormatted) && Intrinsics.m123810e(this.adjustmentForCouponFormatted, totalPriceDetails.adjustmentForCouponFormatted) && Intrinsics.m123810e(this.totalPOSFormatted, totalPriceDetails.totalPOSFormatted) && Intrinsics.m123810e(this.total, totalPriceDetails.total) && Intrinsics.m123810e(this.totalExpediaCollectAmountFormatted, totalPriceDetails.totalExpediaCollectAmountFormatted) && Intrinsics.m123810e(this.averagePricePerDay, totalPriceDetails.averagePricePerDay) && Intrinsics.m123810e(this.chargedTotalFormatted, totalPriceDetails.chargedTotalFormatted) && Intrinsics.m123810e(this.hotelFeeDetailsList, totalPriceDetails.hotelFeeDetailsList) && Intrinsics.m123810e(this.ecAgencyDisclaimer, totalPriceDetails.ecAgencyDisclaimer);
    }

    public final String getAdjustmentForCouponFormatted() {
        return this.adjustmentForCouponFormatted;
    }

    public final String getAveragePricePerDay() {
        return this.averagePricePerDay;
    }

    public final String getBase() {
        return this.base;
    }

    public final String getChargedTotalFormatted() {
        return this.chargedTotalFormatted;
    }

    public final String getEcAgencyDisclaimer() {
        return this.ecAgencyDisclaimer;
    }

    public final String getExtraGuestChargesFormatted() {
        return this.extraGuestChargesFormatted;
    }

    public final List<HotelFeeDetails> getHotelFeeDetailsList() {
        return this.hotelFeeDetailsList;
    }

    public final String getMandatoryHotelFeesFormatted() {
        return this.mandatoryHotelFeesFormatted;
    }

    public final List<HotelRoomPriceDetails> getPriceDetailsPerDay() {
        return this.priceDetailsPerDay;
    }

    public final String getPrimaryCurrencyCode() {
        return this.primaryCurrencyCode;
    }

    public final String getTaxesAndFeesFormatted() {
        return this.taxesAndFeesFormatted;
    }

    public final String getTotal() {
        return this.total;
    }

    public final String getTotalExpediaCollectAmountFormatted() {
        return this.totalExpediaCollectAmountFormatted;
    }

    public final String getTotalFormatted() {
        return this.totalFormatted;
    }

    public final String getTotalPOSCurrencyCode() {
        return this.totalPOSCurrencyCode;
    }

    public final String getTotalPOSFormatted() {
        return this.totalPOSFormatted;
    }

    public int hashCode() {
        String str = this.primaryCurrencyCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.totalPOSCurrencyCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.totalFormatted;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mandatoryHotelFeesFormatted;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<HotelRoomPriceDetails> list = this.priceDetailsPerDay;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.base;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.extraGuestChargesFormatted;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.taxesAndFeesFormatted;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.adjustmentForCouponFormatted;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.totalPOSFormatted;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.total;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.totalExpediaCollectAmountFormatted;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.averagePricePerDay;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.chargedTotalFormatted;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        List<HotelFeeDetails> list2 = this.hotelFeeDetailsList;
        int iHashCode15 = (iHashCode14 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str14 = this.ecAgencyDisclaimer;
        return iHashCode15 + (str14 != null ? str14.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TotalPriceDetails(primaryCurrencyCode=" + this.primaryCurrencyCode + ", totalPOSCurrencyCode=" + this.totalPOSCurrencyCode + ", totalFormatted=" + this.totalFormatted + ", mandatoryHotelFeesFormatted=" + this.mandatoryHotelFeesFormatted + ", priceDetailsPerDay=" + this.priceDetailsPerDay + ", base=" + this.base + ", extraGuestChargesFormatted=" + this.extraGuestChargesFormatted + ", taxesAndFeesFormatted=" + this.taxesAndFeesFormatted + ", adjustmentForCouponFormatted=" + this.adjustmentForCouponFormatted + ", totalPOSFormatted=" + this.totalPOSFormatted + ", total=" + this.total + ", totalExpediaCollectAmountFormatted=" + this.totalExpediaCollectAmountFormatted + ", averagePricePerDay=" + this.averagePricePerDay + ", chargedTotalFormatted=" + this.chargedTotalFormatted + ", hotelFeeDetailsList=" + this.hotelFeeDetailsList + ", ecAgencyDisclaimer=" + this.ecAgencyDisclaimer + ")";
    }
}
