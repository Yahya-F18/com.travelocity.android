package p378kc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesVideoLengthValidation.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001d\u001aB-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0016\u0010!¨\u0006\""}, m122960d2 = {"Lkc/mv;", "Lma/m0;", "", "minLengthInSeconds", "maxLengthInSeconds", "Lkc/mv$a;", "banner", "", "Lkc/mv$b;", "validationFailureAnalytics", "<init>", "(IILkc/mv$a;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "Lkc/mv$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkc/mv$a;", "g", "Ljava/util/List;", "()Ljava/util/List;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.mv, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesVideoLengthValidation implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int minLengthInSeconds;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int maxLengthInSeconds;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Banner banner;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ValidationFailureAnalytic> validationFailureAnalytics;

    /* compiled from: AffiliatesVideoLengthValidation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/mv$a;", "", "", "__typename", "Lkc/wc;", "affiliatesFileUploadValidationBannerFragment", "<init>", "(Ljava/lang/String;Lkc/wc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/wc;", "()Lkc/wc;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.mv$a, reason: from toString */
    public static final /* data */ class Banner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesFileUploadValidationBannerFragment affiliatesFileUploadValidationBannerFragment;

        public Banner(@NotNull String __typename, @NotNull AffiliatesFileUploadValidationBannerFragment affiliatesFileUploadValidationBannerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesFileUploadValidationBannerFragment, "affiliatesFileUploadValidationBannerFragment");
            this.__typename = __typename;
            this.affiliatesFileUploadValidationBannerFragment = affiliatesFileUploadValidationBannerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesFileUploadValidationBannerFragment getAffiliatesFileUploadValidationBannerFragment() {
            return this.affiliatesFileUploadValidationBannerFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Banner)) {
                return false;
            }
            Banner banner = (Banner) other;
            return Intrinsics.m123810e(this.__typename, banner.__typename) && Intrinsics.m123810e(this.affiliatesFileUploadValidationBannerFragment, banner.affiliatesFileUploadValidationBannerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesFileUploadValidationBannerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Banner(__typename=" + this.__typename + ", affiliatesFileUploadValidationBannerFragment=" + this.affiliatesFileUploadValidationBannerFragment + ")";
        }
    }

    /* compiled from: AffiliatesVideoLengthValidation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/mv$b;", "", "", "__typename", "Lkc/d;", "affiliateAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/d;", "()Lkc/d;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.mv$b, reason: from toString */
    public static final /* data */ class ValidationFailureAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliateAnalyticEvent affiliateAnalyticEvent;

        public ValidationFailureAnalytic(@NotNull String __typename, @NotNull AffiliateAnalyticEvent affiliateAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliateAnalyticEvent, "affiliateAnalyticEvent");
            this.__typename = __typename;
            this.affiliateAnalyticEvent = affiliateAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliateAnalyticEvent getAffiliateAnalyticEvent() {
            return this.affiliateAnalyticEvent;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ValidationFailureAnalytic)) {
                return false;
            }
            ValidationFailureAnalytic validationFailureAnalytic = (ValidationFailureAnalytic) other;
            return Intrinsics.m123810e(this.__typename, validationFailureAnalytic.__typename) && Intrinsics.m123810e(this.affiliateAnalyticEvent, validationFailureAnalytic.affiliateAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliateAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "ValidationFailureAnalytic(__typename=" + this.__typename + ", affiliateAnalyticEvent=" + this.affiliateAnalyticEvent + ")";
        }
    }

    public AffiliatesVideoLengthValidation(int i14, int i15, @NotNull Banner banner, @NotNull List<ValidationFailureAnalytic> validationFailureAnalytics) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        Intrinsics.checkNotNullParameter(validationFailureAnalytics, "validationFailureAnalytics");
        this.minLengthInSeconds = i14;
        this.maxLengthInSeconds = i15;
        this.banner = banner;
        this.validationFailureAnalytics = validationFailureAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Banner getBanner() {
        return this.banner;
    }

    /* renamed from: b, reason: from getter */
    public final int getMaxLengthInSeconds() {
        return this.maxLengthInSeconds;
    }

    /* renamed from: c, reason: from getter */
    public final int getMinLengthInSeconds() {
        return this.minLengthInSeconds;
    }

    @NotNull
    /* renamed from: d */
    public final List<ValidationFailureAnalytic> m118558d() {
        return this.validationFailureAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesVideoLengthValidation)) {
            return false;
        }
        AffiliatesVideoLengthValidation affiliatesVideoLengthValidation = (AffiliatesVideoLengthValidation) other;
        return this.minLengthInSeconds == affiliatesVideoLengthValidation.minLengthInSeconds && this.maxLengthInSeconds == affiliatesVideoLengthValidation.maxLengthInSeconds && Intrinsics.m123810e(this.banner, affiliatesVideoLengthValidation.banner) && Intrinsics.m123810e(this.validationFailureAnalytics, affiliatesVideoLengthValidation.validationFailureAnalytics);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.minLengthInSeconds) * 31) + Integer.hashCode(this.maxLengthInSeconds)) * 31) + this.banner.hashCode()) * 31) + this.validationFailureAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesVideoLengthValidation(minLengthInSeconds=" + this.minLengthInSeconds + ", maxLengthInSeconds=" + this.maxLengthInSeconds + ", banner=" + this.banner + ", validationFailureAnalytics=" + this.validationFailureAnalytics + ")";
    }
}
