package com.expedia.bookings.data.hotels;

import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelReviewsScreenResponse.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003JG\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\b\b\u0002\u0010\u000b\u001a\u00020\bHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\bHÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/HotelReviewsScreenResponse;", "", "headerData", "Lcom/expedia/bookings/data/hotels/HeaderData;", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "", "Lcom/expedia/bookings/data/hotels/NewReview;", "appliedFilterCount", "", "sortAndFilter", "Lcom/expedia/bookings/data/hotels/SortAndFilter;", "reviewsCount", "<init>", "(Lcom/expedia/bookings/data/hotels/HeaderData;Ljava/util/List;ILjava/util/List;I)V", "getHeaderData", "()Lcom/expedia/bookings/data/hotels/HeaderData;", "setHeaderData", "(Lcom/expedia/bookings/data/hotels/HeaderData;)V", "getReviews", "()Ljava/util/List;", "setReviews", "(Ljava/util/List;)V", "getAppliedFilterCount", "()I", "setAppliedFilterCount", "(I)V", "getSortAndFilter", "setSortAndFilter", "getReviewsCount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HotelReviewsScreenResponse {
    private int appliedFilterCount;

    @NotNull
    private HeaderData headerData;

    @NotNull
    private List<NewReview> reviews;
    private final int reviewsCount;

    @NotNull
    private List<SortAndFilter> sortAndFilter;

    public HotelReviewsScreenResponse(@NotNull HeaderData headerData, @NotNull List<NewReview> reviews, int i14, @NotNull List<SortAndFilter> sortAndFilter, int i15) {
        Intrinsics.checkNotNullParameter(headerData, "headerData");
        Intrinsics.checkNotNullParameter(reviews, "reviews");
        Intrinsics.checkNotNullParameter(sortAndFilter, "sortAndFilter");
        this.headerData = headerData;
        this.reviews = reviews;
        this.appliedFilterCount = i14;
        this.sortAndFilter = sortAndFilter;
        this.reviewsCount = i15;
    }

    public static /* synthetic */ HotelReviewsScreenResponse copy$default(HotelReviewsScreenResponse hotelReviewsScreenResponse, HeaderData headerData, List list, int i14, List list2, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            headerData = hotelReviewsScreenResponse.headerData;
        }
        if ((i16 & 2) != 0) {
            list = hotelReviewsScreenResponse.reviews;
        }
        if ((i16 & 4) != 0) {
            i14 = hotelReviewsScreenResponse.appliedFilterCount;
        }
        if ((i16 & 8) != 0) {
            list2 = hotelReviewsScreenResponse.sortAndFilter;
        }
        if ((i16 & 16) != 0) {
            i15 = hotelReviewsScreenResponse.reviewsCount;
        }
        int i17 = i15;
        int i18 = i14;
        return hotelReviewsScreenResponse.copy(headerData, list, i18, list2, i17);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final HeaderData getHeaderData() {
        return this.headerData;
    }

    @NotNull
    public final List<NewReview> component2() {
        return this.reviews;
    }

    /* renamed from: component3, reason: from getter */
    public final int getAppliedFilterCount() {
        return this.appliedFilterCount;
    }

    @NotNull
    public final List<SortAndFilter> component4() {
        return this.sortAndFilter;
    }

    /* renamed from: component5, reason: from getter */
    public final int getReviewsCount() {
        return this.reviewsCount;
    }

    @NotNull
    public final HotelReviewsScreenResponse copy(@NotNull HeaderData headerData, @NotNull List<NewReview> reviews, int appliedFilterCount, @NotNull List<SortAndFilter> sortAndFilter, int reviewsCount) {
        Intrinsics.checkNotNullParameter(headerData, "headerData");
        Intrinsics.checkNotNullParameter(reviews, "reviews");
        Intrinsics.checkNotNullParameter(sortAndFilter, "sortAndFilter");
        return new HotelReviewsScreenResponse(headerData, reviews, appliedFilterCount, sortAndFilter, reviewsCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelReviewsScreenResponse)) {
            return false;
        }
        HotelReviewsScreenResponse hotelReviewsScreenResponse = (HotelReviewsScreenResponse) other;
        return Intrinsics.m123810e(this.headerData, hotelReviewsScreenResponse.headerData) && Intrinsics.m123810e(this.reviews, hotelReviewsScreenResponse.reviews) && this.appliedFilterCount == hotelReviewsScreenResponse.appliedFilterCount && Intrinsics.m123810e(this.sortAndFilter, hotelReviewsScreenResponse.sortAndFilter) && this.reviewsCount == hotelReviewsScreenResponse.reviewsCount;
    }

    public final int getAppliedFilterCount() {
        return this.appliedFilterCount;
    }

    @NotNull
    public final HeaderData getHeaderData() {
        return this.headerData;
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
        return (((((((this.headerData.hashCode() * 31) + this.reviews.hashCode()) * 31) + Integer.hashCode(this.appliedFilterCount)) * 31) + this.sortAndFilter.hashCode()) * 31) + Integer.hashCode(this.reviewsCount);
    }

    public final void setAppliedFilterCount(int i14) {
        this.appliedFilterCount = i14;
    }

    public final void setHeaderData(@NotNull HeaderData headerData) {
        Intrinsics.checkNotNullParameter(headerData, "<set-?>");
        this.headerData = headerData;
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
        return "HotelReviewsScreenResponse(headerData=" + this.headerData + ", reviews=" + this.reviews + ", appliedFilterCount=" + this.appliedFilterCount + ", sortAndFilter=" + this.sortAndFilter + ", reviewsCount=" + this.reviewsCount + ")";
    }

    public /* synthetic */ HotelReviewsScreenResponse(HeaderData headerData, List list, int i14, List list2, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(headerData, list, (i16 & 4) != 0 ? 0 : i14, list2, (i16 & 16) != 0 ? 0 : i15);
    }
}
