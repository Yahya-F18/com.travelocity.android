package com.expedia.bookings.reviews.repository;

import com.expedia.bookings.data.hotels.HotelReviewsScreenResponse;
import com.expedia.bookings.data.hotels.NewReview;
import com.expedia.bookings.data.hotels.ReviewsAndSortAndFilter;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.reviews.HotelReviewParam;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import md0.ActivitySelectedValueInput;
import md0.PaginationInput;
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityDetailsActivityReviewsQuery;
import ws3.AbstractC80849q;

/* compiled from: ReviewsRepository.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\bJ3\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00050\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012JA\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00050\u00042\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H&¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/reviews/repository/ReviewsRepository;", "", "Lcom/expedia/bookings/reviews/HotelReviewParam;", "reviewsParams", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/hotels/HotelReviewsScreenResponse;", "reviewsScreenData", "(Lcom/expedia/bookings/reviews/HotelReviewParam;)Lws3/q;", "Lcom/expedia/bookings/data/hotels/ReviewsAndSortAndFilter;", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "", "hotelId", "reviewId", "Ljava/util/Locale;", "targetLocale", "Lcom/expedia/bookings/data/hotels/NewReview;", "translateReview", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;)Lws3/q;", "activityId", "Lmd0/fm2;", "paginationInput", "", "Lmd0/u4;", "filters", "Lmf/b$h;", "activityReviews", "(Ljava/lang/String;Lmd0/fm2;Ljava/util/List;)Lws3/q;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public interface ReviewsRepository {

    /* compiled from: ReviewsRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AbstractC80849q activityReviews$default(ReviewsRepository reviewsRepository, String str, PaginationInput paginationInput, List list, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: activityReviews");
            }
            if ((i14 & 4) != 0) {
                list = null;
            }
            return reviewsRepository.activityReviews(str, paginationInput, list);
        }
    }

    @NotNull
    AbstractC80849q<EGResult<AndroidActivityDetailsActivityReviewsQuery.Data>> activityReviews(@NotNull String activityId, PaginationInput paginationInput, List<ActivitySelectedValueInput> filters);

    @NotNull
    AbstractC80849q<EGResult<ReviewsAndSortAndFilter>> reviews(@NotNull HotelReviewParam reviewsParams);

    @NotNull
    AbstractC80849q<EGResult<HotelReviewsScreenResponse>> reviewsScreenData(@NotNull HotelReviewParam reviewsParams);

    @NotNull
    AbstractC80849q<EGResult<NewReview>> translateReview(@NotNull String hotelId, @NotNull String reviewId, @NotNull Locale targetLocale);
}
