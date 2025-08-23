package com.expedia.hotels.reviews.tracking;

import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.reviews.tracking.ReviewsTracking;
import com.expedia.hotels.constants.HotelsSharedTrackingConstants;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelReviewsTracking.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\fH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/hotels/reviews/tracking/HotelReviewsTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "Lcom/expedia/bookings/reviews/tracking/ReviewsTracking;", "hotelsSharedTrackingConstants", "Lcom/expedia/hotels/constants/HotelsSharedTrackingConstants;", "<init>", "(Lcom/expedia/hotels/constants/HotelsSharedTrackingConstants;)V", "getHotelsSharedTrackingConstants", "()Lcom/expedia/hotels/constants/HotelsSharedTrackingConstants;", "trackFilterSelectClick", "", "filterId", "", "trackFilterApplyButtonClick", "trackFilterClearButtonClick", "trackFilterCancelButtonClick", "trackTranslateClick", "error", "trackFilterClearAll", "trackReviewsScreenLoad", "pageUsableData", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "trackReviewsErrors", "errorMessage", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelReviewsTracking extends OmnitureTracking implements ReviewsTracking {
    public static final int $stable = 8;

    @NotNull
    private final HotelsSharedTrackingConstants hotelsSharedTrackingConstants;

    public HotelReviewsTracking(@NotNull HotelsSharedTrackingConstants hotelsSharedTrackingConstants) {
        Intrinsics.checkNotNullParameter(hotelsSharedTrackingConstants, "hotelsSharedTrackingConstants");
        this.hotelsSharedTrackingConstants = hotelsSharedTrackingConstants;
    }

    @NotNull
    public final HotelsSharedTrackingConstants getHotelsSharedTrackingConstants() {
        return this.hotelsSharedTrackingConstants;
    }

    @Override // com.expedia.bookings.reviews.tracking.ReviewsTracking
    public void trackFilterApplyButtonClick(@NotNull String filterId) {
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        OmnitureTracking.createAndTrackLinkEvent(this.hotelsSharedTrackingConstants.getHOTEL_FILTERS() + TypeaheadConstants.DOT_VALUE + filterId + ".Apply", this.hotelsSharedTrackingConstants.getREVIEWS());
    }

    @Override // com.expedia.bookings.reviews.tracking.ReviewsTracking
    public void trackFilterCancelButtonClick(@NotNull String filterId) {
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        OmnitureTracking.createAndTrackLinkEvent(this.hotelsSharedTrackingConstants.getHOTEL_FILTERS() + TypeaheadConstants.DOT_VALUE + filterId + ".Cancel", this.hotelsSharedTrackingConstants.getREVIEWS());
    }

    @Override // com.expedia.bookings.reviews.tracking.ReviewsTracking
    public void trackFilterClearAll() {
        OmnitureTracking.createAndTrackLinkEvent(this.hotelsSharedTrackingConstants.getHOTEL_FILTERS() + ".ClearAll", this.hotelsSharedTrackingConstants.getREVIEWS());
    }

    @Override // com.expedia.bookings.reviews.tracking.ReviewsTracking
    public void trackFilterClearButtonClick(@NotNull String filterId) {
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        OmnitureTracking.createAndTrackLinkEvent(this.hotelsSharedTrackingConstants.getHOTEL_FILTERS() + TypeaheadConstants.DOT_VALUE + filterId + ".Clear", this.hotelsSharedTrackingConstants.getREVIEWS());
    }

    @Override // com.expedia.bookings.reviews.tracking.ReviewsTracking
    public void trackFilterSelectClick(@NotNull String filterId) {
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        OmnitureTracking.createAndTrackLinkEvent(this.hotelsSharedTrackingConstants.getHOTEL_FILTERS() + TypeaheadConstants.DOT_VALUE + filterId, this.hotelsSharedTrackingConstants.getREVIEWS());
    }

    @Override // com.expedia.bookings.reviews.tracking.ReviewsTracking
    public void trackReviewsErrors(@NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        OmnitureTracking.reviewLoadingError(this.hotelsSharedTrackingConstants.getHOTELS_REVIEWS_ERROR(), this.hotelsSharedTrackingConstants.getHOTELV2_LOB(), errorMessage);
    }

    @Override // com.expedia.bookings.reviews.tracking.ReviewsTracking
    public void trackReviewsScreenLoad(@NotNull PageUsableData pageUsableData) {
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        OmnitureTracking.trackPageLoadEvent(this.hotelsSharedTrackingConstants.getHOTELSV2_REVIEWS(), pageUsableData, this.hotelsSharedTrackingConstants.getHOTELV2_LOB(), new ABTest[0]);
    }

    @Override // com.expedia.bookings.reviews.tracking.ReviewsTracking
    public void trackTranslateClick(String error) {
        String str;
        String str2 = this.hotelsSharedTrackingConstants.getHOTELSV2_REVIEWS() + ".SeeTranslation";
        String reviews_translate = this.hotelsSharedTrackingConstants.getREVIEWS_TRANSLATE();
        if (error != null) {
            str = "HIS:Reviews:SeeTranslation:" + error;
        } else {
            str = null;
        }
        OmnitureTracking.createAndTrackLinkEventWithError(str2, reviews_translate, str);
    }
}
