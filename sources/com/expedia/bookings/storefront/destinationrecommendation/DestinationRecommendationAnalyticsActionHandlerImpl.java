package com.expedia.bookings.storefront.destinationrecommendation;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.google.gson.C19435m;
import com.google.gson.C19436n;
import java.util.ArrayList;
import java.util.List;
import jo.DiscoveryClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationRecommendationAnalyticsActionHandler.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationAnalyticsActionHandlerImpl;", "Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationAnalyticsActionHandler;", "Lcom/expedia/analytics/legacy/AppAnalytics;", "appAnalytics", "<init>", "(Lcom/expedia/analytics/legacy/AppAnalytics;)V", "Ljo/c3;", Constants.TRACKING_INFO, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", CarConstants.KEY_PAGE_IDENTIFIER, "", "trackCarouselInteraction", "(Ljo/c3;Lcom/expedia/analytics/tracking/uisPrime/EventType;Ljava/lang/String;)V", "Lcom/expedia/analytics/legacy/AppAnalytics;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DestinationRecommendationAnalyticsActionHandlerImpl implements DestinationRecommendationAnalyticsActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final AppAnalytics appAnalytics;

    public DestinationRecommendationAnalyticsActionHandlerImpl(@NotNull AppAnalytics appAnalytics) {
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        this.appAnalytics = appAnalytics;
    }

    @Override // com.expedia.bookings.storefront.destinationrecommendation.DestinationRecommendationAnalyticsActionHandler
    public void trackCarouselInteraction(@NotNull DiscoveryClientSideAnalytics trackingInfo, @NotNull EventType eventType, @NotNull String pageIdentifier) {
        AnalyticsMicroMessage analyticsMicroMessage;
        Intrinsics.checkNotNullParameter(trackingInfo, "trackingInfo");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(pageIdentifier, "pageIdentifier");
        String type = eventType.getType();
        UISPrimeData.UISPrimeReferrer uISPrimeReferrer = new UISPrimeData.UISPrimeReferrer(trackingInfo.getReferrerId(), trackingInfo.getLinkName(), type);
        UISPrimeData.PageIdentity pageIdentity = new UISPrimeData.PageIdentity(10, "U", pageIdentifier);
        List<AnalyticsMicroMessage> listM123533t = C41063f.m123533t(new AnalyticsMicroMessage(uISPrimeReferrer.getSchemaName(), uISPrimeReferrer), new AnalyticsMicroMessage(pageIdentity.getSchemaName(), pageIdentity));
        List<DiscoveryClientSideAnalytics.UisPrimeMessage> listM111747d = trackingInfo.m111747d();
        ArrayList arrayList = new ArrayList();
        for (DiscoveryClientSideAnalytics.UisPrimeMessage uisPrimeMessage : listM111747d) {
            try {
                String schemaName = uisPrimeMessage.getSchemaName();
                C19435m c19435mM53956k = C19436n.m53978d(uisPrimeMessage.getMessageContent()).m53956k();
                Intrinsics.checkNotNullExpressionValue(c19435mM53956k, "getAsJsonObject(...)");
                analyticsMicroMessage = new AnalyticsMicroMessage(schemaName, c19435mM53956k);
            } catch (Exception unused) {
                analyticsMicroMessage = null;
            }
            if (analyticsMicroMessage != null) {
                arrayList.add(analyticsMicroMessage);
            }
        }
        listM123533t.addAll(arrayList);
        this.appAnalytics.trackCustomMicroMessages(listM123533t);
    }
}
