package com.expedia.packages.hotels.reviews;

import com.expedia.bookings.reviews.dagger.scopes.ReviewsScope;
import com.expedia.bookings.reviews.tracking.ReviewsTracking;
import com.expedia.hotels.constants.HotelsSharedTrackingConstants;
import com.expedia.hotels.reviews.tracking.HotelReviewsTracking;
import com.expedia.hotels.reviews.util.ReviewsTrackingLobProviderUtil;
import com.expedia.packages.hotels.reviews.tracking.PackagesReviewsTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesReviewsTrackingModule.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/packages/hotels/reviews/PackagesReviewsTrackingModule;", "", "<init>", "()V", "provideReviewsTracking", "Lcom/expedia/bookings/reviews/tracking/ReviewsTracking;", "reviewsTrackingLobProviderUtil", "Lcom/expedia/hotels/reviews/util/ReviewsTrackingLobProviderUtil;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesReviewsTrackingModule {
    public static final int $stable = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @ReviewsScope
    @NotNull
    public final ReviewsTracking provideReviewsTracking(@NotNull ReviewsTrackingLobProviderUtil reviewsTrackingLobProviderUtil) {
        Intrinsics.checkNotNullParameter(reviewsTrackingLobProviderUtil, "reviewsTrackingLobProviderUtil");
        if (reviewsTrackingLobProviderUtil.getLOBForReviewsScreen() != 1) {
            return PackagesReviewsTracking.INSTANCE;
        }
        return new HotelReviewsTracking(new HotelsSharedTrackingConstants(false, null, 2, 0 == true ? 1 : 0));
    }
}
