package p237fc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesButton;

/* compiled from: AffiliatesTravelerCollectionFragment.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001:\u0004 \u001e)#Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b!\u0010\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b'\u0010\u0018R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010\u0016R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b+\u0010/R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b$\u00102R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b\u001e\u00105¨\u00066"}, m122960d2 = {"Lfc/l2;", "Lma/m0;", "", "collectionHandle", "name", "description", OTUXParamsKeys.OT_UX_SUMMARY, "legalEngagementText", "Lfc/l2$a;", "descriptionImage", "", "splashScreenAutoDismissAfterMilliSecs", "splashScreenAnnounceAccessibilityLabel", "Lfc/l2$d;", "splashScreenImage", "Lfc/l2$c;", "shareButton", "Lfc/l2$b;", "items", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfc/l2$a;ILjava/lang/String;Lfc/l2$d;Lfc/l2$c;Lfc/l2$b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "b", "g", "k", "h", "i", "Lfc/l2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lfc/l2$a;", "j", "I", "l", "Lfc/l2$d;", "()Lfc/l2$d;", "m", "Lfc/l2$c;", "()Lfc/l2$c;", "n", "Lfc/l2$b;", "()Lfc/l2$b;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.l2, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesTravelerCollectionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String collectionHandle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String summary;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String legalEngagementText;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final DescriptionImage descriptionImage;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final int splashScreenAutoDismissAfterMilliSecs;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String splashScreenAnnounceAccessibilityLabel;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final SplashScreenImage splashScreenImage;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShareButton shareButton;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final Items items;

    /* compiled from: AffiliatesTravelerCollectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/l2$a;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.l2$a, reason: from toString */
    public static final /* data */ class DescriptionImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public DescriptionImage(@NotNull String __typename, @NotNull Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Image getImage() {
            return this.image;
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
            if (!(other instanceof DescriptionImage)) {
                return false;
            }
            DescriptionImage descriptionImage = (DescriptionImage) other;
            return Intrinsics.m123810e(this.__typename, descriptionImage.__typename) && Intrinsics.m123810e(this.image, descriptionImage.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "DescriptionImage(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/l2$b;", "", "", "__typename", "Lfc/k;", "affiliatesCarouselFragment", "<init>", "(Ljava/lang/String;Lfc/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/k;", "()Lfc/k;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.l2$b, reason: from toString */
    public static final /* data */ class Items {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCarouselFragment affiliatesCarouselFragment;

        public Items(@NotNull String __typename, @NotNull AffiliatesCarouselFragment affiliatesCarouselFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesCarouselFragment, "affiliatesCarouselFragment");
            this.__typename = __typename;
            this.affiliatesCarouselFragment = affiliatesCarouselFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesCarouselFragment getAffiliatesCarouselFragment() {
            return this.affiliatesCarouselFragment;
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
            if (!(other instanceof Items)) {
                return false;
            }
            Items items = (Items) other;
            return Intrinsics.m123810e(this.__typename, items.__typename) && Intrinsics.m123810e(this.affiliatesCarouselFragment, items.affiliatesCarouselFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesCarouselFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Items(__typename=" + this.__typename + ", affiliatesCarouselFragment=" + this.affiliatesCarouselFragment + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/l2$c;", "", "", "__typename", "Lkc/c3;", "affiliatesButton", "<init>", "(Ljava/lang/String;Lkc/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/c3;", "()Lkc/c3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.l2$c, reason: from toString */
    public static final /* data */ class ShareButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesButton affiliatesButton;

        public ShareButton(@NotNull String __typename, @NotNull AffiliatesButton affiliatesButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesButton, "affiliatesButton");
            this.__typename = __typename;
            this.affiliatesButton = affiliatesButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesButton getAffiliatesButton() {
            return this.affiliatesButton;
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
            if (!(other instanceof ShareButton)) {
                return false;
            }
            ShareButton shareButton = (ShareButton) other;
            return Intrinsics.m123810e(this.__typename, shareButton.__typename) && Intrinsics.m123810e(this.affiliatesButton, shareButton.affiliatesButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShareButton(__typename=" + this.__typename + ", affiliatesButton=" + this.affiliatesButton + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/l2$d;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.l2$d, reason: from toString */
    public static final /* data */ class SplashScreenImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public SplashScreenImage(@NotNull String __typename, @NotNull Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Image getImage() {
            return this.image;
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
            if (!(other instanceof SplashScreenImage)) {
                return false;
            }
            SplashScreenImage splashScreenImage = (SplashScreenImage) other;
            return Intrinsics.m123810e(this.__typename, splashScreenImage.__typename) && Intrinsics.m123810e(this.image, splashScreenImage.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "SplashScreenImage(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    public AffiliatesTravelerCollectionFragment(@NotNull String collectionHandle, @NotNull String name, @NotNull String description, @NotNull String summary, String str, DescriptionImage descriptionImage, int i14, String str2, SplashScreenImage splashScreenImage, @NotNull ShareButton shareButton, @NotNull Items items) {
        Intrinsics.checkNotNullParameter(collectionHandle, "collectionHandle");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(shareButton, "shareButton");
        Intrinsics.checkNotNullParameter(items, "items");
        this.collectionHandle = collectionHandle;
        this.name = name;
        this.description = description;
        this.summary = summary;
        this.legalEngagementText = str;
        this.descriptionImage = descriptionImage;
        this.splashScreenAutoDismissAfterMilliSecs = i14;
        this.splashScreenAnnounceAccessibilityLabel = str2;
        this.splashScreenImage = splashScreenImage;
        this.shareButton = shareButton;
        this.items = items;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCollectionHandle() {
        return this.collectionHandle;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: c, reason: from getter */
    public final DescriptionImage getDescriptionImage() {
        return this.descriptionImage;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Items getItems() {
        return this.items;
    }

    /* renamed from: e, reason: from getter */
    public final String getLegalEngagementText() {
        return this.legalEngagementText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesTravelerCollectionFragment)) {
            return false;
        }
        AffiliatesTravelerCollectionFragment affiliatesTravelerCollectionFragment = (AffiliatesTravelerCollectionFragment) other;
        return Intrinsics.m123810e(this.collectionHandle, affiliatesTravelerCollectionFragment.collectionHandle) && Intrinsics.m123810e(this.name, affiliatesTravelerCollectionFragment.name) && Intrinsics.m123810e(this.description, affiliatesTravelerCollectionFragment.description) && Intrinsics.m123810e(this.summary, affiliatesTravelerCollectionFragment.summary) && Intrinsics.m123810e(this.legalEngagementText, affiliatesTravelerCollectionFragment.legalEngagementText) && Intrinsics.m123810e(this.descriptionImage, affiliatesTravelerCollectionFragment.descriptionImage) && this.splashScreenAutoDismissAfterMilliSecs == affiliatesTravelerCollectionFragment.splashScreenAutoDismissAfterMilliSecs && Intrinsics.m123810e(this.splashScreenAnnounceAccessibilityLabel, affiliatesTravelerCollectionFragment.splashScreenAnnounceAccessibilityLabel) && Intrinsics.m123810e(this.splashScreenImage, affiliatesTravelerCollectionFragment.splashScreenImage) && Intrinsics.m123810e(this.shareButton, affiliatesTravelerCollectionFragment.shareButton) && Intrinsics.m123810e(this.items, affiliatesTravelerCollectionFragment.items);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final ShareButton getShareButton() {
        return this.shareButton;
    }

    /* renamed from: h, reason: from getter */
    public final String getSplashScreenAnnounceAccessibilityLabel() {
        return this.splashScreenAnnounceAccessibilityLabel;
    }

    public int hashCode() {
        int iHashCode = ((((((this.collectionHandle.hashCode() * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.summary.hashCode()) * 31;
        String str = this.legalEngagementText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        DescriptionImage descriptionImage = this.descriptionImage;
        int iHashCode3 = (((iHashCode2 + (descriptionImage == null ? 0 : descriptionImage.hashCode())) * 31) + Integer.hashCode(this.splashScreenAutoDismissAfterMilliSecs)) * 31;
        String str2 = this.splashScreenAnnounceAccessibilityLabel;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SplashScreenImage splashScreenImage = this.splashScreenImage;
        return ((((iHashCode4 + (splashScreenImage != null ? splashScreenImage.hashCode() : 0)) * 31) + this.shareButton.hashCode()) * 31) + this.items.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final int getSplashScreenAutoDismissAfterMilliSecs() {
        return this.splashScreenAutoDismissAfterMilliSecs;
    }

    /* renamed from: j, reason: from getter */
    public final SplashScreenImage getSplashScreenImage() {
        return this.splashScreenImage;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    public String toString() {
        return "AffiliatesTravelerCollectionFragment(collectionHandle=" + this.collectionHandle + ", name=" + this.name + ", description=" + this.description + ", summary=" + this.summary + ", legalEngagementText=" + this.legalEngagementText + ", descriptionImage=" + this.descriptionImage + ", splashScreenAutoDismissAfterMilliSecs=" + this.splashScreenAutoDismissAfterMilliSecs + ", splashScreenAnnounceAccessibilityLabel=" + this.splashScreenAnnounceAccessibilityLabel + ", splashScreenImage=" + this.splashScreenImage + ", shareButton=" + this.shareButton + ", items=" + this.items + ")";
    }
}
