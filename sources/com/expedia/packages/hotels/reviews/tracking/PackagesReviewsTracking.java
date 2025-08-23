package com.expedia.packages.hotels.reviews.tracking;

import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.reviews.tracking.ReviewsTracking;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesReviewsTracking.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/packages/hotels/reviews/tracking/PackagesReviewsTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "Lcom/expedia/bookings/reviews/tracking/ReviewsTracking;", "<init>", "()V", "HOTEL_FILTERS", "", "trackFilterSelectClick", "", "filterId", "trackFilterApplyButtonClick", "trackFilterCancelButtonClick", "trackFilterClearButtonClick", "trackTranslateClick", "error", "trackFilterClearAll", "trackReviewsScreenLoad", "pageUsableData", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "trackReviewsErrors", "errorMessage", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesReviewsTracking extends OmnitureTracking implements ReviewsTracking {
    public static final int $stable = 0;

    @NotNull
    private static final String HOTEL_FILTERS = "App.Packages.Reviews.Filter";

    @NotNull
    public static final PackagesReviewsTracking INSTANCE = new PackagesReviewsTracking();

    private PackagesReviewsTracking() {
    }

    @Override // com.expedia.bookings.reviews.tracking.ReviewsTracking
    public void trackFilterApplyButtonClick(@NotNull String filterId) {
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        OmnitureTracking.createAndTrackLinkEvent("App.Packages.Reviews.Filter." + filterId + ".Apply", "Hotel Reviews");
    }

    @Override // com.expedia.bookings.reviews.tracking.ReviewsTracking
    public void trackFilterCancelButtonClick(@NotNull String filterId) {
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        OmnitureTracking.createAndTrackLinkEvent("App.Packages.Reviews.Filter." + filterId + ".Cancel", "Hotel Reviews");
    }

    @Override // com.expedia.bookings.reviews.tracking.ReviewsTracking
    public void trackFilterClearAll() {
        OmnitureTracking.createAndTrackLinkEvent("App.Packages.Reviews.Filter.ClearAll", "Hotel Reviews");
    }

    @Override // com.expedia.bookings.reviews.tracking.ReviewsTracking
    public void trackFilterClearButtonClick(@NotNull String filterId) {
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        OmnitureTracking.createAndTrackLinkEvent("App.Packages.Reviews.Filter." + filterId + ".Clear", "Hotel Reviews");
    }

    @Override // com.expedia.bookings.reviews.tracking.ReviewsTracking
    public void trackFilterSelectClick(@NotNull String filterId) {
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        OmnitureTracking.createAndTrackLinkEvent("App.Packages.Reviews.Filter." + filterId, "Hotel Reviews");
    }

    @Override // com.expedia.bookings.reviews.tracking.ReviewsTracking
    public void trackReviewsErrors(@NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        OmnitureTracking.reviewLoadingError("App.Packages.Reviews.Error", Constants.SERVICE_PACKAGES, errorMessage);
    }

    @Override // com.expedia.bookings.reviews.tracking.ReviewsTracking
    public void trackReviewsScreenLoad(@NotNull PageUsableData pageUsableData) {
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        OmnitureTracking.trackPageLoadEvent("App.Packages.Reviews", pageUsableData, Constants.SERVICE_PACKAGES, new ABTest[0]);
    }

    @Override // com.expedia.bookings.reviews.tracking.ReviewsTracking
    public void trackTranslateClick(String error) {
        String str;
        if (error != null) {
            str = "PHIS:Reviews:SeeTranslation:" + error;
        } else {
            str = null;
        }
        OmnitureTracking.createAndTrackLinkEventWithError("App.Packages.Reviews.SeeTranslation", "Translate User Review", str);
    }
}
