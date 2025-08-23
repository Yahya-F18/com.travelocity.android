package as;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSPriceLockupFragment.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\u001c\u0010\u0010R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010$R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b \u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b!\u0010\u0010R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001a\u001a\u0004\b\"\u0010\u0010¨\u0006("}, m122960d2 = {"Las/m;", "Lma/m0;", "", "accessibilityPrice", "leadingCaption", "lockupFormattedPoints", "lockupPrice", "priceSubtextBold", "", "priceSubtextFirst", "priceSubtextStandard", "strikeThroughPrice", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "i", "Ljava/util/List;", "()Ljava/util/List;", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.m, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class EGDSPriceLockupFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityPrice;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String leadingCaption;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String lockupFormattedPoints;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String lockupPrice;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String priceSubtextBold;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<String> priceSubtextFirst;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<String> priceSubtextStandard;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String strikeThroughPrice;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    public EGDSPriceLockupFragment(@NotNull String accessibilityPrice, String str, String str2, String str3, String str4, List<String> list, List<String> list2, String str5, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(accessibilityPrice, "accessibilityPrice");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.accessibilityPrice = accessibilityPrice;
        this.leadingCaption = str;
        this.lockupFormattedPoints = str2;
        this.lockupPrice = str3;
        this.priceSubtextBold = str4;
        this.priceSubtextFirst = list;
        this.priceSubtextStandard = list2;
        this.strikeThroughPrice = str5;
        this.__typename = __typename;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityPrice() {
        return this.accessibilityPrice;
    }

    /* renamed from: b, reason: from getter */
    public final String getLeadingCaption() {
        return this.leadingCaption;
    }

    /* renamed from: c, reason: from getter */
    public final String getLockupFormattedPoints() {
        return this.lockupFormattedPoints;
    }

    /* renamed from: d, reason: from getter */
    public final String getLockupPrice() {
        return this.lockupPrice;
    }

    /* renamed from: e, reason: from getter */
    public final String getPriceSubtextBold() {
        return this.priceSubtextBold;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSPriceLockupFragment)) {
            return false;
        }
        EGDSPriceLockupFragment eGDSPriceLockupFragment = (EGDSPriceLockupFragment) other;
        return Intrinsics.m123810e(this.accessibilityPrice, eGDSPriceLockupFragment.accessibilityPrice) && Intrinsics.m123810e(this.leadingCaption, eGDSPriceLockupFragment.leadingCaption) && Intrinsics.m123810e(this.lockupFormattedPoints, eGDSPriceLockupFragment.lockupFormattedPoints) && Intrinsics.m123810e(this.lockupPrice, eGDSPriceLockupFragment.lockupPrice) && Intrinsics.m123810e(this.priceSubtextBold, eGDSPriceLockupFragment.priceSubtextBold) && Intrinsics.m123810e(this.priceSubtextFirst, eGDSPriceLockupFragment.priceSubtextFirst) && Intrinsics.m123810e(this.priceSubtextStandard, eGDSPriceLockupFragment.priceSubtextStandard) && Intrinsics.m123810e(this.strikeThroughPrice, eGDSPriceLockupFragment.strikeThroughPrice) && Intrinsics.m123810e(this.__typename, eGDSPriceLockupFragment.__typename);
    }

    /* renamed from: f */
    public final List<String> m24644f() {
        return this.priceSubtextFirst;
    }

    /* renamed from: g */
    public final List<String> m24645g() {
        return this.priceSubtextStandard;
    }

    /* renamed from: h, reason: from getter */
    public final String getStrikeThroughPrice() {
        return this.strikeThroughPrice;
    }

    public int hashCode() {
        int iHashCode = this.accessibilityPrice.hashCode() * 31;
        String str = this.leadingCaption;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lockupFormattedPoints;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lockupPrice;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.priceSubtextBold;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.priceSubtextFirst;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.priceSubtextStandard;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str5 = this.strikeThroughPrice;
        return ((iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.__typename.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "EGDSPriceLockupFragment(accessibilityPrice=" + this.accessibilityPrice + ", leadingCaption=" + this.leadingCaption + ", lockupFormattedPoints=" + this.lockupFormattedPoints + ", lockupPrice=" + this.lockupPrice + ", priceSubtextBold=" + this.priceSubtextBold + ", priceSubtextFirst=" + this.priceSubtextFirst + ", priceSubtextStandard=" + this.priceSubtextStandard + ", strikeThroughPrice=" + this.strikeThroughPrice + ", __typename=" + this.__typename + ")";
    }
}
