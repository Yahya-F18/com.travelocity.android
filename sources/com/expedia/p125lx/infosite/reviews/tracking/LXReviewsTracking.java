package com.expedia.p125lx.infosite.reviews.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.analytics.ClickAnalytics;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.p125lx.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXReviewsTracking.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/lx/infosite/reviews/tracking/LXReviewsTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackClickEvent", "", "analytics", "Lcom/expedia/bookings/analytics/ClickAnalytics;", "trackPageLoad", "pageUsableData", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXReviewsTracking extends OmnitureTracking {
    public static final int $stable = 0;

    public final void trackClickEvent(ClickAnalytics analytics) {
        if (analytics != null) {
            OmnitureTracking.createAndTrackLinkEvent(analytics.getReferrerId(), analytics.getLinkName());
        }
    }

    public final void trackPageLoad(@NotNull PageUsableData pageUsableData) {
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        AppAnalytics appAnalyticsInternalTrackAppLX = OmnitureTracking.internalTrackAppLX(Constants.LX_REVIEWS_PAGE_NAME);
        OmnitureTracking.addPageLoadTimeTrackingEvents(appAnalyticsInternalTrackAppLX, pageUsableData);
        appAnalyticsInternalTrackAppLX.track();
    }
}
