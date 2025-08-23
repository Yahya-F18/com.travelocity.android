package com.expedia.bookings.data.flights;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpsellData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\bHÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/UpsellData;", "", "legs", "", "Lcom/expedia/bookings/data/flights/LegInformation;", "offers", "Lcom/expedia/bookings/data/flights/UpsellOffer;", "productKey", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getLegs", "()Ljava/util/List;", "getOffers", "getProductKey", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UpsellData {

    @NotNull
    private final List<List<LegInformation>> legs;

    @NotNull
    private final List<UpsellOffer> offers;

    @NotNull
    private final String productKey;

    /* JADX WARN: Multi-variable type inference failed */
    public UpsellData(@NotNull List<? extends List<LegInformation>> legs, @NotNull List<UpsellOffer> offers, @NotNull String productKey) {
        Intrinsics.checkNotNullParameter(legs, "legs");
        Intrinsics.checkNotNullParameter(offers, "offers");
        Intrinsics.checkNotNullParameter(productKey, "productKey");
        this.legs = legs;
        this.offers = offers;
        this.productKey = productKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpsellData copy$default(UpsellData upsellData, List list, List list2, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = upsellData.legs;
        }
        if ((i14 & 2) != 0) {
            list2 = upsellData.offers;
        }
        if ((i14 & 4) != 0) {
            str = upsellData.productKey;
        }
        return upsellData.copy(list, list2, str);
    }

    @NotNull
    public final List<List<LegInformation>> component1() {
        return this.legs;
    }

    @NotNull
    public final List<UpsellOffer> component2() {
        return this.offers;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getProductKey() {
        return this.productKey;
    }

    @NotNull
    public final UpsellData copy(@NotNull List<? extends List<LegInformation>> legs, @NotNull List<UpsellOffer> offers, @NotNull String productKey) {
        Intrinsics.checkNotNullParameter(legs, "legs");
        Intrinsics.checkNotNullParameter(offers, "offers");
        Intrinsics.checkNotNullParameter(productKey, "productKey");
        return new UpsellData(legs, offers, productKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpsellData)) {
            return false;
        }
        UpsellData upsellData = (UpsellData) other;
        return Intrinsics.m123810e(this.legs, upsellData.legs) && Intrinsics.m123810e(this.offers, upsellData.offers) && Intrinsics.m123810e(this.productKey, upsellData.productKey);
    }

    @NotNull
    public final List<List<LegInformation>> getLegs() {
        return this.legs;
    }

    @NotNull
    public final List<UpsellOffer> getOffers() {
        return this.offers;
    }

    @NotNull
    public final String getProductKey() {
        return this.productKey;
    }

    public int hashCode() {
        return (((this.legs.hashCode() * 31) + this.offers.hashCode()) * 31) + this.productKey.hashCode();
    }

    @NotNull
    public String toString() {
        return "UpsellData(legs=" + this.legs + ", offers=" + this.offers + ", productKey=" + this.productKey + ")";
    }
}
