package o22;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AncillaryDetailsFooterData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u000fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010\u000fR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010\u000f¨\u0006("}, m122960d2 = {"Lo22/q;", "", "", "priceLockup", "leadingCaption", "accessibilityPrice", "lookupFormattedPrice", "", "priceSubTextFirst", "priceSubtextBold", "priceSubtextStandard", "strikeThroughPrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "getLeadingCaption", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "getLookupFormattedPrice", "e", "Ljava/util/List;", "getPriceSubTextFirst", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "getPriceSubtextBold", "g", "getPriceSubtextStandard", "h", "getStrikeThroughPrice", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o22.q, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class EGDSPriceLockup {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String priceLockup;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String leadingCaption;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String accessibilityPrice;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String lookupFormattedPrice;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> priceSubTextFirst;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String priceSubtextBold;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<String> priceSubtextStandard;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String strikeThroughPrice;

    public EGDSPriceLockup(String str, String str2, String str3, String str4, List<String> list, String str5, List<String> list2, String str6) {
        this.priceLockup = str;
        this.leadingCaption = str2;
        this.accessibilityPrice = str3;
        this.lookupFormattedPrice = str4;
        this.priceSubTextFirst = list;
        this.priceSubtextBold = str5;
        this.priceSubtextStandard = list2;
        this.strikeThroughPrice = str6;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityPrice() {
        return this.accessibilityPrice;
    }

    /* renamed from: b, reason: from getter */
    public final String getPriceLockup() {
        return this.priceLockup;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSPriceLockup)) {
            return false;
        }
        EGDSPriceLockup eGDSPriceLockup = (EGDSPriceLockup) other;
        return Intrinsics.m123810e(this.priceLockup, eGDSPriceLockup.priceLockup) && Intrinsics.m123810e(this.leadingCaption, eGDSPriceLockup.leadingCaption) && Intrinsics.m123810e(this.accessibilityPrice, eGDSPriceLockup.accessibilityPrice) && Intrinsics.m123810e(this.lookupFormattedPrice, eGDSPriceLockup.lookupFormattedPrice) && Intrinsics.m123810e(this.priceSubTextFirst, eGDSPriceLockup.priceSubTextFirst) && Intrinsics.m123810e(this.priceSubtextBold, eGDSPriceLockup.priceSubtextBold) && Intrinsics.m123810e(this.priceSubtextStandard, eGDSPriceLockup.priceSubtextStandard) && Intrinsics.m123810e(this.strikeThroughPrice, eGDSPriceLockup.strikeThroughPrice);
    }

    public int hashCode() {
        String str = this.priceLockup;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.leadingCaption;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accessibilityPrice;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lookupFormattedPrice;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.priceSubTextFirst;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.priceSubtextBold;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list2 = this.priceSubtextStandard;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str6 = this.strikeThroughPrice;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSPriceLockup(priceLockup=" + this.priceLockup + ", leadingCaption=" + this.leadingCaption + ", accessibilityPrice=" + this.accessibilityPrice + ", lookupFormattedPrice=" + this.lookupFormattedPrice + ", priceSubTextFirst=" + this.priceSubTextFirst + ", priceSubtextBold=" + this.priceSubtextBold + ", priceSubtextStandard=" + this.priceSubtextStandard + ", strikeThroughPrice=" + this.strikeThroughPrice + ")";
    }
}
