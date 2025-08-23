package com.expedia.bookings.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.androidcommon.tracking.TravelShopTracking;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.p063eg.clickstream.Event;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: TravelShopTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\"\u0010\u000f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/tracking/TravelShopTrackingImpl;", "Lcom/expedia/bookings/androidcommon/tracking/TravelShopTracking;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;)V", "Ltz2/v;", "getTracking", "()Ltz2/v;", "", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "getEvenType", "(Ljava/lang/String;)Lcom/expedia/analytics/tracking/uisPrime/EventType;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "tracker", "Ltz2/v;", "getTracker", "setTracker", "(Ltz2/v;)V", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TravelShopTrackingImpl implements TravelShopTracking {
    private static final int FUNNEL_LOCATION = 10;

    @NotNull
    private static final String LINE_OF_BUSINESS = "U";

    @NotNull
    private static final String PAGE_IDENTITY_LAUNCH_SCREEN = "App.LaunchScreen";

    @NotNull
    private InterfaceC74590v tracker;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;
    public static final int $stable = 8;

    public TravelShopTrackingImpl(@NotNull UISPrimeTracking uisPrimeTracking) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        this.uisPrimeTracking = uisPrimeTracking;
        this.tracker = new InterfaceC74590v() { // from class: com.expedia.bookings.tracking.TravelShopTrackingImpl$tracker$1
            @Override // tz2.InterfaceC74590v
            public void track(Event event, String str) {
                InterfaceC74590v.a.m234667a(this, event, str);
            }

            @Override // tz2.InterfaceC74590v
            @Deprecated
            public void trackEvent(com.p063eg.clickstream.schema_v5.Event event, String str, String str2) {
                InterfaceC74590v.a.m234669c(this, event, str, str2);
            }

            @Override // tz2.InterfaceC74590v
            public void trackEvent(String eventName, String linkName, String eventType, Map<String, String> properties) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(properties, "properties");
                UISPrimeData.PageIdentity pageIdentity = new UISPrimeData.PageIdentity(10, "U", "App.LaunchScreen");
                UISPrimeData.ParentView parentView = new UISPrimeData.ParentView(linkName == null ? "" : linkName, eventName);
                UISPrimeTracking uISPrimeTracking = this.this$0.uisPrimeTracking;
                if (linkName == null) {
                    linkName = "";
                }
                List<Pair<String, String>> listM123518e = C41062e.m123518e(new Pair(eventName, linkName));
                TravelShopTrackingImpl travelShopTrackingImpl = this.this$0;
                if (eventType == null) {
                    eventType = "";
                }
                uISPrimeTracking.trackReferrer(listM123518e, pageIdentity, parentView, travelShopTrackingImpl.getEvenType(eventType));
            }
        };
    }

    @NotNull
    public final EventType getEvenType(@NotNull String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return EventType.INSTANCE.fromString(eventType);
    }

    @NotNull
    public final InterfaceC74590v getTracker() {
        return this.tracker;
    }

    @Override // com.expedia.bookings.androidcommon.tracking.TravelShopTracking, tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return this.tracker;
    }

    public final void setTracker(@NotNull InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<set-?>");
        this.tracker = interfaceC74590v;
    }
}
