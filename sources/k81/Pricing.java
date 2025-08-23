package k81;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Pricing.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0001\u0015BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010%R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0016\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0016\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010\u001a¨\u0006-"}, m122960d2 = {"Lk81/g;", "", "", "priceDisplayed", "Lk81/d;", "currencyDisplayed", "", "priceType", "priceStrikethrough", "priceDiscountPercent", "<init>", "(Ljava/lang/Number;Lk81/d;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Number;", "getPriceDisplayed", "()Ljava/lang/Number;", "setPriceDisplayed", "(Ljava/lang/Number;)V", "b", "Lk81/d;", "getCurrencyDisplayed", "()Lk81/d;", "setCurrencyDisplayed", "(Lk81/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getPriceType", "setPriceType", "(Ljava/lang/String;)V", "d", "getPriceStrikethrough", "setPriceStrikethrough", "e", "getPriceDiscountPercent", "setPriceDiscountPercent", PhoneLaunchActivity.TAG, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k81.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Pricing {

    /* renamed from: g */
    public static final int f150545g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("price_displayed")
    public Number priceDisplayed;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("currency_displayed")
    public EnumC38865d currencyDisplayed;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("price_type")
    public String priceType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("price_strikethrough")
    public Number priceStrikethrough;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("price_discount_percent")
    public Number priceDiscountPercent;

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
        return Intrinsics.m123810e(this.priceDisplayed, pricing.priceDisplayed) && this.currencyDisplayed == pricing.currencyDisplayed && Intrinsics.m123810e(this.priceType, pricing.priceType) && Intrinsics.m123810e(this.priceStrikethrough, pricing.priceStrikethrough) && Intrinsics.m123810e(this.priceDiscountPercent, pricing.priceDiscountPercent);
    }

    public int hashCode() {
        Number number = this.priceDisplayed;
        int iHashCode = (number == null ? 0 : number.hashCode()) * 31;
        EnumC38865d enumC38865d = this.currencyDisplayed;
        int iHashCode2 = (iHashCode + (enumC38865d == null ? 0 : enumC38865d.hashCode())) * 31;
        String str = this.priceType;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Number number2 = this.priceStrikethrough;
        int iHashCode4 = (iHashCode3 + (number2 == null ? 0 : number2.hashCode())) * 31;
        Number number3 = this.priceDiscountPercent;
        return iHashCode4 + (number3 != null ? number3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Pricing(priceDisplayed=" + this.priceDisplayed + ", currencyDisplayed=" + this.currencyDisplayed + ", priceType=" + this.priceType + ", priceStrikethrough=" + this.priceStrikethrough + ", priceDiscountPercent=" + this.priceDiscountPercent + ")";
    }

    public Pricing(Number number, EnumC38865d enumC38865d, String str, Number number2, Number number3) {
        this.priceDisplayed = number;
        this.currencyDisplayed = enumC38865d;
        this.priceType = str;
        this.priceStrikethrough = number2;
        this.priceDiscountPercent = number3;
    }

    public /* synthetic */ Pricing(Number number, EnumC38865d enumC38865d, String str, Number number2, Number number3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : number, (i14 & 2) != 0 ? null : enumC38865d, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? null : number2, (i14 & 16) != 0 ? null : number3);
    }
}
