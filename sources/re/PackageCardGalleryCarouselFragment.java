package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageCardGalleryCarouselFragment.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u0015\u0010\f¨\u0006\u001f"}, m122960d2 = {"Lre/e80;", "Lma/m0;", "", "accessibilityHeadingText", "", "Lre/e80$a;", "media", "nextButtonText", "previousButtonText", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.e80, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PackageCardGalleryCarouselFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityHeadingText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Medium> media;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String nextButtonText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String previousButtonText;

    /* compiled from: PackageCardGalleryCarouselFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/e80$a;", "", "", "__typename", "Lre/h80;", "packageCardGalleryMediaItem", "<init>", "(Ljava/lang/String;Lre/h80;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/h80;", "()Lre/h80;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.e80$a, reason: from toString */
    public static final /* data */ class Medium {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackageCardGalleryMediaItem packageCardGalleryMediaItem;

        public Medium(@NotNull String __typename, @NotNull PackageCardGalleryMediaItem packageCardGalleryMediaItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(packageCardGalleryMediaItem, "packageCardGalleryMediaItem");
            this.__typename = __typename;
            this.packageCardGalleryMediaItem = packageCardGalleryMediaItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackageCardGalleryMediaItem getPackageCardGalleryMediaItem() {
            return this.packageCardGalleryMediaItem;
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
            if (!(other instanceof Medium)) {
                return false;
            }
            Medium medium = (Medium) other;
            return Intrinsics.m123810e(this.__typename, medium.__typename) && Intrinsics.m123810e(this.packageCardGalleryMediaItem, medium.packageCardGalleryMediaItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.packageCardGalleryMediaItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Medium(__typename=" + this.__typename + ", packageCardGalleryMediaItem=" + this.packageCardGalleryMediaItem + ")";
        }
    }

    public PackageCardGalleryCarouselFragment(@NotNull String accessibilityHeadingText, @NotNull List<Medium> media, String str, String str2) {
        Intrinsics.checkNotNullParameter(accessibilityHeadingText, "accessibilityHeadingText");
        Intrinsics.checkNotNullParameter(media, "media");
        this.accessibilityHeadingText = accessibilityHeadingText;
        this.media = media;
        this.nextButtonText = str;
        this.previousButtonText = str2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityHeadingText() {
        return this.accessibilityHeadingText;
    }

    @NotNull
    /* renamed from: b */
    public final List<Medium> m200070b() {
        return this.media;
    }

    /* renamed from: c, reason: from getter */
    public final String getNextButtonText() {
        return this.nextButtonText;
    }

    /* renamed from: d, reason: from getter */
    public final String getPreviousButtonText() {
        return this.previousButtonText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageCardGalleryCarouselFragment)) {
            return false;
        }
        PackageCardGalleryCarouselFragment packageCardGalleryCarouselFragment = (PackageCardGalleryCarouselFragment) other;
        return Intrinsics.m123810e(this.accessibilityHeadingText, packageCardGalleryCarouselFragment.accessibilityHeadingText) && Intrinsics.m123810e(this.media, packageCardGalleryCarouselFragment.media) && Intrinsics.m123810e(this.nextButtonText, packageCardGalleryCarouselFragment.nextButtonText) && Intrinsics.m123810e(this.previousButtonText, packageCardGalleryCarouselFragment.previousButtonText);
    }

    public int hashCode() {
        int iHashCode = ((this.accessibilityHeadingText.hashCode() * 31) + this.media.hashCode()) * 31;
        String str = this.nextButtonText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.previousButtonText;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PackageCardGalleryCarouselFragment(accessibilityHeadingText=" + this.accessibilityHeadingText + ", media=" + this.media + ", nextButtonText=" + this.nextButtonText + ", previousButtonText=" + this.previousButtonText + ")";
    }
}
