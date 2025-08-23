package com.expedia.cars.data.details;

import com.expedia.bookings.utils.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.OfferPriceSummary;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bHÆ\u0003¢\u0006\u0004\b$\u0010#J\u0012\u0010%\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b)\u0010\u001dJ\u0018\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b*\u0010#J \u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00062\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010\u0019J\u0010\u0010/\u001a\u00020.HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00102\u001a\u00020\u00112\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b2\u00103R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b9\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\b\u0010:\u001a\u0004\b;\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010<\u001a\u0004\b=\u0010!R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010>\u001a\u0004\b?\u0010#R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010>\u001a\u0004\b@\u0010#R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010A\u001a\u0004\bB\u0010&R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010C\u001a\u0004\bD\u0010(R\u0017\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u00108\u001a\u0004\bE\u0010\u001dR\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010>\u001a\u0004\bF\u0010#¨\u0006G"}, m122960d2 = {"Lcom/expedia/cars/data/details/PriceSummary;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lcom/expedia/cars/data/details/DiscountBadge;", "discountBadge", "Lcom/expedia/cars/data/details/PriceSubInfo;", "lead", "loyaltyPointsOption", "Lcom/expedia/cars/data/details/PaymentInfo;", "paymentInfo", "", "Ltl/c9$a;", "carPriceAdditionalInfo", "priceAdditionalInfo", "Lcom/expedia/cars/data/details/Reference;", "reference", "", "strikeThroughFirst", "total", "Ltl/y3;", "pairConfidenceMessages", "<init>", "(Ljava/lang/String;Lcom/expedia/cars/data/details/DiscountBadge;Lcom/expedia/cars/data/details/PriceSubInfo;Ljava/lang/Object;Lcom/expedia/cars/data/details/PaymentInfo;Ljava/util/List;Ljava/util/List;Lcom/expedia/cars/data/details/Reference;ZLcom/expedia/cars/data/details/PriceSubInfo;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/cars/data/details/DiscountBadge;", "component3", "()Lcom/expedia/cars/data/details/PriceSubInfo;", "component4", "()Ljava/lang/Object;", "component5", "()Lcom/expedia/cars/data/details/PaymentInfo;", "component6", "()Ljava/util/List;", "component7", "component8", "()Lcom/expedia/cars/data/details/Reference;", "component9", "()Z", "component10", "component11", "copy", "(Ljava/lang/String;Lcom/expedia/cars/data/details/DiscountBadge;Lcom/expedia/cars/data/details/PriceSubInfo;Ljava/lang/Object;Lcom/expedia/cars/data/details/PaymentInfo;Ljava/util/List;Ljava/util/List;Lcom/expedia/cars/data/details/Reference;ZLcom/expedia/cars/data/details/PriceSubInfo;Ljava/util/List;)Lcom/expedia/cars/data/details/PriceSummary;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccessibility", "Lcom/expedia/cars/data/details/DiscountBadge;", "getDiscountBadge", "Lcom/expedia/cars/data/details/PriceSubInfo;", "getLead", "Ljava/lang/Object;", "getLoyaltyPointsOption", "Lcom/expedia/cars/data/details/PaymentInfo;", "getPaymentInfo", "Ljava/util/List;", "getCarPriceAdditionalInfo", "getPriceAdditionalInfo", "Lcom/expedia/cars/data/details/Reference;", "getReference", "Z", "getStrikeThroughFirst", "getTotal", "getPairConfidenceMessages", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PriceSummary {
    public static final int $stable = 8;
    private final String accessibility;
    private final List<OfferPriceSummary.CarPriceAdditionalInfo> carPriceAdditionalInfo;
    private final DiscountBadge discountBadge;
    private final PriceSubInfo lead;
    private final Object loyaltyPointsOption;
    private final List<tl.CarPhrase> pairConfidenceMessages;
    private final PaymentInfo paymentInfo;

    @NotNull
    private final List<Object> priceAdditionalInfo;
    private final Reference reference;
    private final boolean strikeThroughFirst;

    @NotNull
    private final PriceSubInfo total;

    public PriceSummary(String str, DiscountBadge discountBadge, PriceSubInfo priceSubInfo, Object obj, PaymentInfo paymentInfo, List<OfferPriceSummary.CarPriceAdditionalInfo> list, @NotNull List<? extends Object> priceAdditionalInfo, Reference reference, boolean z14, @NotNull PriceSubInfo total, List<tl.CarPhrase> list2) {
        Intrinsics.checkNotNullParameter(priceAdditionalInfo, "priceAdditionalInfo");
        Intrinsics.checkNotNullParameter(total, "total");
        this.accessibility = str;
        this.discountBadge = discountBadge;
        this.lead = priceSubInfo;
        this.loyaltyPointsOption = obj;
        this.paymentInfo = paymentInfo;
        this.carPriceAdditionalInfo = list;
        this.priceAdditionalInfo = priceAdditionalInfo;
        this.reference = reference;
        this.strikeThroughFirst = z14;
        this.total = total;
        this.pairConfidenceMessages = list2;
    }

    public static /* synthetic */ PriceSummary copy$default(PriceSummary priceSummary, String str, DiscountBadge discountBadge, PriceSubInfo priceSubInfo, Object obj, PaymentInfo paymentInfo, List list, List list2, Reference reference, boolean z14, PriceSubInfo priceSubInfo2, List list3, int i14, Object obj2) {
        if ((i14 & 1) != 0) {
            str = priceSummary.accessibility;
        }
        if ((i14 & 2) != 0) {
            discountBadge = priceSummary.discountBadge;
        }
        if ((i14 & 4) != 0) {
            priceSubInfo = priceSummary.lead;
        }
        if ((i14 & 8) != 0) {
            obj = priceSummary.loyaltyPointsOption;
        }
        if ((i14 & 16) != 0) {
            paymentInfo = priceSummary.paymentInfo;
        }
        if ((i14 & 32) != 0) {
            list = priceSummary.carPriceAdditionalInfo;
        }
        if ((i14 & 64) != 0) {
            list2 = priceSummary.priceAdditionalInfo;
        }
        if ((i14 & 128) != 0) {
            reference = priceSummary.reference;
        }
        if ((i14 & 256) != 0) {
            z14 = priceSummary.strikeThroughFirst;
        }
        if ((i14 & 512) != 0) {
            priceSubInfo2 = priceSummary.total;
        }
        if ((i14 & 1024) != 0) {
            list3 = priceSummary.pairConfidenceMessages;
        }
        PriceSubInfo priceSubInfo3 = priceSubInfo2;
        List list4 = list3;
        Reference reference2 = reference;
        boolean z15 = z14;
        List list5 = list;
        List list6 = list2;
        PaymentInfo paymentInfo2 = paymentInfo;
        PriceSubInfo priceSubInfo4 = priceSubInfo;
        return priceSummary.copy(str, discountBadge, priceSubInfo4, obj, paymentInfo2, list5, list6, reference2, z15, priceSubInfo3, list4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final PriceSubInfo getTotal() {
        return this.total;
    }

    public final List<tl.CarPhrase> component11() {
        return this.pairConfidenceMessages;
    }

    /* renamed from: component2, reason: from getter */
    public final DiscountBadge getDiscountBadge() {
        return this.discountBadge;
    }

    /* renamed from: component3, reason: from getter */
    public final PriceSubInfo getLead() {
        return this.lead;
    }

    /* renamed from: component4, reason: from getter */
    public final Object getLoyaltyPointsOption() {
        return this.loyaltyPointsOption;
    }

    /* renamed from: component5, reason: from getter */
    public final PaymentInfo getPaymentInfo() {
        return this.paymentInfo;
    }

    public final List<OfferPriceSummary.CarPriceAdditionalInfo> component6() {
        return this.carPriceAdditionalInfo;
    }

    @NotNull
    public final List<Object> component7() {
        return this.priceAdditionalInfo;
    }

    /* renamed from: component8, reason: from getter */
    public final Reference getReference() {
        return this.reference;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getStrikeThroughFirst() {
        return this.strikeThroughFirst;
    }

    @NotNull
    public final PriceSummary copy(String accessibility, DiscountBadge discountBadge, PriceSubInfo lead, Object loyaltyPointsOption, PaymentInfo paymentInfo, List<OfferPriceSummary.CarPriceAdditionalInfo> carPriceAdditionalInfo, @NotNull List<? extends Object> priceAdditionalInfo, Reference reference, boolean strikeThroughFirst, @NotNull PriceSubInfo total, List<tl.CarPhrase> pairConfidenceMessages) {
        Intrinsics.checkNotNullParameter(priceAdditionalInfo, "priceAdditionalInfo");
        Intrinsics.checkNotNullParameter(total, "total");
        return new PriceSummary(accessibility, discountBadge, lead, loyaltyPointsOption, paymentInfo, carPriceAdditionalInfo, priceAdditionalInfo, reference, strikeThroughFirst, total, pairConfidenceMessages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSummary)) {
            return false;
        }
        PriceSummary priceSummary = (PriceSummary) other;
        return Intrinsics.m123810e(this.accessibility, priceSummary.accessibility) && Intrinsics.m123810e(this.discountBadge, priceSummary.discountBadge) && Intrinsics.m123810e(this.lead, priceSummary.lead) && Intrinsics.m123810e(this.loyaltyPointsOption, priceSummary.loyaltyPointsOption) && Intrinsics.m123810e(this.paymentInfo, priceSummary.paymentInfo) && Intrinsics.m123810e(this.carPriceAdditionalInfo, priceSummary.carPriceAdditionalInfo) && Intrinsics.m123810e(this.priceAdditionalInfo, priceSummary.priceAdditionalInfo) && Intrinsics.m123810e(this.reference, priceSummary.reference) && this.strikeThroughFirst == priceSummary.strikeThroughFirst && Intrinsics.m123810e(this.total, priceSummary.total) && Intrinsics.m123810e(this.pairConfidenceMessages, priceSummary.pairConfidenceMessages);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final List<OfferPriceSummary.CarPriceAdditionalInfo> getCarPriceAdditionalInfo() {
        return this.carPriceAdditionalInfo;
    }

    public final DiscountBadge getDiscountBadge() {
        return this.discountBadge;
    }

    public final PriceSubInfo getLead() {
        return this.lead;
    }

    public final Object getLoyaltyPointsOption() {
        return this.loyaltyPointsOption;
    }

    public final List<tl.CarPhrase> getPairConfidenceMessages() {
        return this.pairConfidenceMessages;
    }

    public final PaymentInfo getPaymentInfo() {
        return this.paymentInfo;
    }

    @NotNull
    public final List<Object> getPriceAdditionalInfo() {
        return this.priceAdditionalInfo;
    }

    public final Reference getReference() {
        return this.reference;
    }

    public final boolean getStrikeThroughFirst() {
        return this.strikeThroughFirst;
    }

    @NotNull
    public final PriceSubInfo getTotal() {
        return this.total;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DiscountBadge discountBadge = this.discountBadge;
        int iHashCode2 = (iHashCode + (discountBadge == null ? 0 : discountBadge.hashCode())) * 31;
        PriceSubInfo priceSubInfo = this.lead;
        int iHashCode3 = (iHashCode2 + (priceSubInfo == null ? 0 : priceSubInfo.hashCode())) * 31;
        Object obj = this.loyaltyPointsOption;
        int iHashCode4 = (iHashCode3 + (obj == null ? 0 : obj.hashCode())) * 31;
        PaymentInfo paymentInfo = this.paymentInfo;
        int iHashCode5 = (iHashCode4 + (paymentInfo == null ? 0 : paymentInfo.hashCode())) * 31;
        List<OfferPriceSummary.CarPriceAdditionalInfo> list = this.carPriceAdditionalInfo;
        int iHashCode6 = (((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31) + this.priceAdditionalInfo.hashCode()) * 31;
        Reference reference = this.reference;
        int iHashCode7 = (((((iHashCode6 + (reference == null ? 0 : reference.hashCode())) * 31) + Boolean.hashCode(this.strikeThroughFirst)) * 31) + this.total.hashCode()) * 31;
        List<tl.CarPhrase> list2 = this.pairConfidenceMessages;
        return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceSummary(accessibility=" + this.accessibility + ", discountBadge=" + this.discountBadge + ", lead=" + this.lead + ", loyaltyPointsOption=" + this.loyaltyPointsOption + ", paymentInfo=" + this.paymentInfo + ", carPriceAdditionalInfo=" + this.carPriceAdditionalInfo + ", priceAdditionalInfo=" + this.priceAdditionalInfo + ", reference=" + this.reference + ", strikeThroughFirst=" + this.strikeThroughFirst + ", total=" + this.total + ", pairConfidenceMessages=" + this.pairConfidenceMessages + ")";
    }
}
