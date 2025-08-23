package sy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewsList.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0003#\u001b\u001fB-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lsy/lw;", "Lma/m0;", "", "__typename", "", "Lsy/lw$a;", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "Lsy/lw$b;", OTUXParamsKeys.OT_UX_SUMMARY, "Lsy/z9;", "noResultsMessageFragment", "<init>", "(Ljava/lang/String;Ljava/util/List;Lsy/lw$b;Lsy/z9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lsy/lw$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsy/lw$b;", "g", "Lsy/z9;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsy/z9;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.lw, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ReviewsList implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Review> reviews;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Summary summary;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final NoResultsMessageFragment noResultsMessageFragment;

    /* compiled from: ReviewsList.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lsy/lw$a;", "", "", "__typename", "Lsy/jv;", "reviewItem", "<init>", "(Ljava/lang/String;Lsy/jv;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lsy/jv;)Lsy/lw$a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lsy/jv;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsy/jv;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.lw$a, reason: from toString */
    public static final /* data */ class Review {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ReviewItem reviewItem;

        public Review(@NotNull String __typename, @NotNull ReviewItem reviewItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(reviewItem, "reviewItem");
            this.__typename = __typename;
            this.reviewItem = reviewItem;
        }

        /* renamed from: b */
        public static /* synthetic */ Review m220801b(Review review, String str, ReviewItem reviewItem, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = review.__typename;
            }
            if ((i14 & 2) != 0) {
                reviewItem = review.reviewItem;
            }
            return review.m220802a(str, reviewItem);
        }

        @NotNull
        /* renamed from: a */
        public final Review m220802a(@NotNull String __typename, @NotNull ReviewItem reviewItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(reviewItem, "reviewItem");
            return new Review(__typename, reviewItem);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ReviewItem getReviewItem() {
            return this.reviewItem;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Review)) {
                return false;
            }
            Review review = (Review) other;
            return Intrinsics.m123810e(this.__typename, review.__typename) && Intrinsics.m123810e(this.reviewItem, review.reviewItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.reviewItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Review(__typename=" + this.__typename + ", reviewItem=" + this.reviewItem + ")";
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/lw$b;", "", "Lsy/lw$c;", "totalCount", "<init>", "(Lsy/lw$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/lw$c;", "()Lsy/lw$c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.lw$b, reason: from toString */
    public static final /* data */ class Summary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TotalCount totalCount;

        public Summary(@NotNull TotalCount totalCount) {
            Intrinsics.checkNotNullParameter(totalCount, "totalCount");
            this.totalCount = totalCount;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TotalCount getTotalCount() {
            return this.totalCount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Summary) && Intrinsics.m123810e(this.totalCount, ((Summary) other).totalCount);
        }

        public int hashCode() {
            return this.totalCount.hashCode();
        }

        @NotNull
        public String toString() {
            return "Summary(totalCount=" + this.totalCount + ")";
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Lsy/lw$c;", "", "", "raw", "<init>", "(D)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "D", "()D", "getRaw$annotations", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.lw$c, reason: from toString */
    public static final /* data */ class TotalCount {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final double raw;

        public TotalCount(double d14) {
            this.raw = d14;
        }

        /* renamed from: a, reason: from getter */
        public final double getRaw() {
            return this.raw;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TotalCount) && Double.compare(this.raw, ((TotalCount) other).raw) == 0;
        }

        public int hashCode() {
            return Double.hashCode(this.raw);
        }

        @NotNull
        public String toString() {
            return "TotalCount(raw=" + this.raw + ")";
        }
    }

    public ReviewsList(@NotNull String __typename, @NotNull List<Review> reviews, @NotNull Summary summary, @NotNull NoResultsMessageFragment noResultsMessageFragment) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(reviews, "reviews");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(noResultsMessageFragment, "noResultsMessageFragment");
        this.__typename = __typename;
        this.reviews = reviews;
        this.summary = summary;
        this.noResultsMessageFragment = noResultsMessageFragment;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final NoResultsMessageFragment getNoResultsMessageFragment() {
        return this.noResultsMessageFragment;
    }

    @NotNull
    /* renamed from: b */
    public final List<Review> m220798b() {
        return this.reviews;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Summary getSummary() {
        return this.summary;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewsList)) {
            return false;
        }
        ReviewsList reviewsList = (ReviewsList) other;
        return Intrinsics.m123810e(this.__typename, reviewsList.__typename) && Intrinsics.m123810e(this.reviews, reviewsList.reviews) && Intrinsics.m123810e(this.summary, reviewsList.summary) && Intrinsics.m123810e(this.noResultsMessageFragment, reviewsList.noResultsMessageFragment);
    }

    public int hashCode() {
        return (((((this.__typename.hashCode() * 31) + this.reviews.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.noResultsMessageFragment.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReviewsList(__typename=" + this.__typename + ", reviews=" + this.reviews + ", summary=" + this.summary + ", noResultsMessageFragment=" + this.noResultsMessageFragment + ")";
    }
}
