package p378kc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesFileFormatValidation.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0017\u001bB+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018¨\u0006\u001f"}, m122960d2 = {"Lkc/oc;", "Lma/m0;", "", "", "accept", "Lkc/oc$a;", "banner", "Lkc/oc$b;", "validationFailureAnalytics", "<init>", "(Ljava/util/List;Lkc/oc$a;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Lkc/oc$a;", "b", "()Lkc/oc$a;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.oc, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesFileFormatValidation implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> accept;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Banner banner;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ValidationFailureAnalytic> validationFailureAnalytics;

    /* compiled from: AffiliatesFileFormatValidation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/oc$a;", "", "", "__typename", "Lkc/wc;", "affiliatesFileUploadValidationBannerFragment", "<init>", "(Ljava/lang/String;Lkc/wc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/wc;", "()Lkc/wc;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.oc$a, reason: from toString */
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

    /* compiled from: AffiliatesFileFormatValidation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/oc$b;", "", "", "__typename", "Lkc/d;", "affiliateAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/d;", "()Lkc/d;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.oc$b, reason: from toString */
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

    public AffiliatesFileFormatValidation(@NotNull List<String> accept, @NotNull Banner banner, @NotNull List<ValidationFailureAnalytic> validationFailureAnalytics) {
        Intrinsics.checkNotNullParameter(accept, "accept");
        Intrinsics.checkNotNullParameter(banner, "banner");
        Intrinsics.checkNotNullParameter(validationFailureAnalytics, "validationFailureAnalytics");
        this.accept = accept;
        this.banner = banner;
        this.validationFailureAnalytics = validationFailureAnalytics;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m118751a() {
        return this.accept;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Banner getBanner() {
        return this.banner;
    }

    @NotNull
    /* renamed from: c */
    public final List<ValidationFailureAnalytic> m118753c() {
        return this.validationFailureAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesFileFormatValidation)) {
            return false;
        }
        AffiliatesFileFormatValidation affiliatesFileFormatValidation = (AffiliatesFileFormatValidation) other;
        return Intrinsics.m123810e(this.accept, affiliatesFileFormatValidation.accept) && Intrinsics.m123810e(this.banner, affiliatesFileFormatValidation.banner) && Intrinsics.m123810e(this.validationFailureAnalytics, affiliatesFileFormatValidation.validationFailureAnalytics);
    }

    public int hashCode() {
        return (((this.accept.hashCode() * 31) + this.banner.hashCode()) * 31) + this.validationFailureAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesFileFormatValidation(accept=" + this.accept + ", banner=" + this.banner + ", validationFailureAnalytics=" + this.validationFailureAnalytics + ")";
    }
}
