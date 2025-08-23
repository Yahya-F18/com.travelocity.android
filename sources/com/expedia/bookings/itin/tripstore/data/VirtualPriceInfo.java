package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/VirtualPriceInfo;", "", "virtualCurrencyAmountLocalized", "", "virtualCurrencyRewardsProgramName", "netWorthOfVirtualCurrencyLocalized", "netWorthOfVirtualCurrency", "Lcom/expedia/bookings/itin/tripstore/data/CurrencyAmountInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/CurrencyAmountInfo;)V", "getVirtualCurrencyAmountLocalized", "()Ljava/lang/String;", "getVirtualCurrencyRewardsProgramName", "getNetWorthOfVirtualCurrencyLocalized", "getNetWorthOfVirtualCurrency", "()Lcom/expedia/bookings/itin/tripstore/data/CurrencyAmountInfo;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class VirtualPriceInfo {
    private final CurrencyAmountInfo netWorthOfVirtualCurrency;
    private final String netWorthOfVirtualCurrencyLocalized;
    private final String virtualCurrencyAmountLocalized;
    private final String virtualCurrencyRewardsProgramName;

    public VirtualPriceInfo(String str, String str2, String str3, CurrencyAmountInfo currencyAmountInfo) {
        this.virtualCurrencyAmountLocalized = str;
        this.virtualCurrencyRewardsProgramName = str2;
        this.netWorthOfVirtualCurrencyLocalized = str3;
        this.netWorthOfVirtualCurrency = currencyAmountInfo;
    }

    public static /* synthetic */ VirtualPriceInfo copy$default(VirtualPriceInfo virtualPriceInfo, String str, String str2, String str3, CurrencyAmountInfo currencyAmountInfo, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = virtualPriceInfo.virtualCurrencyAmountLocalized;
        }
        if ((i14 & 2) != 0) {
            str2 = virtualPriceInfo.virtualCurrencyRewardsProgramName;
        }
        if ((i14 & 4) != 0) {
            str3 = virtualPriceInfo.netWorthOfVirtualCurrencyLocalized;
        }
        if ((i14 & 8) != 0) {
            currencyAmountInfo = virtualPriceInfo.netWorthOfVirtualCurrency;
        }
        return virtualPriceInfo.copy(str, str2, str3, currencyAmountInfo);
    }

    /* renamed from: component1, reason: from getter */
    public final String getVirtualCurrencyAmountLocalized() {
        return this.virtualCurrencyAmountLocalized;
    }

    /* renamed from: component2, reason: from getter */
    public final String getVirtualCurrencyRewardsProgramName() {
        return this.virtualCurrencyRewardsProgramName;
    }

    /* renamed from: component3, reason: from getter */
    public final String getNetWorthOfVirtualCurrencyLocalized() {
        return this.netWorthOfVirtualCurrencyLocalized;
    }

    /* renamed from: component4, reason: from getter */
    public final CurrencyAmountInfo getNetWorthOfVirtualCurrency() {
        return this.netWorthOfVirtualCurrency;
    }

    @NotNull
    public final VirtualPriceInfo copy(String virtualCurrencyAmountLocalized, String virtualCurrencyRewardsProgramName, String netWorthOfVirtualCurrencyLocalized, CurrencyAmountInfo netWorthOfVirtualCurrency) {
        return new VirtualPriceInfo(virtualCurrencyAmountLocalized, virtualCurrencyRewardsProgramName, netWorthOfVirtualCurrencyLocalized, netWorthOfVirtualCurrency);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualPriceInfo)) {
            return false;
        }
        VirtualPriceInfo virtualPriceInfo = (VirtualPriceInfo) other;
        return Intrinsics.m123810e(this.virtualCurrencyAmountLocalized, virtualPriceInfo.virtualCurrencyAmountLocalized) && Intrinsics.m123810e(this.virtualCurrencyRewardsProgramName, virtualPriceInfo.virtualCurrencyRewardsProgramName) && Intrinsics.m123810e(this.netWorthOfVirtualCurrencyLocalized, virtualPriceInfo.netWorthOfVirtualCurrencyLocalized) && Intrinsics.m123810e(this.netWorthOfVirtualCurrency, virtualPriceInfo.netWorthOfVirtualCurrency);
    }

    public final CurrencyAmountInfo getNetWorthOfVirtualCurrency() {
        return this.netWorthOfVirtualCurrency;
    }

    public final String getNetWorthOfVirtualCurrencyLocalized() {
        return this.netWorthOfVirtualCurrencyLocalized;
    }

    public final String getVirtualCurrencyAmountLocalized() {
        return this.virtualCurrencyAmountLocalized;
    }

    public final String getVirtualCurrencyRewardsProgramName() {
        return this.virtualCurrencyRewardsProgramName;
    }

    public int hashCode() {
        String str = this.virtualCurrencyAmountLocalized;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.virtualCurrencyRewardsProgramName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.netWorthOfVirtualCurrencyLocalized;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CurrencyAmountInfo currencyAmountInfo = this.netWorthOfVirtualCurrency;
        return iHashCode3 + (currencyAmountInfo != null ? currencyAmountInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VirtualPriceInfo(virtualCurrencyAmountLocalized=" + this.virtualCurrencyAmountLocalized + ", virtualCurrencyRewardsProgramName=" + this.virtualCurrencyRewardsProgramName + ", netWorthOfVirtualCurrencyLocalized=" + this.netWorthOfVirtualCurrencyLocalized + ", netWorthOfVirtualCurrency=" + this.netWorthOfVirtualCurrency + ")";
    }
}
