package com.expedia.bookings.data.hotels;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SingleUnitOffer.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/SingleUnitOffer;", "", "id", "", "leadPrice", "Lcom/expedia/bookings/data/hotels/PriceSummaryItem;", "totalPrice", "priceDescription", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/hotels/PriceSummaryItem;Lcom/expedia/bookings/data/hotels/PriceSummaryItem;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLeadPrice", "()Lcom/expedia/bookings/data/hotels/PriceSummaryItem;", "getTotalPrice", "getPriceDescription", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SingleUnitOffer {

    @NotNull
    private final String id;
    private final PriceSummaryItem leadPrice;
    private final String priceDescription;
    private final PriceSummaryItem totalPrice;

    public SingleUnitOffer(@NotNull String id4, PriceSummaryItem priceSummaryItem, PriceSummaryItem priceSummaryItem2, String str) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.id = id4;
        this.leadPrice = priceSummaryItem;
        this.totalPrice = priceSummaryItem2;
        this.priceDescription = str;
    }

    public static /* synthetic */ SingleUnitOffer copy$default(SingleUnitOffer singleUnitOffer, String str, PriceSummaryItem priceSummaryItem, PriceSummaryItem priceSummaryItem2, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = singleUnitOffer.id;
        }
        if ((i14 & 2) != 0) {
            priceSummaryItem = singleUnitOffer.leadPrice;
        }
        if ((i14 & 4) != 0) {
            priceSummaryItem2 = singleUnitOffer.totalPrice;
        }
        if ((i14 & 8) != 0) {
            str2 = singleUnitOffer.priceDescription;
        }
        return singleUnitOffer.copy(str, priceSummaryItem, priceSummaryItem2, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final PriceSummaryItem getLeadPrice() {
        return this.leadPrice;
    }

    /* renamed from: component3, reason: from getter */
    public final PriceSummaryItem getTotalPrice() {
        return this.totalPrice;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPriceDescription() {
        return this.priceDescription;
    }

    @NotNull
    public final SingleUnitOffer copy(@NotNull String id4, PriceSummaryItem leadPrice, PriceSummaryItem totalPrice, String priceDescription) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return new SingleUnitOffer(id4, leadPrice, totalPrice, priceDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingleUnitOffer)) {
            return false;
        }
        SingleUnitOffer singleUnitOffer = (SingleUnitOffer) other;
        return Intrinsics.m123810e(this.id, singleUnitOffer.id) && Intrinsics.m123810e(this.leadPrice, singleUnitOffer.leadPrice) && Intrinsics.m123810e(this.totalPrice, singleUnitOffer.totalPrice) && Intrinsics.m123810e(this.priceDescription, singleUnitOffer.priceDescription);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final PriceSummaryItem getLeadPrice() {
        return this.leadPrice;
    }

    public final String getPriceDescription() {
        return this.priceDescription;
    }

    public final PriceSummaryItem getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        PriceSummaryItem priceSummaryItem = this.leadPrice;
        int iHashCode2 = (iHashCode + (priceSummaryItem == null ? 0 : priceSummaryItem.hashCode())) * 31;
        PriceSummaryItem priceSummaryItem2 = this.totalPrice;
        int iHashCode3 = (iHashCode2 + (priceSummaryItem2 == null ? 0 : priceSummaryItem2.hashCode())) * 31;
        String str = this.priceDescription;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SingleUnitOffer(id=" + this.id + ", leadPrice=" + this.leadPrice + ", totalPrice=" + this.totalPrice + ", priceDescription=" + this.priceDescription + ")";
    }
}
