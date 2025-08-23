package com.expedia.hotels.reviews.dagger.modules;

import com.expedia.bookings.reviews.dagger.scopes.ReviewsScope;
import com.expedia.bookings.reviews.tracking.ReviewsTracking;
import com.expedia.hotels.constants.HotelsSharedTrackingConstants;
import com.expedia.hotels.reviews.tracking.HotelReviewsTracking;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelReviewsTrackingModule.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/hotels/reviews/dagger/modules/HotelReviewsTrackingModule;", "", "<init>", "()V", "provideReviewsTracking", "Lcom/expedia/bookings/reviews/tracking/ReviewsTracking;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelReviewsTrackingModule {
    public static final int $stable = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @ReviewsScope
    @NotNull
    public final ReviewsTracking provideReviewsTracking() {
        return new HotelReviewsTracking(new HotelsSharedTrackingConstants(true, null, 2, 0 == true ? 1 : 0));
    }
}
