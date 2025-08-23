package com.expedia.hotels.reviews.util;

import android.content.Intent;
import com.expedia.bookings.data.Codes;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewsTrackingLobProviderUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/hotels/reviews/util/ReviewsTrackingLobProviderUtil;", "", CancelUrlParams.intent, "Landroid/content/Intent;", "<init>", "(Landroid/content/Intent;)V", "getIntent", "()Landroid/content/Intent;", "getLOBForReviewsScreen", "", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ReviewsTrackingLobProviderUtil {
    public static final int $stable = 8;

    @NotNull
    private final Intent intent;

    public ReviewsTrackingLobProviderUtil(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.intent = intent;
    }

    @NotNull
    public final Intent getIntent() {
        return this.intent;
    }

    public final int getLOBForReviewsScreen() {
        return this.intent.getIntExtra(Codes.REVIEWS_SCREEN_TYPE, 2);
    }
}
