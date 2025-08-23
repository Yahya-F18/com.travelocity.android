package com.expedia.bookings.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.androidcommon.tracking.AppReviewTracking;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppReviewTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/tracking/AppReviewTrackingImpl;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "Lcom/expedia/bookings/androidcommon/tracking/AppReviewTracking;", "<init>", "()V", "ITIN_RATE_APP", "", "trackItinAppRatingClickNo", "", "trackItinAppRatingClickReview", "trackItinUserRating", "trackItinAppRatingClick", "rfrrid", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AppReviewTrackingImpl extends OmnitureTracking implements AppReviewTracking {
    public static final int $stable = 0;

    @NotNull
    private final String ITIN_RATE_APP = "App.RateApp";

    private final void trackItinAppRatingClick(String rfrrid) {
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase(this.ITIN_RATE_APP);
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(28, rfrrid);
        appAnalyticsCreateTrackPageLoadEventBase.setProp(16, rfrrid);
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackPageLoadEventBase, "Rate App Action", null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.androidcommon.tracking.AppReviewTracking
    public void trackItinAppRatingClickNo() {
        trackItinAppRatingClick("App.RateApp.NoThanks");
    }

    @Override // com.expedia.bookings.androidcommon.tracking.AppReviewTracking
    public void trackItinAppRatingClickReview() {
        trackItinAppRatingClick("App.RateApp.Review");
    }

    @Override // com.expedia.bookings.androidcommon.tracking.AppReviewTracking
    public void trackItinUserRating() {
        OmnitureTracking.createTrackPageLoadEventBase(this.ITIN_RATE_APP).track();
    }
}
