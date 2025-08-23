package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/Points;", "", "localizedPaidPrice", "", "virtualPricePaidUsingThisPaymentType", "Lcom/expedia/bookings/itin/tripstore/data/VirtualPriceInfo;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/VirtualPriceInfo;)V", "getLocalizedPaidPrice", "()Ljava/lang/String;", "getVirtualPricePaidUsingThisPaymentType", "()Lcom/expedia/bookings/itin/tripstore/data/VirtualPriceInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Points {
    private final String localizedPaidPrice;
    private final VirtualPriceInfo virtualPricePaidUsingThisPaymentType;

    public Points(String str, VirtualPriceInfo virtualPriceInfo) {
        this.localizedPaidPrice = str;
        this.virtualPricePaidUsingThisPaymentType = virtualPriceInfo;
    }

    public static /* synthetic */ Points copy$default(Points points, String str, VirtualPriceInfo virtualPriceInfo, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = points.localizedPaidPrice;
        }
        if ((i14 & 2) != 0) {
            virtualPriceInfo = points.virtualPricePaidUsingThisPaymentType;
        }
        return points.copy(str, virtualPriceInfo);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLocalizedPaidPrice() {
        return this.localizedPaidPrice;
    }

    /* renamed from: component2, reason: from getter */
    public final VirtualPriceInfo getVirtualPricePaidUsingThisPaymentType() {
        return this.virtualPricePaidUsingThisPaymentType;
    }

    @NotNull
    public final Points copy(String localizedPaidPrice, VirtualPriceInfo virtualPricePaidUsingThisPaymentType) {
        return new Points(localizedPaidPrice, virtualPricePaidUsingThisPaymentType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Points)) {
            return false;
        }
        Points points = (Points) other;
        return Intrinsics.m123810e(this.localizedPaidPrice, points.localizedPaidPrice) && Intrinsics.m123810e(this.virtualPricePaidUsingThisPaymentType, points.virtualPricePaidUsingThisPaymentType);
    }

    public final String getLocalizedPaidPrice() {
        return this.localizedPaidPrice;
    }

    public final VirtualPriceInfo getVirtualPricePaidUsingThisPaymentType() {
        return this.virtualPricePaidUsingThisPaymentType;
    }

    public int hashCode() {
        String str = this.localizedPaidPrice;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        VirtualPriceInfo virtualPriceInfo = this.virtualPricePaidUsingThisPaymentType;
        return iHashCode + (virtualPriceInfo != null ? virtualPriceInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Points(localizedPaidPrice=" + this.localizedPaidPrice + ", virtualPricePaidUsingThisPaymentType=" + this.virtualPricePaidUsingThisPaymentType + ")";
    }
}
