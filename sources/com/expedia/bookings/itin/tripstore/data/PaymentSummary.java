package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/PaymentSummary;", "", "totalPaidLocalizedPrice", "", "totalPaidTaxAndFeesLocalizedPrice", "subTotalPaidLocalizedPrice", "totalPaidPrice", "Lcom/expedia/bookings/itin/tripstore/data/CurrencyAmountInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/CurrencyAmountInfo;)V", "getTotalPaidLocalizedPrice", "()Ljava/lang/String;", "getTotalPaidTaxAndFeesLocalizedPrice", "getSubTotalPaidLocalizedPrice", "getTotalPaidPrice", "()Lcom/expedia/bookings/itin/tripstore/data/CurrencyAmountInfo;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PaymentSummary {
    private final String subTotalPaidLocalizedPrice;
    private final String totalPaidLocalizedPrice;
    private final CurrencyAmountInfo totalPaidPrice;
    private final String totalPaidTaxAndFeesLocalizedPrice;

    public PaymentSummary(String str, String str2, String str3, CurrencyAmountInfo currencyAmountInfo) {
        this.totalPaidLocalizedPrice = str;
        this.totalPaidTaxAndFeesLocalizedPrice = str2;
        this.subTotalPaidLocalizedPrice = str3;
        this.totalPaidPrice = currencyAmountInfo;
    }

    public static /* synthetic */ PaymentSummary copy$default(PaymentSummary paymentSummary, String str, String str2, String str3, CurrencyAmountInfo currencyAmountInfo, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = paymentSummary.totalPaidLocalizedPrice;
        }
        if ((i14 & 2) != 0) {
            str2 = paymentSummary.totalPaidTaxAndFeesLocalizedPrice;
        }
        if ((i14 & 4) != 0) {
            str3 = paymentSummary.subTotalPaidLocalizedPrice;
        }
        if ((i14 & 8) != 0) {
            currencyAmountInfo = paymentSummary.totalPaidPrice;
        }
        return paymentSummary.copy(str, str2, str3, currencyAmountInfo);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTotalPaidLocalizedPrice() {
        return this.totalPaidLocalizedPrice;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTotalPaidTaxAndFeesLocalizedPrice() {
        return this.totalPaidTaxAndFeesLocalizedPrice;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSubTotalPaidLocalizedPrice() {
        return this.subTotalPaidLocalizedPrice;
    }

    /* renamed from: component4, reason: from getter */
    public final CurrencyAmountInfo getTotalPaidPrice() {
        return this.totalPaidPrice;
    }

    @NotNull
    public final PaymentSummary copy(String totalPaidLocalizedPrice, String totalPaidTaxAndFeesLocalizedPrice, String subTotalPaidLocalizedPrice, CurrencyAmountInfo totalPaidPrice) {
        return new PaymentSummary(totalPaidLocalizedPrice, totalPaidTaxAndFeesLocalizedPrice, subTotalPaidLocalizedPrice, totalPaidPrice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSummary)) {
            return false;
        }
        PaymentSummary paymentSummary = (PaymentSummary) other;
        return Intrinsics.m123810e(this.totalPaidLocalizedPrice, paymentSummary.totalPaidLocalizedPrice) && Intrinsics.m123810e(this.totalPaidTaxAndFeesLocalizedPrice, paymentSummary.totalPaidTaxAndFeesLocalizedPrice) && Intrinsics.m123810e(this.subTotalPaidLocalizedPrice, paymentSummary.subTotalPaidLocalizedPrice) && Intrinsics.m123810e(this.totalPaidPrice, paymentSummary.totalPaidPrice);
    }

    public final String getSubTotalPaidLocalizedPrice() {
        return this.subTotalPaidLocalizedPrice;
    }

    public final String getTotalPaidLocalizedPrice() {
        return this.totalPaidLocalizedPrice;
    }

    public final CurrencyAmountInfo getTotalPaidPrice() {
        return this.totalPaidPrice;
    }

    public final String getTotalPaidTaxAndFeesLocalizedPrice() {
        return this.totalPaidTaxAndFeesLocalizedPrice;
    }

    public int hashCode() {
        String str = this.totalPaidLocalizedPrice;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.totalPaidTaxAndFeesLocalizedPrice;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subTotalPaidLocalizedPrice;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CurrencyAmountInfo currencyAmountInfo = this.totalPaidPrice;
        return iHashCode3 + (currencyAmountInfo != null ? currencyAmountInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentSummary(totalPaidLocalizedPrice=" + this.totalPaidLocalizedPrice + ", totalPaidTaxAndFeesLocalizedPrice=" + this.totalPaidTaxAndFeesLocalizedPrice + ", subTotalPaidLocalizedPrice=" + this.subTotalPaidLocalizedPrice + ", totalPaidPrice=" + this.totalPaidPrice + ")";
    }
}
