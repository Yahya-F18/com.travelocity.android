package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyUniversalOnboardingWelcomeScreen.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001:\t@)+$.418'Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001bR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b'\u00103R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b1\u00106R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b7\u0010,\u001a\u0004\b8\u0010\u001bR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b-\u00109\u001a\u0004\b7\u0010:R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b4\u0010=R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b+\u0010D¨\u0006E"}, m122960d2 = {"Lre/o70;", "Lma/m0;", "Lre/o70$c;", "heroImage", "Lre/o70$a;", "brandAssets", "", "title", "", "Lre/o70$f;", "perks", "Lre/o70$d;", "learnMoreLink", "Lre/o70$g;", "primaryButton", "consentText", "Lre/o70$i;", "termsAndConditionsLink", "Lre/o70$h;", "privacyLink", "Lre/o70$b;", "dismissButton", "Lre/o70$e;", "onLoadOperation", "<init>", "(Lre/o70$c;Lre/o70$a;Ljava/lang/String;Ljava/util/List;Lre/o70$d;Lre/o70$g;Ljava/lang/String;Lre/o70$i;Lre/o70$h;Lre/o70$b;Lre/o70$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/o70$c;", "()Lre/o70$c;", "e", "Lre/o70$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/o70$a;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "k", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "Lre/o70$d;", "()Lre/o70$d;", "i", "Lre/o70$g;", "()Lre/o70$g;", "j", "b", "Lre/o70$i;", "()Lre/o70$i;", "l", "Lre/o70$h;", "()Lre/o70$h;", "m", "Lre/o70$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/o70$b;", "n", "Lre/o70$e;", "()Lre/o70$e;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.o70, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class OneKeyUniversalOnboardingWelcomeScreen implements InterfaceC46486m0 {

    /* renamed from: o */
    public static final int f258871o = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final HeroImage heroImage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final BrandAssets brandAssets;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Perk> perks;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final LearnMoreLink learnMoreLink;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final PrimaryButton primaryButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String consentText;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final TermsAndConditionsLink termsAndConditionsLink;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final PrivacyLink privacyLink;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final DismissButton dismissButton;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final OnLoadOperation onLoadOperation;

    /* compiled from: OneKeyUniversalOnboardingWelcomeScreen.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/o70$a;", "", "", "__typename", "Lre/w50;", "oneKeyUniversalOnboardingBrandAssetCollection", "<init>", "(Ljava/lang/String;Lre/w50;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/w50;", "()Lre/w50;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.o70$a, reason: from toString */
    public static final /* data */ class BrandAssets {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyUniversalOnboardingBrandAssetCollection oneKeyUniversalOnboardingBrandAssetCollection;

        public BrandAssets(@NotNull String __typename, @NotNull OneKeyUniversalOnboardingBrandAssetCollection oneKeyUniversalOnboardingBrandAssetCollection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyUniversalOnboardingBrandAssetCollection, "oneKeyUniversalOnboardingBrandAssetCollection");
            this.__typename = __typename;
            this.oneKeyUniversalOnboardingBrandAssetCollection = oneKeyUniversalOnboardingBrandAssetCollection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyUniversalOnboardingBrandAssetCollection getOneKeyUniversalOnboardingBrandAssetCollection() {
            return this.oneKeyUniversalOnboardingBrandAssetCollection;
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
            if (!(other instanceof BrandAssets)) {
                return false;
            }
            BrandAssets brandAssets = (BrandAssets) other;
            return Intrinsics.m123810e(this.__typename, brandAssets.__typename) && Intrinsics.m123810e(this.oneKeyUniversalOnboardingBrandAssetCollection, brandAssets.oneKeyUniversalOnboardingBrandAssetCollection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyUniversalOnboardingBrandAssetCollection.hashCode();
        }

        @NotNull
        public String toString() {
            return "BrandAssets(__typename=" + this.__typename + ", oneKeyUniversalOnboardingBrandAssetCollection=" + this.oneKeyUniversalOnboardingBrandAssetCollection + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingWelcomeScreen.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/o70$b;", "", "", "__typename", "Lre/i60;", "oneKeyUniversalOnboardingButtonFragment", "<init>", "(Ljava/lang/String;Lre/i60;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/i60;", "()Lre/i60;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.o70$b, reason: from toString */
    public static final /* data */ class DismissButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyUniversalOnboardingButtonFragment oneKeyUniversalOnboardingButtonFragment;

        public DismissButton(@NotNull String __typename, @NotNull OneKeyUniversalOnboardingButtonFragment oneKeyUniversalOnboardingButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyUniversalOnboardingButtonFragment, "oneKeyUniversalOnboardingButtonFragment");
            this.__typename = __typename;
            this.oneKeyUniversalOnboardingButtonFragment = oneKeyUniversalOnboardingButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyUniversalOnboardingButtonFragment getOneKeyUniversalOnboardingButtonFragment() {
            return this.oneKeyUniversalOnboardingButtonFragment;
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
            if (!(other instanceof DismissButton)) {
                return false;
            }
            DismissButton dismissButton = (DismissButton) other;
            return Intrinsics.m123810e(this.__typename, dismissButton.__typename) && Intrinsics.m123810e(this.oneKeyUniversalOnboardingButtonFragment, dismissButton.oneKeyUniversalOnboardingButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyUniversalOnboardingButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DismissButton(__typename=" + this.__typename + ", oneKeyUniversalOnboardingButtonFragment=" + this.oneKeyUniversalOnboardingButtonFragment + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingWelcomeScreen.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lre/o70$c;", "", "", "__typename", "url", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.o70$c, reason: from toString */
    public static final /* data */ class HeroImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        public HeroImage(@NotNull String __typename, @NotNull String url, @NotNull String description) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(description, "description");
            this.__typename = __typename;
            this.url = url;
            this.description = description;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeroImage)) {
                return false;
            }
            HeroImage heroImage = (HeroImage) other;
            return Intrinsics.m123810e(this.__typename, heroImage.__typename) && Intrinsics.m123810e(this.url, heroImage.url) && Intrinsics.m123810e(this.description, heroImage.description);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.url.hashCode()) * 31) + this.description.hashCode();
        }

        @NotNull
        public String toString() {
            return "HeroImage(__typename=" + this.__typename + ", url=" + this.url + ", description=" + this.description + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingWelcomeScreen.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/o70$d;", "", "", "__typename", "Lre/f70;", "oneKeyUniversalOnboardingLinkFragment", "<init>", "(Ljava/lang/String;Lre/f70;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/f70;", "()Lre/f70;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.o70$d, reason: from toString */
    public static final /* data */ class LearnMoreLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyUniversalOnboardingLinkFragment oneKeyUniversalOnboardingLinkFragment;

        public LearnMoreLink(@NotNull String __typename, @NotNull OneKeyUniversalOnboardingLinkFragment oneKeyUniversalOnboardingLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyUniversalOnboardingLinkFragment, "oneKeyUniversalOnboardingLinkFragment");
            this.__typename = __typename;
            this.oneKeyUniversalOnboardingLinkFragment = oneKeyUniversalOnboardingLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyUniversalOnboardingLinkFragment getOneKeyUniversalOnboardingLinkFragment() {
            return this.oneKeyUniversalOnboardingLinkFragment;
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
            if (!(other instanceof LearnMoreLink)) {
                return false;
            }
            LearnMoreLink learnMoreLink = (LearnMoreLink) other;
            return Intrinsics.m123810e(this.__typename, learnMoreLink.__typename) && Intrinsics.m123810e(this.oneKeyUniversalOnboardingLinkFragment, learnMoreLink.oneKeyUniversalOnboardingLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyUniversalOnboardingLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "LearnMoreLink(__typename=" + this.__typename + ", oneKeyUniversalOnboardingLinkFragment=" + this.oneKeyUniversalOnboardingLinkFragment + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingWelcomeScreen.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lre/o70$e;", "", "", "actionType", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.o70$e, reason: from toString */
    public static final /* data */ class OnLoadOperation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String actionType;

        public OnLoadOperation(@NotNull String actionType) {
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            this.actionType = actionType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getActionType() {
            return this.actionType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnLoadOperation) && Intrinsics.m123810e(this.actionType, ((OnLoadOperation) other).actionType);
        }

        public int hashCode() {
            return this.actionType.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnLoadOperation(actionType=" + this.actionType + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingWelcomeScreen.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/o70$f;", "", "", "__typename", "Lre/l70;", "oneKeyUniversalOnboardingPerkFragment", "<init>", "(Ljava/lang/String;Lre/l70;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/l70;", "()Lre/l70;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.o70$f, reason: from toString */
    public static final /* data */ class Perk {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyUniversalOnboardingPerkFragment oneKeyUniversalOnboardingPerkFragment;

        public Perk(@NotNull String __typename, @NotNull OneKeyUniversalOnboardingPerkFragment oneKeyUniversalOnboardingPerkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyUniversalOnboardingPerkFragment, "oneKeyUniversalOnboardingPerkFragment");
            this.__typename = __typename;
            this.oneKeyUniversalOnboardingPerkFragment = oneKeyUniversalOnboardingPerkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyUniversalOnboardingPerkFragment getOneKeyUniversalOnboardingPerkFragment() {
            return this.oneKeyUniversalOnboardingPerkFragment;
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
            if (!(other instanceof Perk)) {
                return false;
            }
            Perk perk = (Perk) other;
            return Intrinsics.m123810e(this.__typename, perk.__typename) && Intrinsics.m123810e(this.oneKeyUniversalOnboardingPerkFragment, perk.oneKeyUniversalOnboardingPerkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyUniversalOnboardingPerkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Perk(__typename=" + this.__typename + ", oneKeyUniversalOnboardingPerkFragment=" + this.oneKeyUniversalOnboardingPerkFragment + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingWelcomeScreen.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/o70$g;", "", "", "__typename", "Lre/f60;", "oneKeyUniversalOnboardingButton", "<init>", "(Ljava/lang/String;Lre/f60;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/f60;", "()Lre/f60;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.o70$g, reason: from toString */
    public static final /* data */ class PrimaryButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyUniversalOnboardingButton oneKeyUniversalOnboardingButton;

        public PrimaryButton(@NotNull String __typename, @NotNull OneKeyUniversalOnboardingButton oneKeyUniversalOnboardingButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyUniversalOnboardingButton, "oneKeyUniversalOnboardingButton");
            this.__typename = __typename;
            this.oneKeyUniversalOnboardingButton = oneKeyUniversalOnboardingButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyUniversalOnboardingButton getOneKeyUniversalOnboardingButton() {
            return this.oneKeyUniversalOnboardingButton;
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
            if (!(other instanceof PrimaryButton)) {
                return false;
            }
            PrimaryButton primaryButton = (PrimaryButton) other;
            return Intrinsics.m123810e(this.__typename, primaryButton.__typename) && Intrinsics.m123810e(this.oneKeyUniversalOnboardingButton, primaryButton.oneKeyUniversalOnboardingButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyUniversalOnboardingButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryButton(__typename=" + this.__typename + ", oneKeyUniversalOnboardingButton=" + this.oneKeyUniversalOnboardingButton + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingWelcomeScreen.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/o70$h;", "", "", "__typename", "Lre/f70;", "oneKeyUniversalOnboardingLinkFragment", "<init>", "(Ljava/lang/String;Lre/f70;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/f70;", "()Lre/f70;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.o70$h, reason: from toString */
    public static final /* data */ class PrivacyLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyUniversalOnboardingLinkFragment oneKeyUniversalOnboardingLinkFragment;

        public PrivacyLink(@NotNull String __typename, @NotNull OneKeyUniversalOnboardingLinkFragment oneKeyUniversalOnboardingLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyUniversalOnboardingLinkFragment, "oneKeyUniversalOnboardingLinkFragment");
            this.__typename = __typename;
            this.oneKeyUniversalOnboardingLinkFragment = oneKeyUniversalOnboardingLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyUniversalOnboardingLinkFragment getOneKeyUniversalOnboardingLinkFragment() {
            return this.oneKeyUniversalOnboardingLinkFragment;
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
            if (!(other instanceof PrivacyLink)) {
                return false;
            }
            PrivacyLink privacyLink = (PrivacyLink) other;
            return Intrinsics.m123810e(this.__typename, privacyLink.__typename) && Intrinsics.m123810e(this.oneKeyUniversalOnboardingLinkFragment, privacyLink.oneKeyUniversalOnboardingLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyUniversalOnboardingLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrivacyLink(__typename=" + this.__typename + ", oneKeyUniversalOnboardingLinkFragment=" + this.oneKeyUniversalOnboardingLinkFragment + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingWelcomeScreen.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/o70$i;", "", "", "__typename", "Lre/f70;", "oneKeyUniversalOnboardingLinkFragment", "<init>", "(Ljava/lang/String;Lre/f70;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/f70;", "()Lre/f70;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.o70$i, reason: from toString */
    public static final /* data */ class TermsAndConditionsLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyUniversalOnboardingLinkFragment oneKeyUniversalOnboardingLinkFragment;

        public TermsAndConditionsLink(@NotNull String __typename, @NotNull OneKeyUniversalOnboardingLinkFragment oneKeyUniversalOnboardingLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyUniversalOnboardingLinkFragment, "oneKeyUniversalOnboardingLinkFragment");
            this.__typename = __typename;
            this.oneKeyUniversalOnboardingLinkFragment = oneKeyUniversalOnboardingLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyUniversalOnboardingLinkFragment getOneKeyUniversalOnboardingLinkFragment() {
            return this.oneKeyUniversalOnboardingLinkFragment;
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
            if (!(other instanceof TermsAndConditionsLink)) {
                return false;
            }
            TermsAndConditionsLink termsAndConditionsLink = (TermsAndConditionsLink) other;
            return Intrinsics.m123810e(this.__typename, termsAndConditionsLink.__typename) && Intrinsics.m123810e(this.oneKeyUniversalOnboardingLinkFragment, termsAndConditionsLink.oneKeyUniversalOnboardingLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyUniversalOnboardingLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "TermsAndConditionsLink(__typename=" + this.__typename + ", oneKeyUniversalOnboardingLinkFragment=" + this.oneKeyUniversalOnboardingLinkFragment + ")";
        }
    }

    public OneKeyUniversalOnboardingWelcomeScreen(@NotNull HeroImage heroImage, BrandAssets brandAssets, @NotNull String title, @NotNull List<Perk> perks, @NotNull LearnMoreLink learnMoreLink, @NotNull PrimaryButton primaryButton, String str, TermsAndConditionsLink termsAndConditionsLink, PrivacyLink privacyLink, DismissButton dismissButton, OnLoadOperation onLoadOperation) {
        Intrinsics.checkNotNullParameter(heroImage, "heroImage");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(perks, "perks");
        Intrinsics.checkNotNullParameter(learnMoreLink, "learnMoreLink");
        Intrinsics.checkNotNullParameter(primaryButton, "primaryButton");
        this.heroImage = heroImage;
        this.brandAssets = brandAssets;
        this.title = title;
        this.perks = perks;
        this.learnMoreLink = learnMoreLink;
        this.primaryButton = primaryButton;
        this.consentText = str;
        this.termsAndConditionsLink = termsAndConditionsLink;
        this.privacyLink = privacyLink;
        this.dismissButton = dismissButton;
        this.onLoadOperation = onLoadOperation;
    }

    /* renamed from: a, reason: from getter */
    public final BrandAssets getBrandAssets() {
        return this.brandAssets;
    }

    /* renamed from: b, reason: from getter */
    public final String getConsentText() {
        return this.consentText;
    }

    /* renamed from: c, reason: from getter */
    public final DismissButton getDismissButton() {
        return this.dismissButton;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final HeroImage getHeroImage() {
        return this.heroImage;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final LearnMoreLink getLearnMoreLink() {
        return this.learnMoreLink;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneKeyUniversalOnboardingWelcomeScreen)) {
            return false;
        }
        OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen = (OneKeyUniversalOnboardingWelcomeScreen) other;
        return Intrinsics.m123810e(this.heroImage, oneKeyUniversalOnboardingWelcomeScreen.heroImage) && Intrinsics.m123810e(this.brandAssets, oneKeyUniversalOnboardingWelcomeScreen.brandAssets) && Intrinsics.m123810e(this.title, oneKeyUniversalOnboardingWelcomeScreen.title) && Intrinsics.m123810e(this.perks, oneKeyUniversalOnboardingWelcomeScreen.perks) && Intrinsics.m123810e(this.learnMoreLink, oneKeyUniversalOnboardingWelcomeScreen.learnMoreLink) && Intrinsics.m123810e(this.primaryButton, oneKeyUniversalOnboardingWelcomeScreen.primaryButton) && Intrinsics.m123810e(this.consentText, oneKeyUniversalOnboardingWelcomeScreen.consentText) && Intrinsics.m123810e(this.termsAndConditionsLink, oneKeyUniversalOnboardingWelcomeScreen.termsAndConditionsLink) && Intrinsics.m123810e(this.privacyLink, oneKeyUniversalOnboardingWelcomeScreen.privacyLink) && Intrinsics.m123810e(this.dismissButton, oneKeyUniversalOnboardingWelcomeScreen.dismissButton) && Intrinsics.m123810e(this.onLoadOperation, oneKeyUniversalOnboardingWelcomeScreen.onLoadOperation);
    }

    /* renamed from: f, reason: from getter */
    public final OnLoadOperation getOnLoadOperation() {
        return this.onLoadOperation;
    }

    @NotNull
    /* renamed from: g */
    public final List<Perk> m202029g() {
        return this.perks;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final PrimaryButton getPrimaryButton() {
        return this.primaryButton;
    }

    public int hashCode() {
        int iHashCode = this.heroImage.hashCode() * 31;
        BrandAssets brandAssets = this.brandAssets;
        int iHashCode2 = (((((((((iHashCode + (brandAssets == null ? 0 : brandAssets.hashCode())) * 31) + this.title.hashCode()) * 31) + this.perks.hashCode()) * 31) + this.learnMoreLink.hashCode()) * 31) + this.primaryButton.hashCode()) * 31;
        String str = this.consentText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        TermsAndConditionsLink termsAndConditionsLink = this.termsAndConditionsLink;
        int iHashCode4 = (iHashCode3 + (termsAndConditionsLink == null ? 0 : termsAndConditionsLink.hashCode())) * 31;
        PrivacyLink privacyLink = this.privacyLink;
        int iHashCode5 = (iHashCode4 + (privacyLink == null ? 0 : privacyLink.hashCode())) * 31;
        DismissButton dismissButton = this.dismissButton;
        int iHashCode6 = (iHashCode5 + (dismissButton == null ? 0 : dismissButton.hashCode())) * 31;
        OnLoadOperation onLoadOperation = this.onLoadOperation;
        return iHashCode6 + (onLoadOperation != null ? onLoadOperation.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final PrivacyLink getPrivacyLink() {
        return this.privacyLink;
    }

    /* renamed from: j, reason: from getter */
    public final TermsAndConditionsLink getTermsAndConditionsLink() {
        return this.termsAndConditionsLink;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public String toString() {
        return "OneKeyUniversalOnboardingWelcomeScreen(heroImage=" + this.heroImage + ", brandAssets=" + this.brandAssets + ", title=" + this.title + ", perks=" + this.perks + ", learnMoreLink=" + this.learnMoreLink + ", primaryButton=" + this.primaryButton + ", consentText=" + this.consentText + ", termsAndConditionsLink=" + this.termsAndConditionsLink + ", privacyLink=" + this.privacyLink + ", dismissButton=" + this.dismissButton + ", onLoadOperation=" + this.onLoadOperation + ")";
    }
}
