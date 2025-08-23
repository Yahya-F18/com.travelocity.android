package vf3;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.google.gson.C19427e;
import com.p063eg.clickstream.Event;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: ChangeYourFlightTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0005*\u0001\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lvf3/b;", "Lvf3/a;", "Ltz2/v;", "bexTracking", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "<init>", "(Ltz2/v;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;)V", "getTracking", "()Ltz2/v;", "d", "Ltz2/v;", "e", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "vf3/b$a", PhoneLaunchActivity.TAG, "Lvf3/b$a;", "tracking", "change-your-flight_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vf3.b */
/* loaded from: classes6.dex */
public final class C77760b extends AbstractC77759a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v bexTracking;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final UISPrimeData.PageIdentity pageIdentity;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final a tracking;

    /* compiled from: ChangeYourFlightTrackingImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J?\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"vf3/b$a", "Ltz2/v;", "", "eventName", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, ProductTemplateFailureEventKeys.EVENT_TYPE, "", "properties", "", "trackEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "change-your-flight_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vf3.b$a */
    public static final class a implements InterfaceC74590v {
        public a() {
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
            Map<String, String> mapM123598r = C41077t.m123598r(properties, new Pair(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES));
            String strM53917x = new C19427e().m53917x(C77760b.this.pageIdentity);
            if (strM53917x != null && strM53917x.length() != 0) {
                mapM123598r = C41077t.m123598r(mapM123598r, new Pair(RewardsTrackingProviderFactoryKt.PAGE_IDENTITY, strM53917x));
            }
            C77760b.this.bexTracking.trackEvent(eventName, linkName, eventType, mapM123598r);
        }
    }

    public C77760b(@NotNull InterfaceC74590v bexTracking, @NotNull UISPrimeData.PageIdentity pageIdentity) {
        Intrinsics.checkNotNullParameter(bexTracking, "bexTracking");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        this.bexTracking = bexTracking;
        this.pageIdentity = pageIdentity;
        this.tracking = new a();
    }

    @Override // tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return this.tracking;
    }
}
