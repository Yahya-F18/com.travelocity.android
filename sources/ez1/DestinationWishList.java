package ez1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;

/* compiled from: WishListEntryPointData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lez1/b;", "", "Ldn/k2;", "analytics", "Lez1/o;", "wishlistHeading", "Lez1/m;", "wishlistContent", "<init>", "(Ldn/k2;Lez1/o;Lez1/m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldn/k2;", "()Ldn/k2;", "b", "Lez1/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lez1/o;", "Lez1/m;", "()Lez1/m;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ez1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DestinationWishList {

    /* renamed from: d */
    public static final int f94681d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final DestinationRecommendationAnalytics analytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final WishlistHeadingContent wishlistHeading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final WishlistContent wishlistContent;

    public DestinationWishList(DestinationRecommendationAnalytics destinationRecommendationAnalytics, @NotNull WishlistHeadingContent wishlistHeading, @NotNull WishlistContent wishlistContent) {
        Intrinsics.checkNotNullParameter(wishlistHeading, "wishlistHeading");
        Intrinsics.checkNotNullParameter(wishlistContent, "wishlistContent");
        this.analytics = destinationRecommendationAnalytics;
        this.wishlistHeading = wishlistHeading;
        this.wishlistContent = wishlistContent;
    }

    /* renamed from: a, reason: from getter */
    public final DestinationRecommendationAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final WishlistContent getWishlistContent() {
        return this.wishlistContent;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final WishlistHeadingContent getWishlistHeading() {
        return this.wishlistHeading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationWishList)) {
            return false;
        }
        DestinationWishList destinationWishList = (DestinationWishList) other;
        return Intrinsics.m123810e(this.analytics, destinationWishList.analytics) && Intrinsics.m123810e(this.wishlistHeading, destinationWishList.wishlistHeading) && Intrinsics.m123810e(this.wishlistContent, destinationWishList.wishlistContent);
    }

    public int hashCode() {
        DestinationRecommendationAnalytics destinationRecommendationAnalytics = this.analytics;
        return ((((destinationRecommendationAnalytics == null ? 0 : destinationRecommendationAnalytics.hashCode()) * 31) + this.wishlistHeading.hashCode()) * 31) + this.wishlistContent.hashCode();
    }

    @NotNull
    public String toString() {
        return "DestinationWishList(analytics=" + this.analytics + ", wishlistHeading=" + this.wishlistHeading + ", wishlistContent=" + this.wishlistContent + ")";
    }
}
