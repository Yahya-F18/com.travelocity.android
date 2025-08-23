package cg3;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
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

/* compiled from: DiscoverTabTrackingProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ+\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0012"}, m122960d2 = {"Lcg3/a;", "Ltz2/w;", "Ltz2/v;", "tracking", "<init>", "(Ltz2/v;)V", "getTracking", "()Ltz2/v;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "", "", "d", "(Ljava/util/Map;)Ljava/util/Map;", "Ltz2/v;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cg3.a */
/* loaded from: classes6.dex */
public final class C8171a implements InterfaceC74591w {

    /* renamed from: f */
    public static final int f41955f = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* compiled from: DiscoverTabTrackingProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J?\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"cg3/a$b", "Ltz2/v;", "", "eventName", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, ProductTemplateFailureEventKeys.EVENT_TYPE, "", "properties", "", "trackEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cg3.a$b */
    public static final class b implements InterfaceC74590v {
        public b() {
        }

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
            C8171a.this.tracking.trackEvent(eventName, linkName, eventType, C8171a.this.m33506d(properties));
        }
    }

    public C8171a(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.tracking = tracking;
    }

    /* renamed from: c */
    public final void m33505c() {
        getTracking().trackEvent("App.Discover.Viewed", null, EventType.Impression.INSTANCE.getType(), C41077t.m123590j());
    }

    /* renamed from: d */
    public final Map<String, String> m33506d(Map<String, String> map) {
        Map<String, String> mapM123589B = C41077t.m123589B(map);
        mapM123589B.put(RewardsTrackingProviderFactoryKt.PAGE_IDENTITY, new C19427e().m53917x(new UISPrimeData.PageIdentity(10, "U", "App.Discover")));
        mapM123589B.put(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES);
        return mapM123589B;
    }

    @Override // tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return new b();
    }
}
