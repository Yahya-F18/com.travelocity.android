package tz2;

import android.util.Log;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.clickstream.Event;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TrackingProvider.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JE\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0017¢\u0006\u0004\b\t\u0010\u000fJ#\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00102\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ltz2/v;", "", "", "eventName", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, ProductTemplateFailureEventKeys.EVENT_TYPE, "", "properties", "", "trackEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/eg/clickstream/schema_v5/Event;", "event", "pageProductLine", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "(Lcom/eg/clickstream/schema_v5/Event;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/eg/clickstream/Event;", "track", "(Lcom/eg/clickstream/Event;Ljava/lang/String;)V", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz2.v */
/* loaded from: classes2.dex */
public interface InterfaceC74590v {

    /* compiled from: TrackingProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tz2.v$a */
    public static final class a {
        /* renamed from: a */
        public static void m234667a(@NotNull InterfaceC74590v interfaceC74590v, @NotNull Event event, String str) {
            Intrinsics.checkNotNullParameter(event, "event");
            Log.d("SharedUI", "Tracking: event=" + event + ", serverPayload=" + str);
        }

        /* renamed from: b */
        public static /* synthetic */ void m234668b(InterfaceC74590v interfaceC74590v, Event event, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: track");
            }
            if ((i14 & 2) != 0) {
                str = null;
            }
            interfaceC74590v.track(event, str);
        }

        @Deprecated
        /* renamed from: c */
        public static void m234669c(@NotNull InterfaceC74590v interfaceC74590v, @NotNull com.p063eg.clickstream.schema_v5.Event event, String str, String str2) {
            Intrinsics.checkNotNullParameter(event, "event");
            Log.d("SharedUI", "Tracking: event=" + event + ", pageProductLine=" + str);
        }

        /* renamed from: d */
        public static void m234670d(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String eventName, String str, String str2, @NotNull Map<String, String> properties) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(properties, "properties");
            Log.d("SharedUI", "Tracking: event=" + eventName + ", link=" + str + ", props=" + properties + ", eventType=" + str2);
        }

        /* renamed from: e */
        public static /* synthetic */ void m234671e(InterfaceC74590v interfaceC74590v, com.p063eg.clickstream.schema_v5.Event event, String str, String str2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackEvent");
            }
            if ((i14 & 2) != 0) {
                str = null;
            }
            if ((i14 & 4) != 0) {
                str2 = null;
            }
            interfaceC74590v.trackEvent(event, str, str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: f */
        public static /* synthetic */ void m234672f(InterfaceC74590v interfaceC74590v, String str, String str2, String str3, Map map, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackEvent");
            }
            if ((i14 & 2) != 0) {
                str2 = null;
            }
            if ((i14 & 4) != 0) {
                str3 = null;
            }
            if ((i14 & 8) != 0) {
                map = C41077t.m123590j();
            }
            interfaceC74590v.trackEvent(str, str2, str3, map);
        }
    }

    void track(@NotNull Event event, String serverPayload);

    @Deprecated
    void trackEvent(@NotNull com.p063eg.clickstream.schema_v5.Event event, String pageProductLine, String serverPayload);

    void trackEvent(@NotNull String eventName, String linkName, String eventType, @NotNull Map<String, String> properties);
}
