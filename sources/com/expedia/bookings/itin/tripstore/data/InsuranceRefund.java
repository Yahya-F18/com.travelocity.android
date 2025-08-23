package com.expedia.bookings.itin.tripstore.data;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/InsuranceRefund;", "", AppsFlyerConstants.PRICE, "Lcom/expedia/bookings/itin/tripstore/data/CurrencyAmountInfo;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/CurrencyAmountInfo;)V", "getPrice", "()Lcom/expedia/bookings/itin/tripstore/data/CurrencyAmountInfo;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class InsuranceRefund {
    private final CurrencyAmountInfo price;

    public InsuranceRefund(CurrencyAmountInfo currencyAmountInfo) {
        this.price = currencyAmountInfo;
    }

    public static /* synthetic */ InsuranceRefund copy$default(InsuranceRefund insuranceRefund, CurrencyAmountInfo currencyAmountInfo, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            currencyAmountInfo = insuranceRefund.price;
        }
        return insuranceRefund.copy(currencyAmountInfo);
    }

    /* renamed from: component1, reason: from getter */
    public final CurrencyAmountInfo getPrice() {
        return this.price;
    }

    @NotNull
    public final InsuranceRefund copy(CurrencyAmountInfo price) {
        return new InsuranceRefund(price);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InsuranceRefund) && Intrinsics.m123810e(this.price, ((InsuranceRefund) other).price);
    }

    public final CurrencyAmountInfo getPrice() {
        return this.price;
    }

    public int hashCode() {
        CurrencyAmountInfo currencyAmountInfo = this.price;
        if (currencyAmountInfo == null) {
            return 0;
        }
        return currencyAmountInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "InsuranceRefund(price=" + this.price + ")";
    }
}
