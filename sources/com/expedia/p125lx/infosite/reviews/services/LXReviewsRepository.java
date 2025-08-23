package com.expedia.p125lx.infosite.reviews.services;

import com.expedia.bookings.data.hotels.HotelReviewsScreenResponse;
import com.expedia.bookings.data.hotels.NewReview;
import com.expedia.bookings.data.hotels.ReviewsAndSortAndFilter;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.reviews.HotelReviewParam;
import com.expedia.bookings.reviews.dagger.scopes.ReviewsScope;
import com.expedia.bookings.reviews.repository.ReviewsRepository;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivitySelectedValueInput;
import md0.PaginationInput;
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityDetailsActivityReviewsQuery;
import ws3.AbstractC80849q;

/* compiled from: LXReviewsRepository.kt */
@ReviewsScope
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\fJ3\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\t0\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\t0\b2\u0006\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/lx/infosite/reviews/services/LXReviewsRepository;", "Lcom/expedia/bookings/reviews/repository/ReviewsRepository;", "Lcom/expedia/lx/infosite/reviews/services/LXReviewsNetworkDataSource;", "networkDataSource", "<init>", "(Lcom/expedia/lx/infosite/reviews/services/LXReviewsNetworkDataSource;)V", "Lcom/expedia/bookings/reviews/HotelReviewParam;", "reviewsParams", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/hotels/HotelReviewsScreenResponse;", "reviewsScreenData", "(Lcom/expedia/bookings/reviews/HotelReviewParam;)Lws3/q;", "Lcom/expedia/bookings/data/hotels/ReviewsAndSortAndFilter;", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "", "hotelId", "reviewId", "Ljava/util/Locale;", "targetLocale", "Lcom/expedia/bookings/data/hotels/NewReview;", "translateReview", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;)Lws3/q;", "activityId", "Lmd0/fm2;", "paginationInput", "", "Lmd0/u4;", "filters", "Lmf/b$h;", "activityReviews", "(Ljava/lang/String;Lmd0/fm2;Ljava/util/List;)Lws3/q;", "Lcom/expedia/lx/infosite/reviews/services/LXReviewsNetworkDataSource;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXReviewsRepository implements ReviewsRepository {
    public static final int $stable = 8;

    @NotNull
    private final LXReviewsNetworkDataSource networkDataSource;

    public LXReviewsRepository(@NotNull LXReviewsNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }

    @Override // com.expedia.bookings.reviews.repository.ReviewsRepository
    @NotNull
    public AbstractC80849q<EGResult<AndroidActivityDetailsActivityReviewsQuery.Data>> activityReviews(@NotNull String activityId, PaginationInput paginationInput, List<ActivitySelectedValueInput> filters) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        AbstractC80849q<EGResult<AndroidActivityDetailsActivityReviewsQuery.Data>> abstractC80849qStartWithItem = this.networkDataSource.fetchReviews(activityId, paginationInput, filters).startWithItem(new EGResult.Loading(null));
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem, "startWithItem(...)");
        return abstractC80849qStartWithItem;
    }

    @Override // com.expedia.bookings.reviews.repository.ReviewsRepository
    @NotNull
    public AbstractC80849q<EGResult<ReviewsAndSortAndFilter>> reviews(@NotNull HotelReviewParam reviewsParams) {
        Intrinsics.checkNotNullParameter(reviewsParams, "reviewsParams");
        AbstractC80849q<EGResult<ReviewsAndSortAndFilter>> abstractC80849qEmpty = AbstractC80849q.empty();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qEmpty, "empty(...)");
        return abstractC80849qEmpty;
    }

    @Override // com.expedia.bookings.reviews.repository.ReviewsRepository
    @NotNull
    public AbstractC80849q<EGResult<HotelReviewsScreenResponse>> reviewsScreenData(@NotNull HotelReviewParam reviewsParams) {
        Intrinsics.checkNotNullParameter(reviewsParams, "reviewsParams");
        AbstractC80849q<EGResult<HotelReviewsScreenResponse>> abstractC80849qEmpty = AbstractC80849q.empty();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qEmpty, "empty(...)");
        return abstractC80849qEmpty;
    }

    @Override // com.expedia.bookings.reviews.repository.ReviewsRepository
    @NotNull
    public AbstractC80849q<EGResult<NewReview>> translateReview(@NotNull String hotelId, @NotNull String reviewId, @NotNull Locale targetLocale) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        Intrinsics.checkNotNullParameter(reviewId, "reviewId");
        Intrinsics.checkNotNullParameter(targetLocale, "targetLocale");
        AbstractC80849q<EGResult<NewReview>> abstractC80849qEmpty = AbstractC80849q.empty();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qEmpty, "empty(...)");
        return abstractC80849qEmpty;
    }
}
