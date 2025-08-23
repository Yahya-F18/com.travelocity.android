package uk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityRowsFragment.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b!\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\u001e\u00100R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b(\u00103R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u00068"}, m122960d2 = {"Luk/n0;", "Lma/m0;", "", "__typename", "Luk/d;", "activityCardHtmlContentFragment", "Luk/c0;", "activityCardTextListContentFragment", "Luk/x;", "activityCardTextContentFragment", "Luk/a;", "activityCardHeadingContentFragment", "Luk/l;", "activityCardReviewsRatingContentFragment", "Luk/i0;", "activityPriceDisplayFragment", "Luk/h;", "activityCardLinkListContentFragment", "<init>", "(Ljava/lang/String;Luk/d;Luk/c0;Luk/x;Luk/a;Luk/l;Luk/i0;Luk/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "h", "e", "Luk/d;", "b", "()Luk/d;", PhoneLaunchActivity.TAG, "Luk/c0;", "()Luk/c0;", "g", "Luk/x;", "()Luk/x;", "Luk/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Luk/a;", "i", "Luk/l;", "()Luk/l;", "j", "Luk/i0;", "()Luk/i0;", "k", "Luk/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Luk/h;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uk.n0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ActivityRowsFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ActivityCardHtmlContentFragment activityCardHtmlContentFragment;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ActivityCardTextListContentFragment activityCardTextListContentFragment;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ActivityCardTextContentFragment activityCardTextContentFragment;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ActivityCardHeadingContentFragment activityCardHeadingContentFragment;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ActivityCardReviewsRatingContentFragment activityCardReviewsRatingContentFragment;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ActivityPriceDisplayFragment activityPriceDisplayFragment;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final ActivityCardLinkListContentFragment activityCardLinkListContentFragment;

    public ActivityRowsFragment(@NotNull String __typename, ActivityCardHtmlContentFragment activityCardHtmlContentFragment, ActivityCardTextListContentFragment activityCardTextListContentFragment, ActivityCardTextContentFragment activityCardTextContentFragment, ActivityCardHeadingContentFragment activityCardHeadingContentFragment, ActivityCardReviewsRatingContentFragment activityCardReviewsRatingContentFragment, ActivityPriceDisplayFragment activityPriceDisplayFragment, ActivityCardLinkListContentFragment activityCardLinkListContentFragment) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.activityCardHtmlContentFragment = activityCardHtmlContentFragment;
        this.activityCardTextListContentFragment = activityCardTextListContentFragment;
        this.activityCardTextContentFragment = activityCardTextContentFragment;
        this.activityCardHeadingContentFragment = activityCardHeadingContentFragment;
        this.activityCardReviewsRatingContentFragment = activityCardReviewsRatingContentFragment;
        this.activityPriceDisplayFragment = activityPriceDisplayFragment;
        this.activityCardLinkListContentFragment = activityCardLinkListContentFragment;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityCardHeadingContentFragment getActivityCardHeadingContentFragment() {
        return this.activityCardHeadingContentFragment;
    }

    /* renamed from: b, reason: from getter */
    public final ActivityCardHtmlContentFragment getActivityCardHtmlContentFragment() {
        return this.activityCardHtmlContentFragment;
    }

    /* renamed from: c, reason: from getter */
    public final ActivityCardLinkListContentFragment getActivityCardLinkListContentFragment() {
        return this.activityCardLinkListContentFragment;
    }

    /* renamed from: d, reason: from getter */
    public final ActivityCardReviewsRatingContentFragment getActivityCardReviewsRatingContentFragment() {
        return this.activityCardReviewsRatingContentFragment;
    }

    /* renamed from: e, reason: from getter */
    public final ActivityCardTextContentFragment getActivityCardTextContentFragment() {
        return this.activityCardTextContentFragment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityRowsFragment)) {
            return false;
        }
        ActivityRowsFragment activityRowsFragment = (ActivityRowsFragment) other;
        return Intrinsics.m123810e(this.__typename, activityRowsFragment.__typename) && Intrinsics.m123810e(this.activityCardHtmlContentFragment, activityRowsFragment.activityCardHtmlContentFragment) && Intrinsics.m123810e(this.activityCardTextListContentFragment, activityRowsFragment.activityCardTextListContentFragment) && Intrinsics.m123810e(this.activityCardTextContentFragment, activityRowsFragment.activityCardTextContentFragment) && Intrinsics.m123810e(this.activityCardHeadingContentFragment, activityRowsFragment.activityCardHeadingContentFragment) && Intrinsics.m123810e(this.activityCardReviewsRatingContentFragment, activityRowsFragment.activityCardReviewsRatingContentFragment) && Intrinsics.m123810e(this.activityPriceDisplayFragment, activityRowsFragment.activityPriceDisplayFragment) && Intrinsics.m123810e(this.activityCardLinkListContentFragment, activityRowsFragment.activityCardLinkListContentFragment);
    }

    /* renamed from: f, reason: from getter */
    public final ActivityCardTextListContentFragment getActivityCardTextListContentFragment() {
        return this.activityCardTextListContentFragment;
    }

    /* renamed from: g, reason: from getter */
    public final ActivityPriceDisplayFragment getActivityPriceDisplayFragment() {
        return this.activityPriceDisplayFragment;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        ActivityCardHtmlContentFragment activityCardHtmlContentFragment = this.activityCardHtmlContentFragment;
        int iHashCode2 = (iHashCode + (activityCardHtmlContentFragment == null ? 0 : activityCardHtmlContentFragment.hashCode())) * 31;
        ActivityCardTextListContentFragment activityCardTextListContentFragment = this.activityCardTextListContentFragment;
        int iHashCode3 = (iHashCode2 + (activityCardTextListContentFragment == null ? 0 : activityCardTextListContentFragment.hashCode())) * 31;
        ActivityCardTextContentFragment activityCardTextContentFragment = this.activityCardTextContentFragment;
        int iHashCode4 = (iHashCode3 + (activityCardTextContentFragment == null ? 0 : activityCardTextContentFragment.hashCode())) * 31;
        ActivityCardHeadingContentFragment activityCardHeadingContentFragment = this.activityCardHeadingContentFragment;
        int iHashCode5 = (iHashCode4 + (activityCardHeadingContentFragment == null ? 0 : activityCardHeadingContentFragment.hashCode())) * 31;
        ActivityCardReviewsRatingContentFragment activityCardReviewsRatingContentFragment = this.activityCardReviewsRatingContentFragment;
        int iHashCode6 = (iHashCode5 + (activityCardReviewsRatingContentFragment == null ? 0 : activityCardReviewsRatingContentFragment.hashCode())) * 31;
        ActivityPriceDisplayFragment activityPriceDisplayFragment = this.activityPriceDisplayFragment;
        int iHashCode7 = (iHashCode6 + (activityPriceDisplayFragment == null ? 0 : activityPriceDisplayFragment.hashCode())) * 31;
        ActivityCardLinkListContentFragment activityCardLinkListContentFragment = this.activityCardLinkListContentFragment;
        return iHashCode7 + (activityCardLinkListContentFragment != null ? activityCardLinkListContentFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivityRowsFragment(__typename=" + this.__typename + ", activityCardHtmlContentFragment=" + this.activityCardHtmlContentFragment + ", activityCardTextListContentFragment=" + this.activityCardTextListContentFragment + ", activityCardTextContentFragment=" + this.activityCardTextContentFragment + ", activityCardHeadingContentFragment=" + this.activityCardHeadingContentFragment + ", activityCardReviewsRatingContentFragment=" + this.activityCardReviewsRatingContentFragment + ", activityPriceDisplayFragment=" + this.activityPriceDisplayFragment + ", activityCardLinkListContentFragment=" + this.activityCardLinkListContentFragment + ")";
    }
}
