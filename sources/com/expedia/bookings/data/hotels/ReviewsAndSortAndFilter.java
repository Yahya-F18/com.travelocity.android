package com.expedia.bookings.data.hotels;

import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelReviewsScreenResponse.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/ReviewsAndSortAndFilter;", "", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "", "Lcom/expedia/bookings/data/hotels/NewReview;", "appliedFilterCount", "", "sortAndFilter", "Lcom/expedia/bookings/data/hotels/SortAndFilter;", "reviewsCount", "<init>", "(Ljava/util/List;ILjava/util/List;I)V", "getReviews", "()Ljava/util/List;", "setReviews", "(Ljava/util/List;)V", "getAppliedFilterCount", "()I", "setAppliedFilterCount", "(I)V", "getSortAndFilter", "setSortAndFilter", "getReviewsCount", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ReviewsAndSortAndFilter {
    private int appliedFilterCount;

    @NotNull
    private List<NewReview> reviews;
    private final int reviewsCount;

    @NotNull
    private List<SortAndFilter> sortAndFilter;

    public ReviewsAndSortAndFilter(@NotNull List<NewReview> reviews, int i14, @NotNull List<SortAndFilter> sortAndFilter, int i15) {
        Intrinsics.checkNotNullParameter(reviews, "reviews");
        Intrinsics.checkNotNullParameter(sortAndFilter, "sortAndFilter");
        this.reviews = reviews;
        this.appliedFilterCount = i14;
        this.sortAndFilter = sortAndFilter;
        this.reviewsCount = i15;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReviewsAndSortAndFilter copy$default(ReviewsAndSortAndFilter reviewsAndSortAndFilter, List list, int i14, List list2, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            list = reviewsAndSortAndFilter.reviews;
        }
        if ((i16 & 2) != 0) {
            i14 = reviewsAndSortAndFilter.appliedFilterCount;
        }
        if ((i16 & 4) != 0) {
            list2 = reviewsAndSortAndFilter.sortAndFilter;
        }
        if ((i16 & 8) != 0) {
            i15 = reviewsAndSortAndFilter.reviewsCount;
        }
        return reviewsAndSortAndFilter.copy(list, i14, list2, i15);
    }

    @NotNull
    public final List<NewReview> component1() {
        return this.reviews;
    }

    /* renamed from: component2, reason: from getter */
    public final int getAppliedFilterCount() {
        return this.appliedFilterCount;
    }

    @NotNull
    public final List<SortAndFilter> component3() {
        return this.sortAndFilter;
    }

    /* renamed from: component4, reason: from getter */
    public final int getReviewsCount() {
        return this.reviewsCount;
    }

    @NotNull
    public final ReviewsAndSortAndFilter copy(@NotNull List<NewReview> reviews, int appliedFilterCount, @NotNull List<SortAndFilter> sortAndFilter, int reviewsCount) {
        Intrinsics.checkNotNullParameter(reviews, "reviews");
        Intrinsics.checkNotNullParameter(sortAndFilter, "sortAndFilter");
        return new ReviewsAndSortAndFilter(reviews, appliedFilterCount, sortAndFilter, reviewsCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewsAndSortAndFilter)) {
            return false;
        }
        ReviewsAndSortAndFilter reviewsAndSortAndFilter = (ReviewsAndSortAndFilter) other;
        return Intrinsics.m123810e(this.reviews, reviewsAndSortAndFilter.reviews) && this.appliedFilterCount == reviewsAndSortAndFilter.appliedFilterCount && Intrinsics.m123810e(this.sortAndFilter, reviewsAndSortAndFilter.sortAndFilter) && this.reviewsCount == reviewsAndSortAndFilter.reviewsCount;
    }

    public final int getAppliedFilterCount() {
        return this.appliedFilterCount;
    }

    @NotNull
    public final List<NewReview> getReviews() {
        return this.reviews;
    }

    public final int getReviewsCount() {
        return this.reviewsCount;
    }

    @NotNull
    public final List<SortAndFilter> getSortAndFilter() {
        return this.sortAndFilter;
    }

    public int hashCode() {
        return (((((this.reviews.hashCode() * 31) + Integer.hashCode(this.appliedFilterCount)) * 31) + this.sortAndFilter.hashCode()) * 31) + Integer.hashCode(this.reviewsCount);
    }

    public final void setAppliedFilterCount(int i14) {
        this.appliedFilterCount = i14;
    }

    public final void setReviews(@NotNull List<NewReview> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.reviews = list;
    }

    public final void setSortAndFilter(@NotNull List<SortAndFilter> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sortAndFilter = list;
    }

    @NotNull
    public String toString() {
        return "ReviewsAndSortAndFilter(reviews=" + this.reviews + ", appliedFilterCount=" + this.appliedFilterCount + ", sortAndFilter=" + this.sortAndFilter + ", reviewsCount=" + this.reviewsCount + ")";
    }

    public /* synthetic */ ReviewsAndSortAndFilter(List list, int i14, List list2, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i16 & 2) != 0 ? 0 : i14, list2, (i16 & 8) != 0 ? 0 : i15);
    }
}
