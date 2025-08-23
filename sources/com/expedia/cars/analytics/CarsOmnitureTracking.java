package com.expedia.cars.analytics;

import com.expedia.analytics.legacy.omnitureData.AdobeDataToAnalyticsMapper;
import com.expedia.analytics.tracking.OmnitureTracking;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsOmnitureTracking.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007J\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\u0005¨\u0006\r"}, m122960d2 = {"Lcom/expedia/cars/analytics/CarsOmnitureTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackBEXAPIResults", "", "analyticsData", "", "", "", "trackRecentSearchDisplayed", "trackRecentSearchClicked", "trackRecentSearchDisplayedWithoutResult", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsOmnitureTracking extends OmnitureTracking {
    public static final int $stable = 0;

    public final void trackBEXAPIResults(@NotNull Map<String, ? extends Object> analyticsData) {
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        AdobeDataToAnalyticsMapper.trackBEXResponse$default(OmnitureTracking.adobeDataToAnalyticsMapper, analyticsData, false, 2, null);
    }

    public final void trackRecentSearchClicked() {
        OmnitureTracking.createAndTrackLinkEvent(RefererId.RECENT_SEARCH_CLICKED, LinkName.RECENT_SEARCH_CLICKED);
    }

    public final void trackRecentSearchDisplayed() {
        OmnitureTracking.createAndTrackLinkEvent(RefererId.RECENT_SEARCH_DISPLAYED, LinkName.RECENT_SEARCH_DISPLAYED);
    }

    public final void trackRecentSearchDisplayedWithoutResult() {
        OmnitureTracking.createAndTrackLinkEvent(RefererId.RECENT_SEARCH_DISPLAYED_WITH_NO_RESULTS, LinkName.RECENT_SEARCH_DISPLAYED_WITH_NO_RESULTS);
    }
}
