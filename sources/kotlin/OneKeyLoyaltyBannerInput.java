package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.SearchContextInput;
import md0.ak2;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyLoyaltyBannerInput.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJF\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Ltp1/w0;", "", "", "useLoyaltyCurrency", "Lmd0/zl2;", "pageLocation", "Lmd0/xx1;", "lineOfBusinessDomain", "Lmd0/ak2;", "packageType", "Lmd0/g73;", "searchContext", "<init>", "(ZLmd0/zl2;Lmd0/xx1;Lmd0/ak2;Lmd0/g73;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLmd0/zl2;Lmd0/xx1;Lmd0/ak2;Lmd0/g73;)Ltp1/w0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "g", "()Z", "b", "Lmd0/zl2;", "e", "()Lmd0/zl2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/xx1;", "()Lmd0/xx1;", "d", "Lmd0/ak2;", "()Lmd0/ak2;", "Lmd0/g73;", PhoneLaunchActivity.TAG, "()Lmd0/g73;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tp1.w0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class OneKeyLoyaltyBannerInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean useLoyaltyCurrency;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final zl2 pageLocation;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final xx1 lineOfBusinessDomain;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ak2 packageType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SearchContextInput searchContext;

    public OneKeyLoyaltyBannerInput(boolean z14, @NotNull zl2 pageLocation, @NotNull xx1 lineOfBusinessDomain, ak2 ak2Var, SearchContextInput searchContextInput) {
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(lineOfBusinessDomain, "lineOfBusinessDomain");
        this.useLoyaltyCurrency = z14;
        this.pageLocation = pageLocation;
        this.lineOfBusinessDomain = lineOfBusinessDomain;
        this.packageType = ak2Var;
        this.searchContext = searchContextInput;
    }

    /* renamed from: b */
    public static /* synthetic */ OneKeyLoyaltyBannerInput m233072b(OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput, boolean z14, zl2 zl2Var, xx1 xx1Var, ak2 ak2Var, SearchContextInput searchContextInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = oneKeyLoyaltyBannerInput.useLoyaltyCurrency;
        }
        if ((i14 & 2) != 0) {
            zl2Var = oneKeyLoyaltyBannerInput.pageLocation;
        }
        if ((i14 & 4) != 0) {
            xx1Var = oneKeyLoyaltyBannerInput.lineOfBusinessDomain;
        }
        if ((i14 & 8) != 0) {
            ak2Var = oneKeyLoyaltyBannerInput.packageType;
        }
        if ((i14 & 16) != 0) {
            searchContextInput = oneKeyLoyaltyBannerInput.searchContext;
        }
        SearchContextInput searchContextInput2 = searchContextInput;
        xx1 xx1Var2 = xx1Var;
        return oneKeyLoyaltyBannerInput.m233073a(z14, zl2Var, xx1Var2, ak2Var, searchContextInput2);
    }

    @NotNull
    /* renamed from: a */
    public final OneKeyLoyaltyBannerInput m233073a(boolean useLoyaltyCurrency, @NotNull zl2 pageLocation, @NotNull xx1 lineOfBusinessDomain, ak2 packageType, SearchContextInput searchContext) {
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(lineOfBusinessDomain, "lineOfBusinessDomain");
        return new OneKeyLoyaltyBannerInput(useLoyaltyCurrency, pageLocation, lineOfBusinessDomain, packageType, searchContext);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final xx1 getLineOfBusinessDomain() {
        return this.lineOfBusinessDomain;
    }

    /* renamed from: d, reason: from getter */
    public final ak2 getPackageType() {
        return this.packageType;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final zl2 getPageLocation() {
        return this.pageLocation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneKeyLoyaltyBannerInput)) {
            return false;
        }
        OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput = (OneKeyLoyaltyBannerInput) other;
        return this.useLoyaltyCurrency == oneKeyLoyaltyBannerInput.useLoyaltyCurrency && this.pageLocation == oneKeyLoyaltyBannerInput.pageLocation && this.lineOfBusinessDomain == oneKeyLoyaltyBannerInput.lineOfBusinessDomain && this.packageType == oneKeyLoyaltyBannerInput.packageType && Intrinsics.m123810e(this.searchContext, oneKeyLoyaltyBannerInput.searchContext);
    }

    /* renamed from: f, reason: from getter */
    public final SearchContextInput getSearchContext() {
        return this.searchContext;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getUseLoyaltyCurrency() {
        return this.useLoyaltyCurrency;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.useLoyaltyCurrency) * 31) + this.pageLocation.hashCode()) * 31) + this.lineOfBusinessDomain.hashCode()) * 31;
        ak2 ak2Var = this.packageType;
        int iHashCode2 = (iHashCode + (ak2Var == null ? 0 : ak2Var.hashCode())) * 31;
        SearchContextInput searchContextInput = this.searchContext;
        return iHashCode2 + (searchContextInput != null ? searchContextInput.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OneKeyLoyaltyBannerInput(useLoyaltyCurrency=" + this.useLoyaltyCurrency + ", pageLocation=" + this.pageLocation + ", lineOfBusinessDomain=" + this.lineOfBusinessDomain + ", packageType=" + this.packageType + ", searchContext=" + this.searchContext + ")";
    }
}
