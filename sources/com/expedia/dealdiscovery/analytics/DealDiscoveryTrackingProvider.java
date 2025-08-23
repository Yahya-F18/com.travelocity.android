package com.expedia.dealdiscovery.analytics;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.google.gson.C19427e;
import com.p063eg.clickstream.Event;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: DealDiscoveryTrackingProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/dealdiscovery/analytics/DealDiscoveryTrackingProvider;", "Ltz2/w;", "Ltz2/v;", "tracking", "<init>", "(Ltz2/v;)V", "", "", "setPageIdentity", "(Ljava/util/Map;)Ljava/util/Map;", "getTracking", "()Ltz2/v;", "Ltz2/v;", "Companion", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DealDiscoveryTrackingProvider implements InterfaceC74591w {

    @NotNull
    public static final String CLICKSTREAM_PAGE_NAME = "Deal Search Results";
    private static final int FUNNEL_LOCATION = 10;

    @NotNull
    private static final String LINE_OF_BUSINESS = "F";

    @NotNull
    private static final String PAGE_IDENTIFIER = "App.FlightsDeal.SearchResults";

    @NotNull
    private final InterfaceC74590v tracking;
    public static final int $stable = 8;

    public DealDiscoveryTrackingProvider(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.tracking = tracking;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> setPageIdentity(Map<String, String> map) {
        Map<String, String> mapM123589B = C41077t.m123589B(map);
        mapM123589B.put(RewardsTrackingProviderFactoryKt.PAGE_IDENTITY, new C19427e().m53917x(new UISPrimeData.PageIdentity(10, "F", PAGE_IDENTIFIER)));
        mapM123589B.put(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES);
        return mapM123589B;
    }

    @Override // tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return new InterfaceC74590v() { // from class: com.expedia.dealdiscovery.analytics.DealDiscoveryTrackingProvider.getTracking.1
            @Override // tz2.InterfaceC74590v
            public void track(Event event, String serverPayload) {
                Intrinsics.checkNotNullParameter(event, "event");
                DealDiscoveryTrackingProvider.this.tracking.track(event, serverPayload);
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
                DealDiscoveryTrackingProvider.this.tracking.trackEvent(eventName, linkName, eventType, DealDiscoveryTrackingProvider.this.setPageIdentity(properties));
            }
        };
    }
}
