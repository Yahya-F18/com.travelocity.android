package com.expedia.bookings.data.flights;

import com.expedia.bookings.platformfeatures.Money;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpsellData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003JI\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/UpsellOffer;", "", "deltaTotalPrice", "Lcom/expedia/bookings/platformfeatures/Money;", "totalPrice", "fareFamilyCodes", "", "", "legAttributes", "Lcom/expedia/bookings/data/flights/LegAttribute;", "restrictiveFareRules", "<init>", "(Lcom/expedia/bookings/platformfeatures/Money;Lcom/expedia/bookings/platformfeatures/Money;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getDeltaTotalPrice", "()Lcom/expedia/bookings/platformfeatures/Money;", "getTotalPrice", "getFareFamilyCodes", "()Ljava/util/List;", "getLegAttributes", "getRestrictiveFareRules", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UpsellOffer {

    @NotNull
    private final Money deltaTotalPrice;

    @NotNull
    private final List<String> fareFamilyCodes;

    @NotNull
    private final List<LegAttribute> legAttributes;
    private final String restrictiveFareRules;

    @NotNull
    private final Money totalPrice;

    public UpsellOffer(@NotNull Money deltaTotalPrice, @NotNull Money totalPrice, @NotNull List<String> fareFamilyCodes, @NotNull List<LegAttribute> legAttributes, String str) {
        Intrinsics.checkNotNullParameter(deltaTotalPrice, "deltaTotalPrice");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(fareFamilyCodes, "fareFamilyCodes");
        Intrinsics.checkNotNullParameter(legAttributes, "legAttributes");
        this.deltaTotalPrice = deltaTotalPrice;
        this.totalPrice = totalPrice;
        this.fareFamilyCodes = fareFamilyCodes;
        this.legAttributes = legAttributes;
        this.restrictiveFareRules = str;
    }

    public static /* synthetic */ UpsellOffer copy$default(UpsellOffer upsellOffer, Money money, Money money2, List list, List list2, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            money = upsellOffer.deltaTotalPrice;
        }
        if ((i14 & 2) != 0) {
            money2 = upsellOffer.totalPrice;
        }
        if ((i14 & 4) != 0) {
            list = upsellOffer.fareFamilyCodes;
        }
        if ((i14 & 8) != 0) {
            list2 = upsellOffer.legAttributes;
        }
        if ((i14 & 16) != 0) {
            str = upsellOffer.restrictiveFareRules;
        }
        String str2 = str;
        List list3 = list;
        return upsellOffer.copy(money, money2, list3, list2, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Money getDeltaTotalPrice() {
        return this.deltaTotalPrice;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Money getTotalPrice() {
        return this.totalPrice;
    }

    @NotNull
    public final List<String> component3() {
        return this.fareFamilyCodes;
    }

    @NotNull
    public final List<LegAttribute> component4() {
        return this.legAttributes;
    }

    /* renamed from: component5, reason: from getter */
    public final String getRestrictiveFareRules() {
        return this.restrictiveFareRules;
    }

    @NotNull
    public final UpsellOffer copy(@NotNull Money deltaTotalPrice, @NotNull Money totalPrice, @NotNull List<String> fareFamilyCodes, @NotNull List<LegAttribute> legAttributes, String restrictiveFareRules) {
        Intrinsics.checkNotNullParameter(deltaTotalPrice, "deltaTotalPrice");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(fareFamilyCodes, "fareFamilyCodes");
        Intrinsics.checkNotNullParameter(legAttributes, "legAttributes");
        return new UpsellOffer(deltaTotalPrice, totalPrice, fareFamilyCodes, legAttributes, restrictiveFareRules);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpsellOffer)) {
            return false;
        }
        UpsellOffer upsellOffer = (UpsellOffer) other;
        return Intrinsics.m123810e(this.deltaTotalPrice, upsellOffer.deltaTotalPrice) && Intrinsics.m123810e(this.totalPrice, upsellOffer.totalPrice) && Intrinsics.m123810e(this.fareFamilyCodes, upsellOffer.fareFamilyCodes) && Intrinsics.m123810e(this.legAttributes, upsellOffer.legAttributes) && Intrinsics.m123810e(this.restrictiveFareRules, upsellOffer.restrictiveFareRules);
    }

    @NotNull
    public final Money getDeltaTotalPrice() {
        return this.deltaTotalPrice;
    }

    @NotNull
    public final List<String> getFareFamilyCodes() {
        return this.fareFamilyCodes;
    }

    @NotNull
    public final List<LegAttribute> getLegAttributes() {
        return this.legAttributes;
    }

    public final String getRestrictiveFareRules() {
        return this.restrictiveFareRules;
    }

    @NotNull
    public final Money getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        int iHashCode = ((((((this.deltaTotalPrice.hashCode() * 31) + this.totalPrice.hashCode()) * 31) + this.fareFamilyCodes.hashCode()) * 31) + this.legAttributes.hashCode()) * 31;
        String str = this.restrictiveFareRules;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "UpsellOffer(deltaTotalPrice=" + this.deltaTotalPrice + ", totalPrice=" + this.totalPrice + ", fareFamilyCodes=" + this.fareFamilyCodes + ", legAttributes=" + this.legAttributes + ", restrictiveFareRules=" + this.restrictiveFareRules + ")";
    }
}
