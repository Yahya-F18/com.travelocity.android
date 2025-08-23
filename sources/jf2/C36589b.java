package jf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.clickstream.Event;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: HotelDetailsTrackingProvider.kt */
@Metadata(m122959d1 = {"\u0000#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\b\u0005*\u0001\u0010\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Ljf2/b;", "Ltz2/w;", "defaultTrackingProvider", "<init>", "(Ltz2/w;)V", "Ltz2/v;", "getTracking", "()Ltz2/v;", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "d", "Ltz2/w;", "b", "()Ltz2/w;", "jf2/b$a", "e", "Ljf2/b$a;", "hotelDetailsTracker", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jf2.b */
/* loaded from: classes19.dex */
public final class C36589b implements InterfaceC74591w {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74591w defaultTrackingProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final a hotelDetailsTracker;

    /* compiled from: HotelDetailsTrackingProvider.kt */
    @Metadata(m122959d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J?\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"jf2/b$a", "Ljf2/a;", "", "eventName", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, ProductTemplateFailureEventKeys.EVENT_TYPE, "", "properties", "", "trackEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/eg/clickstream/Event;", "event", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "track", "(Lcom/eg/clickstream/Event;Ljava/lang/String;)V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jf2.b$a */
    public static final class a extends AbstractC36588a {
        public a() {
        }

        @Override // jf2.AbstractC36588a, tz2.InterfaceC74590v
        public void track(Event event, String serverPayload) {
            Intrinsics.checkNotNullParameter(event, "event");
            C36589b.this.getDefaultTrackingProvider().getTracking().track(event, serverPayload);
        }

        @Override // jf2.AbstractC36588a, tz2.InterfaceC74590v
        public void trackEvent(String eventName, String linkName, String eventType, Map<String, String> properties) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(properties, "properties");
            C36589b.this.getDefaultTrackingProvider().getTracking().trackEvent(C36589b.this.m109272c(eventName), linkName, eventType, new HashMap(properties));
        }
    }

    public C36589b(@NotNull InterfaceC74591w defaultTrackingProvider) {
        Intrinsics.checkNotNullParameter(defaultTrackingProvider, "defaultTrackingProvider");
        this.defaultTrackingProvider = defaultTrackingProvider;
        this.hotelDetailsTracker = new a();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InterfaceC74591w getDefaultTrackingProvider() {
        return this.defaultTrackingProvider;
    }

    /* renamed from: c */
    public final String m109272c(String referrerId) {
        if (!C41405k.m130413P(referrerId, TypeaheadConstants.DOT_VALUE, false, 2, null)) {
            return referrerId;
        }
        return "HOT.HIS" + referrerId;
    }

    @Override // tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return this.hotelDetailsTracker;
    }
}
