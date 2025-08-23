package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinCar.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008d\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/CarPrice;", "", "total", "", "totalFormatted", "mileageChargesDescription", "baseFormatted", "taxesFormatted", "currency", "expediaCollectPriceBreakdownList", "Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownList;", "vendorCollectPriceBreakdownList", "currencyName", "extraDayChargesFormatted", "extraHourChargesFormatted", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownList;Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTotal", "()Ljava/lang/String;", "getTotalFormatted", "getMileageChargesDescription", "getBaseFormatted", "getTaxesFormatted", "getCurrency", "getExpediaCollectPriceBreakdownList", "()Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownList;", "getVendorCollectPriceBreakdownList", "getCurrencyName", "getExtraDayChargesFormatted", "getExtraHourChargesFormatted", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CarPrice {
    private final String baseFormatted;
    private final String currency;
    private final String currencyName;
    private final CarPriceBreakdownList expediaCollectPriceBreakdownList;
    private final String extraDayChargesFormatted;
    private final String extraHourChargesFormatted;
    private final String mileageChargesDescription;
    private final String taxesFormatted;
    private final String total;
    private final String totalFormatted;
    private final CarPriceBreakdownList vendorCollectPriceBreakdownList;

    public CarPrice(String str, String str2, String str3, String str4, String str5, String str6, CarPriceBreakdownList carPriceBreakdownList, CarPriceBreakdownList carPriceBreakdownList2, String str7, String str8, String str9) {
        this.total = str;
        this.totalFormatted = str2;
        this.mileageChargesDescription = str3;
        this.baseFormatted = str4;
        this.taxesFormatted = str5;
        this.currency = str6;
        this.expediaCollectPriceBreakdownList = carPriceBreakdownList;
        this.vendorCollectPriceBreakdownList = carPriceBreakdownList2;
        this.currencyName = str7;
        this.extraDayChargesFormatted = str8;
        this.extraHourChargesFormatted = str9;
    }

    public static /* synthetic */ CarPrice copy$default(CarPrice carPrice, String str, String str2, String str3, String str4, String str5, String str6, CarPriceBreakdownList carPriceBreakdownList, CarPriceBreakdownList carPriceBreakdownList2, String str7, String str8, String str9, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = carPrice.total;
        }
        if ((i14 & 2) != 0) {
            str2 = carPrice.totalFormatted;
        }
        if ((i14 & 4) != 0) {
            str3 = carPrice.mileageChargesDescription;
        }
        if ((i14 & 8) != 0) {
            str4 = carPrice.baseFormatted;
        }
        if ((i14 & 16) != 0) {
            str5 = carPrice.taxesFormatted;
        }
        if ((i14 & 32) != 0) {
            str6 = carPrice.currency;
        }
        if ((i14 & 64) != 0) {
            carPriceBreakdownList = carPrice.expediaCollectPriceBreakdownList;
        }
        if ((i14 & 128) != 0) {
            carPriceBreakdownList2 = carPrice.vendorCollectPriceBreakdownList;
        }
        if ((i14 & 256) != 0) {
            str7 = carPrice.currencyName;
        }
        if ((i14 & 512) != 0) {
            str8 = carPrice.extraDayChargesFormatted;
        }
        if ((i14 & 1024) != 0) {
            str9 = carPrice.extraHourChargesFormatted;
        }
        String str10 = str8;
        String str11 = str9;
        CarPriceBreakdownList carPriceBreakdownList3 = carPriceBreakdownList2;
        String str12 = str7;
        String str13 = str6;
        CarPriceBreakdownList carPriceBreakdownList4 = carPriceBreakdownList;
        String str14 = str5;
        String str15 = str3;
        return carPrice.copy(str, str2, str15, str4, str14, str13, carPriceBreakdownList4, carPriceBreakdownList3, str12, str10, str11);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTotal() {
        return this.total;
    }

    /* renamed from: component10, reason: from getter */
    public final String getExtraDayChargesFormatted() {
        return this.extraDayChargesFormatted;
    }

    /* renamed from: component11, reason: from getter */
    public final String getExtraHourChargesFormatted() {
        return this.extraHourChargesFormatted;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTotalFormatted() {
        return this.totalFormatted;
    }

    /* renamed from: component3, reason: from getter */
    public final String getMileageChargesDescription() {
        return this.mileageChargesDescription;
    }

    /* renamed from: component4, reason: from getter */
    public final String getBaseFormatted() {
        return this.baseFormatted;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTaxesFormatted() {
        return this.taxesFormatted;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* renamed from: component7, reason: from getter */
    public final CarPriceBreakdownList getExpediaCollectPriceBreakdownList() {
        return this.expediaCollectPriceBreakdownList;
    }

    /* renamed from: component8, reason: from getter */
    public final CarPriceBreakdownList getVendorCollectPriceBreakdownList() {
        return this.vendorCollectPriceBreakdownList;
    }

    /* renamed from: component9, reason: from getter */
    public final String getCurrencyName() {
        return this.currencyName;
    }

    @NotNull
    public final CarPrice copy(String total, String totalFormatted, String mileageChargesDescription, String baseFormatted, String taxesFormatted, String currency, CarPriceBreakdownList expediaCollectPriceBreakdownList, CarPriceBreakdownList vendorCollectPriceBreakdownList, String currencyName, String extraDayChargesFormatted, String extraHourChargesFormatted) {
        return new CarPrice(total, totalFormatted, mileageChargesDescription, baseFormatted, taxesFormatted, currency, expediaCollectPriceBreakdownList, vendorCollectPriceBreakdownList, currencyName, extraDayChargesFormatted, extraHourChargesFormatted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarPrice)) {
            return false;
        }
        CarPrice carPrice = (CarPrice) other;
        return Intrinsics.m123810e(this.total, carPrice.total) && Intrinsics.m123810e(this.totalFormatted, carPrice.totalFormatted) && Intrinsics.m123810e(this.mileageChargesDescription, carPrice.mileageChargesDescription) && Intrinsics.m123810e(this.baseFormatted, carPrice.baseFormatted) && Intrinsics.m123810e(this.taxesFormatted, carPrice.taxesFormatted) && Intrinsics.m123810e(this.currency, carPrice.currency) && Intrinsics.m123810e(this.expediaCollectPriceBreakdownList, carPrice.expediaCollectPriceBreakdownList) && Intrinsics.m123810e(this.vendorCollectPriceBreakdownList, carPrice.vendorCollectPriceBreakdownList) && Intrinsics.m123810e(this.currencyName, carPrice.currencyName) && Intrinsics.m123810e(this.extraDayChargesFormatted, carPrice.extraDayChargesFormatted) && Intrinsics.m123810e(this.extraHourChargesFormatted, carPrice.extraHourChargesFormatted);
    }

    public final String getBaseFormatted() {
        return this.baseFormatted;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getCurrencyName() {
        return this.currencyName;
    }

    public final CarPriceBreakdownList getExpediaCollectPriceBreakdownList() {
        return this.expediaCollectPriceBreakdownList;
    }

    public final String getExtraDayChargesFormatted() {
        return this.extraDayChargesFormatted;
    }

    public final String getExtraHourChargesFormatted() {
        return this.extraHourChargesFormatted;
    }

    public final String getMileageChargesDescription() {
        return this.mileageChargesDescription;
    }

    public final String getTaxesFormatted() {
        return this.taxesFormatted;
    }

    public final String getTotal() {
        return this.total;
    }

    public final String getTotalFormatted() {
        return this.totalFormatted;
    }

    public final CarPriceBreakdownList getVendorCollectPriceBreakdownList() {
        return this.vendorCollectPriceBreakdownList;
    }

    public int hashCode() {
        String str = this.total;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.totalFormatted;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mileageChargesDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.baseFormatted;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.taxesFormatted;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.currency;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        CarPriceBreakdownList carPriceBreakdownList = this.expediaCollectPriceBreakdownList;
        int iHashCode7 = (iHashCode6 + (carPriceBreakdownList == null ? 0 : carPriceBreakdownList.hashCode())) * 31;
        CarPriceBreakdownList carPriceBreakdownList2 = this.vendorCollectPriceBreakdownList;
        int iHashCode8 = (iHashCode7 + (carPriceBreakdownList2 == null ? 0 : carPriceBreakdownList2.hashCode())) * 31;
        String str7 = this.currencyName;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.extraDayChargesFormatted;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.extraHourChargesFormatted;
        return iHashCode10 + (str9 != null ? str9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarPrice(total=" + this.total + ", totalFormatted=" + this.totalFormatted + ", mileageChargesDescription=" + this.mileageChargesDescription + ", baseFormatted=" + this.baseFormatted + ", taxesFormatted=" + this.taxesFormatted + ", currency=" + this.currency + ", expediaCollectPriceBreakdownList=" + this.expediaCollectPriceBreakdownList + ", vendorCollectPriceBreakdownList=" + this.vendorCollectPriceBreakdownList + ", currencyName=" + this.currencyName + ", extraDayChargesFormatted=" + this.extraDayChargesFormatted + ", extraHourChargesFormatted=" + this.extraHourChargesFormatted + ")";
    }
}
