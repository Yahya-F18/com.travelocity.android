package com.expedia.bookings.itin.analytics;

import com.appsflyer.AppsFlyerProperties;
import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.EventTypeKt;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.analytics.PageData;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsValues;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionEventTracking;
import com.expedia.bookings.data.sdui.SDUIImpressionUISPrimeAnalytics;
import com.expedia.bookings.data.sdui.SDUIPageLoadTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.google.gson.C19435m;
import com.google.gson.C19436n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsLoggerImpl.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J)\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0002\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000bH\u0016J\u001a\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00182\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/itin/analytics/AnalyticsLoggerImpl;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "<init>", "()V", "wantedOtherMap", "", "", "logEvent", "", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "pageData", "Lcom/expedia/bookings/analytics/PageData;", "logPageLoad", "pageLoad", "Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;", "pageUsableTime", "", "(Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;Ljava/lang/Long;Lcom/expedia/bookings/analytics/PageData;)V", "logImpression", "impression", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "logImpressionEvent", "Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class AnalyticsLoggerImpl extends OmnitureTracking implements AnalyticsLogger {

    @NotNull
    public static final AnalyticsLoggerImpl INSTANCE = new AnalyticsLoggerImpl();

    @NotNull
    private static final Map<String, String> wantedOtherMap = C41077t.m123594n(TuplesKt.m122991a(AppsFlyerProperties.CHANNEL, "&&channel"), TuplesKt.m122991a("resolution", "&&resolution"), TuplesKt.m122991a("products", "&&products"), TuplesKt.m122991a("currencyCode", "&&cc"), TuplesKt.m122991a("purchaseID", "&&purchaseID"), TuplesKt.m122991a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "&&linkName"), TuplesKt.m122991a("linkType", "&&linkType"), TuplesKt.m122991a("linkUrl", "&&linkURL"), TuplesKt.m122991a("pev2", "pev2"), TuplesKt.m122991a("Referrer", "&&r"));
    public static final int $stable = 8;

    private AnalyticsLoggerImpl() {
    }

    @Override // com.expedia.bookings.analytics.AnalyticsLogger
    public void logEvent(@NotNull SDUIAnalytics analytics, PageData pageData) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        ArrayList arrayList = new ArrayList();
        analytics.getCustomUisPrimeMessage();
        List<Pair<String, String>> customUisPrimeMessage = analytics.getCustomUisPrimeMessage();
        if (customUisPrimeMessage != null) {
            Iterator<T> it = customUisPrimeMessage.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                try {
                    C19435m c19435mM53956k = C19436n.m53978d((String) pair.m122971f()).m53956k();
                    String str = (String) pair.m122970e();
                    Intrinsics.m123812g(c19435mM53956k);
                    arrayList.add(new AnalyticsMicroMessage(str, c19435mM53956k));
                } catch (Exception unused) {
                }
            }
        }
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent(analytics.getRefId());
        appAnalyticsCreateTrackLinkEvent.setPageData(pageData);
        String eVar12 = analytics.getEVar12();
        if (eVar12 != null) {
            appAnalyticsCreateTrackLinkEvent.setEvar(12, eVar12);
        }
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, analytics.getLink(), EventTypeKt.toEventType(analytics.getEventType()), false, arrayList, 4, null);
    }

    @Override // com.expedia.bookings.analytics.AnalyticsLogger
    public void logImpression(@NotNull SDUIImpressionAnalytics impression, PageData pageData) {
        Intrinsics.checkNotNullParameter(impression, "impression");
        String event = SDUIImpressionAnalyticsExtensionKt.getEvent(impression);
        if (event != null) {
            if (impression.getValue() != null) {
                event = event + "=" + impression.getValue();
            }
            OmnitureTracking.trackSimpleEvent(SDUIImpressionAnalyticsExtensionKt.getPageName(impression), event, null, pageData);
        }
        SDUIImpressionUISPrimeAnalytics uisPrimeAnalytics = impression.getUisPrimeAnalytics();
        if (uisPrimeAnalytics != null) {
            AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(uisPrimeAnalytics.getReferrerId()), uisPrimeAnalytics.getLinkName(), EventType.Impression.INSTANCE, false, null, 12, null);
        }
    }

    @Override // com.expedia.bookings.analytics.AnalyticsLogger
    public void logImpressionEvent(@NotNull SDUIImpressionEventTracking impression, PageData pageData) {
        Intrinsics.checkNotNullParameter(impression, "impression");
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent(impression.getReferrerId());
        appAnalyticsCreateTrackLinkEvent.setPageData(pageData);
        String linkName = impression.getLinkName();
        EventType.Companion companion = EventType.INSTANCE;
        String event = impression.getEvent();
        if (event == null) {
            event = "";
        }
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, linkName, companion.fromString(event), false, null, 12, null);
    }

    @Override // com.expedia.bookings.analytics.AnalyticsLogger
    public void logPageLoad(@NotNull SDUIPageLoadTracking pageLoad, Long pageUsableTime, PageData pageData) {
        Intrinsics.checkNotNullParameter(pageLoad, "pageLoad");
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase(pageLoad.getPageName());
        for (SDUIAnalyticsValues sDUIAnalyticsValues : pageLoad.getAnalyticsValues()) {
            if (sDUIAnalyticsValues instanceof SDUIAnalyticsValues.Prop) {
                SDUIAnalyticsValues.Prop prop = (SDUIAnalyticsValues.Prop) sDUIAnalyticsValues;
                appAnalyticsCreateTrackPageLoadEventBase.setProp(prop.getKey(), prop.getValue());
            } else if (sDUIAnalyticsValues instanceof SDUIAnalyticsValues.EVar) {
                SDUIAnalyticsValues.EVar eVar = (SDUIAnalyticsValues.EVar) sDUIAnalyticsValues;
                appAnalyticsCreateTrackPageLoadEventBase.setEvar(eVar.getKey(), eVar.getValue());
            } else {
                if (!(sDUIAnalyticsValues instanceof SDUIAnalyticsValues.Other)) {
                    throw new NoWhenBranchMatchedException();
                }
                Map<String, String> map = wantedOtherMap;
                SDUIAnalyticsValues.Other other = (SDUIAnalyticsValues.Other) sDUIAnalyticsValues;
                if (map.containsKey(other.getKey())) {
                    appAnalyticsCreateTrackPageLoadEventBase.setOthers((String) C41077t.m123591k(map, other.getKey()), other.getValue());
                }
            }
        }
        if (pageLoad.getEvents() != null) {
            String events = pageLoad.getEvents();
            Intrinsics.m123812g(events);
            appAnalyticsCreateTrackPageLoadEventBase.appendEvents(events);
        }
        if (pageUsableTime != null && pageUsableTime.longValue() >= 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(pageUsableTime.longValue() / 1000.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            appAnalyticsCreateTrackPageLoadEventBase.appendEvents("event220,event221=" + str);
        }
        appAnalyticsCreateTrackPageLoadEventBase.setPageData(pageData);
        appAnalyticsCreateTrackPageLoadEventBase.track();
    }

    @Override // com.expedia.bookings.analytics.AnalyticsLogger
    public void logImpression(@NotNull SDUIAnalytics impression) {
        Intrinsics.checkNotNullParameter(impression, "impression");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(impression.getRefId()), impression.getLink(), EventType.Impression.INSTANCE, false, null, 12, null);
    }
}
