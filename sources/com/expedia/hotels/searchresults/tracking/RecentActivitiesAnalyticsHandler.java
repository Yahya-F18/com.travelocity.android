package com.expedia.hotels.searchresults.tracking;

import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import jo.DiscoveryClientSideAnalytics;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentActivitiesAnalyticsHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandler;", "", "Ljo/c3;", Constants.TRACKING_INFO, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", "trackCarouselInteraction", "(Ljo/c3;Lcom/expedia/analytics/tracking/uisPrime/EventType;)V", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface RecentActivitiesAnalyticsHandler {
    void trackCarouselInteraction(@NotNull DiscoveryClientSideAnalytics trackingInfo, @NotNull EventType eventType);
}
