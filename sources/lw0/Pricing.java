package lw0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Pricing.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0001\u0014BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0015\u001a\u0004\b)\u0010\u0017\"\u0004\b*\u0010\u0019¨\u0006,"}, m122960d2 = {"Llw0/e;", "", "", "priceDisplayed", "", "priceType", "priceTotalCostAmount", "", "pricePercentageDifference", "priceAdjustmentAmount", "<init>", "(Ljava/lang/Number;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Integer;Ljava/lang/Number;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Number;", "getPriceDisplayed", "()Ljava/lang/Number;", "setPriceDisplayed", "(Ljava/lang/Number;)V", "b", "Ljava/lang/String;", "getPriceType", "setPriceType", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getPriceTotalCostAmount", "setPriceTotalCostAmount", "d", "Ljava/lang/Integer;", "getPricePercentageDifference", "()Ljava/lang/Integer;", "setPricePercentageDifference", "(Ljava/lang/Integer;)V", "e", "getPriceAdjustmentAmount", "setPriceAdjustmentAmount", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lw0.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Pricing {

    /* renamed from: g */
    public static final int f182743g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("price_displayed")
    public Number priceDisplayed;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("price_type")
    public String priceType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("price_total_cost_amount")
    public Number priceTotalCostAmount;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("price_percentage_difference")
    public Integer pricePercentageDifference;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("price_adjustment_amount")
    public Number priceAdjustmentAmount;

    public Pricing() {
        this(null, null, null, null, null, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Pricing)) {
            return false;
        }
        Pricing pricing = (Pricing) other;
        return Intrinsics.m123810e(this.priceDisplayed, pricing.priceDisplayed) && Intrinsics.m123810e(this.priceType, pricing.priceType) && Intrinsics.m123810e(this.priceTotalCostAmount, pricing.priceTotalCostAmount) && Intrinsics.m123810e(this.pricePercentageDifference, pricing.pricePercentageDifference) && Intrinsics.m123810e(this.priceAdjustmentAmount, pricing.priceAdjustmentAmount);
    }

    public int hashCode() {
        Number number = this.priceDisplayed;
        int iHashCode = (number == null ? 0 : number.hashCode()) * 31;
        String str = this.priceType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Number number2 = this.priceTotalCostAmount;
        int iHashCode3 = (iHashCode2 + (number2 == null ? 0 : number2.hashCode())) * 31;
        Integer num = this.pricePercentageDifference;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Number number3 = this.priceAdjustmentAmount;
        return iHashCode4 + (number3 != null ? number3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Pricing(priceDisplayed=" + this.priceDisplayed + ", priceType=" + this.priceType + ", priceTotalCostAmount=" + this.priceTotalCostAmount + ", pricePercentageDifference=" + this.pricePercentageDifference + ", priceAdjustmentAmount=" + this.priceAdjustmentAmount + ")";
    }

    public Pricing(Number number, String str, Number number2, Integer num, Number number3) {
        this.priceDisplayed = number;
        this.priceType = str;
        this.priceTotalCostAmount = number2;
        this.pricePercentageDifference = num;
        this.priceAdjustmentAmount = number3;
    }

    public /* synthetic */ Pricing(Number number, String str, Number number2, Integer num, Number number3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : number, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : number2, (i14 & 8) != 0 ? null : num, (i14 & 16) != 0 ? null : number3);
    }
}
