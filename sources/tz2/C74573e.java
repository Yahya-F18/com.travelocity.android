package tz2;

import android.util.Log;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.clickstream.Event;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: TrackingProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0001\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ltz2/e;", "Ltz2/w;", "<init>", "()V", "Ltz2/v;", "getTracking", "()Ltz2/v;", "tz2/e$a", "d", "Ltz2/e$a;", "consoleLoggingTracker", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz2.e */
/* loaded from: classes2.dex */
public final class C74573e implements InterfaceC74591w {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final a consoleLoggingTracker = new a();

    /* compiled from: TrackingProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J?\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"tz2/e$a", "Ltz2/v;", "", "eventName", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, ProductTemplateFailureEventKeys.EVENT_TYPE, "", "properties", "", "trackEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tz2.e$a */
    public static final class a implements InterfaceC74590v {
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
            Log.d("SharedUI", "Tracking: event=" + eventName + ", link=" + linkName + ", props=" + properties + ", eventType=" + eventType);
        }
    }

    @Override // tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return this.consoleLoggingTracker;
    }
}
