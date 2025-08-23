package com.expedia.bookings.storefront.destinationrecommendation;

import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import jo.DiscoveryClientSideAnalytics;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationRecommendationAnalyticsActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationAnalyticsActionHandler;", "", "Ljo/c3;", Constants.TRACKING_INFO, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", CarConstants.KEY_PAGE_IDENTIFIER, "", "trackCarouselInteraction", "(Ljo/c3;Lcom/expedia/analytics/tracking/uisPrime/EventType;Ljava/lang/String;)V", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface DestinationRecommendationAnalyticsActionHandler {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int FUNNEL_LOCATION = 10;

    @NotNull
    public static final String LINE_OF_BUSINESS = "U";

    /* compiled from: DestinationRecommendationAnalyticsActionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationAnalyticsActionHandler$Companion;", "", "<init>", "()V", "FUNNEL_LOCATION", "", "LINE_OF_BUSINESS", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int FUNNEL_LOCATION = 10;

        @NotNull
        public static final String LINE_OF_BUSINESS = "U";

        private Companion() {
        }
    }

    void trackCarouselInteraction(@NotNull DiscoveryClientSideAnalytics trackingInfo, @NotNull EventType eventType, @NotNull String pageIdentifier);
}
