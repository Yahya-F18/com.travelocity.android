package com.expedia.bookings.sharedui;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.sdui.triplist.TripsActionHandlerImpl;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.google.gson.C19427e;
import com.google.gson.C19435m;
import com.google.gson.C19436n;
import com.p063eg.clickstream.Event;
import com.p063eg.clickstream.Tracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: BEXTrackingProvider.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001-B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ?\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u00142\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017*\b\u0012\u0004\u0012\u00020\u00180\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ9\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017*\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u0004\u0018\u00010\u0018*\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J?\u0010!\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\rH\u0016¢\u0006\u0004\b!\u0010\u0011J-\u0010!\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\n\b\u0001\u0010$\u001a\u0004\u0018\u00010\t2\b\u0010%\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b!\u0010&J!\u0010(\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020'2\b\u0010%\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b(\u0010)J3\u0010*\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0004\b*\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010,¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/sharedui/BEXTracking;", "Ltz2/v;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "Lcom/eg/clickstream/Tracker;", "clickstreamTracker", "Lcom/google/gson/e;", "gson", "<init>", "(Lcom/eg/clickstream/Tracker;Lcom/google/gson/e;)V", "", "eventName", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, ProductTemplateFailureEventKeys.EVENT_TYPE, "", "properties", "", "trackUisPrime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "trackAllRoomsUpsell", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "trackUisPrimeMicroMessages", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/analytics/tracking/uisPrime/EventType;Ljava/util/Map;)V", "", "Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", "pageIdentityString", "addPageIdentity", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "addReferrerMessageIfNotNull", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/analytics/tracking/uisPrime/EventType;)Ljava/util/List;", "", "toAnalyticsMicroMessage", "(Ljava/util/Map$Entry;)Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", "trackEvent", "Lcom/eg/clickstream/schema_v5/Event;", "event", "pageProductLine", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "(Lcom/eg/clickstream/schema_v5/Event;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/eg/clickstream/Event;", "track", "(Lcom/eg/clickstream/Event;Ljava/lang/String;)V", "trackUisPrimeRecommendations", "Lcom/eg/clickstream/Tracker;", "Lcom/google/gson/e;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class BEXTracking extends OmnitureTracking implements InterfaceC74590v {

    @NotNull
    private static final String EVENTS = "&&events";

    @NotNull
    private static final String PAGE_IDENTITY = "&&pageIdentity";

    @NotNull
    private final Tracker clickstreamTracker;

    @NotNull
    private final C19427e gson;
    public static final int $stable = 8;

    public BEXTracking(@NotNull Tracker clickstreamTracker, @NotNull C19427e gson) {
        Intrinsics.checkNotNullParameter(clickstreamTracker, "clickstreamTracker");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.clickstreamTracker = clickstreamTracker;
        this.gson = gson;
    }

    private final List<AnalyticsMicroMessage> addPageIdentity(List<AnalyticsMicroMessage> list, String str) {
        UISPrimeData.PageIdentity pageIdentity = null;
        if (BoolExtensionsKt.orFalse(str != null ? Boolean.valueOf(!StringsKt.m130339n0(str)) : null)) {
            try {
                pageIdentity = (UISPrimeData.PageIdentity) this.gson.m53906l(str, UISPrimeData.PageIdentity.class);
            } catch (Exception unused) {
            }
            if (pageIdentity != null) {
                list.add(new AnalyticsMicroMessage(pageIdentity.getSchemaName(), pageIdentity));
            }
        }
        return list;
    }

    private final List<AnalyticsMicroMessage> addReferrerMessageIfNotNull(List<AnalyticsMicroMessage> list, String str, String str2, EventType eventType) {
        AnalyticsMicroMessage analyticsMicroMessage;
        if (StringsKt.m130339n0(str)) {
            analyticsMicroMessage = null;
        } else {
            UISPrimeData.UISPrimeReferrer uISPrimeReferrer = new UISPrimeData.UISPrimeReferrer(str, str2, eventType.getType());
            analyticsMicroMessage = new AnalyticsMicroMessage(uISPrimeReferrer.getSchemaName(), uISPrimeReferrer);
        }
        if (analyticsMicroMessage != null) {
            list.add(analyticsMicroMessage);
        }
        return list;
    }

    private final AnalyticsMicroMessage toAnalyticsMicroMessage(Map.Entry<String, String> entry) {
        try {
            String key = entry.getKey();
            C19435m c19435mM53956k = C19436n.m53978d(entry.getValue()).m53956k();
            Intrinsics.checkNotNullExpressionValue(c19435mM53956k, "getAsJsonObject(...)");
            return new AnalyticsMicroMessage(key, c19435mM53956k);
        } catch (Exception unused) {
            return null;
        }
    }

    private final void trackAllRoomsUpsell(String eventName, String linkName, Map<String, String> properties) {
        Long lQ;
        Long lQ2;
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent(eventName);
        ArrayList arrayList = new ArrayList();
        UISPrimeData.UISPrimeReferrer uISPrimeReferrer = new UISPrimeData.UISPrimeReferrer(eventName, linkName, "click");
        arrayList.add(new AnalyticsMicroMessage(uISPrimeReferrer.getSchemaName(), uISPrimeReferrer));
        String str = properties.get("HOTEL_ID");
        String str2 = properties.get("ROOM_TYPE_CODE");
        String str3 = properties.get("RATE_PLAN_CODE");
        String str4 = properties.get("RATE_UPSELL");
        String str5 = properties.get("ADDITIONAL_AMOUNT");
        String str6 = properties.get("ROOM_UPSELL");
        String str7 = properties.get("RATE_UPGRADE_ELIGIBLE");
        String str8 = properties.get("ROOM_UPGRADE_ELIGIBLE");
        long jLongValue = (str == null || (lQ2 = StringsKt.m130275q(str)) == null) ? 0L : lQ2.longValue();
        UISPrimeData.UISPrimePropertyUpsell uISPrimePropertyUpsell = new UISPrimeData.UISPrimePropertyUpsell(BoolExtensionsKt.orFalse(str6 != null ? Boolean.valueOf(StringsKt.m130348r1(str6)) : null), (str5 == null || (lQ = StringsKt.m130275q(str5)) == null) ? 0L : lQ.longValue(), BoolExtensionsKt.orFalse(Boolean.valueOf(Boolean.parseBoolean(str8))));
        if (str3 == null) {
            str3 = "";
        }
        UISPrimeData.UISPrimeUpsellAllRooms uISPrimeUpsellAllRooms = new UISPrimeData.UISPrimeUpsellAllRooms(jLongValue, C41062e.m123518e(new UISPrimeData.UISPrimeUpsellRoom(str2, uISPrimePropertyUpsell, C41062e.m123518e(new UISPrimeData.UISPrimeUpsellRatePlan(str3, new UISPrimeData.UISPrimeUpsell(BoolExtensionsKt.orFalse(str4 != null ? Boolean.valueOf(StringsKt.m130348r1(str4)) : null), 0L, BoolExtensionsKt.orFalse(Boolean.valueOf(Boolean.parseBoolean(str7)))))))));
        arrayList.add(new AnalyticsMicroMessage(uISPrimeUpsellAllRooms.getSchemaName(), uISPrimeUpsellAllRooms));
        appAnalyticsCreateTrackLinkEvent.trackCustomMicroMessages(arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        if (r1.equals("analytics.social_share_action_bottom_sheet") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0087, code lost:
    
        if (r1.equals("analytics.login_banner_tracking") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
    
        r9 = new java.util.LinkedHashMap();
        r10 = r12.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009e, code lost:
    
        if (r10.hasNext() == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a0, code lost:
    
        r3 = r10.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ae, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.m123810e(r3.getKey(), "&&events") != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b8, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.m123810e(r3.getKey(), "&&pageIdentity") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00bb, code lost:
    
        r9.put(r3.getKey(), r3.getValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c7, code lost:
    
        r10 = new java.util.ArrayList();
        r9 = r9.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d8, code lost:
    
        if (r9.hasNext() == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00da, code lost:
    
        r11 = toAnalyticsMicroMessage((java.util.Map.Entry) r9.next());
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e4, code lost:
    
        if (r11 == null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e6, code lost:
    
        r10.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ea, code lost:
    
        r0.trackLink(r1, r2, true, addPageIdentity(kotlin.collections.CollectionsKt.m123358t1(r10), r12.get("&&pageIdentity")));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void trackUisPrime(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.util.Map<java.lang.String, java.lang.String> r12) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sharedui.BEXTracking.trackUisPrime(java.lang.String, java.lang.String, java.lang.String, java.util.Map):void");
    }

    private final void trackUisPrimeMicroMessages(String eventName, String linkName, EventType eventType, Map<String, String> properties) {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = !StringsKt.m130339n0(eventName) ? OmnitureTracking.createTrackLinkEvent(eventName) : OmnitureTracking.getFreshTrackingObject();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : properties.entrySet()) {
            if (!Intrinsics.m123810e(entry.getKey(), "&&events") && !Intrinsics.m123810e(entry.getKey(), "&&pageIdentity")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            AnalyticsMicroMessage analyticsMicroMessage = toAnalyticsMicroMessage((Map.Entry) it.next());
            if (analyticsMicroMessage != null) {
                arrayList.add(analyticsMicroMessage);
            }
        }
        appAnalyticsCreateTrackLinkEvent.trackCustomMicroMessages(addPageIdentity(addReferrerMessageIfNotNull(CollectionsKt.m123358t1(arrayList), eventName, linkName, eventType), properties.get("&&pageIdentity")));
    }

    @Override // tz2.InterfaceC74590v
    public void track(@NotNull Event event, String serverPayload) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.clickstreamTracker.track(event, serverPayload);
    }

    @Override // tz2.InterfaceC74590v
    public void trackEvent(@NotNull String eventName, String linkName, String eventType, @NotNull Map<String, String> properties) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(properties, "properties");
        trackUisPrime(eventName, linkName, eventType, properties);
    }

    public final void trackUisPrimeRecommendations(@NotNull String eventName, String linkName, @NotNull Map<String, String> properties) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(properties, "properties");
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent(eventName);
        ArrayList arrayList = new ArrayList();
        UISPrimeData.UISPrimeReferrer uISPrimeReferrer = new UISPrimeData.UISPrimeReferrer(eventName, linkName, "click");
        arrayList.add(new AnalyticsMicroMessage(uISPrimeReferrer.getSchemaName(), uISPrimeReferrer));
        String str = properties.get("eg_recommendation_response_id");
        String str2 = str == null ? "" : str;
        String str3 = properties.get("recommendation_position");
        Integer numValueOf = str3 != null ? Integer.valueOf(Integer.parseInt(str3)) : null;
        String str4 = properties.get("recommendation_id");
        UISPrimeData.UISPrimeAllRecommendations uISPrimeAllRecommendations = new UISPrimeData.UISPrimeAllRecommendations("Interaction", TripsActionHandlerImpl.RECOMMENDATIONS_MODULE_SELECTED, str2, null, null, null, C41062e.m123518e(new UISPrimeData.UISPrimeRecommendation(numValueOf, str4 != null ? str4 : "", null)));
        arrayList.add(new AnalyticsMicroMessage(uISPrimeAllRecommendations.getSchemaName(), uISPrimeAllRecommendations));
        appAnalyticsCreateTrackLinkEvent.trackCustomMicroMessages(arrayList);
    }

    @Override // tz2.InterfaceC74590v
    @Deprecated
    public void trackEvent(@NotNull com.p063eg.clickstream.schema_v5.Event event, String pageProductLine, String serverPayload) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.clickstreamTracker.track(event, ClickstreamConstants.INSTANCE.getPageProductLineV5(pageProductLine), serverPayload);
    }
}
