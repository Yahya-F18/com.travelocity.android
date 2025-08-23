package com.expedia.hotels.searchresults.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.bookings.utils.Constants;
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

/* compiled from: RecentActivitiesAnalyticsHandler.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandlerImpl;", "Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandler;", "Lcom/expedia/analytics/legacy/AppAnalytics;", "appAnalytics", "<init>", "(Lcom/expedia/analytics/legacy/AppAnalytics;)V", "Ljo/c3;", Constants.TRACKING_INFO, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", "trackCarouselInteraction", "(Ljo/c3;Lcom/expedia/analytics/tracking/uisPrime/EventType;)V", "Lcom/expedia/analytics/legacy/AppAnalytics;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class RecentActivitiesAnalyticsHandlerImpl implements RecentActivitiesAnalyticsHandler {
    public static final int $stable = 8;

    @NotNull
    private final AppAnalytics appAnalytics;

    public RecentActivitiesAnalyticsHandlerImpl(@NotNull AppAnalytics appAnalytics) {
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        this.appAnalytics = appAnalytics;
    }

    @Override // com.expedia.hotels.searchresults.tracking.RecentActivitiesAnalyticsHandler
    public void trackCarouselInteraction(@NotNull DiscoveryClientSideAnalytics trackingInfo, @NotNull EventType eventType) {
        AnalyticsMicroMessage analyticsMicroMessage;
        Intrinsics.checkNotNullParameter(trackingInfo, "trackingInfo");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String type = eventType.getType();
        UISPrimeData.UISPrimeReferrer uISPrimeReferrer = new UISPrimeData.UISPrimeReferrer(trackingInfo.getReferrerId(), trackingInfo.getLinkName(), type);
        List<AnalyticsMicroMessage> listM123533t = C41063f.m123533t(new AnalyticsMicroMessage(uISPrimeReferrer.getSchemaName(), uISPrimeReferrer));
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
