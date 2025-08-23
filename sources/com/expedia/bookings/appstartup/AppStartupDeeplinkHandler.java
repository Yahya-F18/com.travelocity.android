package com.expedia.bookings.appstartup;

import com.expedia.analytics.tracking.trace.BexTrace;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.platformfeatures.startup.AppStartupConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppStartupDeeplinkHandler.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u001a\u0010\u000b\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rJ\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/appstartup/AppStartupDeeplinkHandler;", "Lcom/expedia/analytics/tracking/trace/BexTrace;", "traceProvider", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "<init>", "(Lcom/expedia/analytics/tracking/trace/BexTraceProvider;)V", "appStartupDeeplinkEndedTrace", "appStartupDeeplinkFailureTrace", "start", "", "stop", "logFailureDeeplink", "failureData", "", "", "addAttribute", Element.JSON_PROPERTY_KEY, "value", "reset", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class AppStartupDeeplinkHandler implements BexTrace {
    public static final int $stable = 8;
    private BexTrace appStartupDeeplinkEndedTrace;
    private BexTrace appStartupDeeplinkFailureTrace;

    @NotNull
    private final BexTraceProvider traceProvider;

    public AppStartupDeeplinkHandler(@NotNull BexTraceProvider traceProvider) {
        Intrinsics.checkNotNullParameter(traceProvider, "traceProvider");
        this.traceProvider = traceProvider;
    }

    private final void reset() {
        this.appStartupDeeplinkFailureTrace = null;
        this.appStartupDeeplinkEndedTrace = null;
    }

    @Override // com.expedia.analytics.tracking.trace.BexTrace
    public void addAttribute(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        BexTrace bexTrace = this.appStartupDeeplinkFailureTrace;
        if (bexTrace != null) {
            bexTrace.addAttribute(key, value);
        }
    }

    public final void logFailureDeeplink(@NotNull Map<String, String> failureData) {
        Intrinsics.checkNotNullParameter(failureData, "failureData");
        Iterator<T> it = failureData.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            addAttribute((String) entry.getKey(), (String) entry.getValue());
        }
        BexTrace bexTrace = this.appStartupDeeplinkFailureTrace;
        if (bexTrace != null) {
            bexTrace.stop();
        }
        reset();
    }

    @Override // com.expedia.analytics.tracking.trace.BexTrace
    public void start() {
        BexTrace bexTraceNewTrace = this.traceProvider.newTrace(AppStartupConstants.DEEPLINK_METRIC_NAME, AppStartupConstants.TRACE_DEEPLINK_STARTED);
        bexTraceNewTrace.start();
        try {
            Unit unit = Unit.f159932a;
            bexTraceNewTrace.stop();
            this.appStartupDeeplinkEndedTrace = this.traceProvider.newTrace(AppStartupConstants.DEEPLINK_METRIC_NAME, AppStartupConstants.TRACE_DEEPLINK_ENDED);
            this.appStartupDeeplinkFailureTrace = this.traceProvider.newTrace(AppStartupConstants.DEEPLINK_METRIC_NAME, AppStartupConstants.TRACE_DEEPLINK_FAILURE);
            BexTrace bexTrace = this.appStartupDeeplinkEndedTrace;
            if (bexTrace != null) {
                bexTrace.start();
            }
            BexTrace bexTrace2 = this.appStartupDeeplinkFailureTrace;
            if (bexTrace2 != null) {
                bexTrace2.start();
            }
        } catch (Throwable th4) {
            bexTraceNewTrace.stop();
            throw th4;
        }
    }

    @Override // com.expedia.analytics.tracking.trace.BexTrace
    public void stop() {
        BexTrace bexTrace = this.appStartupDeeplinkEndedTrace;
        if (bexTrace != null) {
            bexTrace.stop();
        }
        reset();
    }
}
