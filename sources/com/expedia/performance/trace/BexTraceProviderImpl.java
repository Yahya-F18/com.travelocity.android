package com.expedia.performance.trace;

import com.expedia.analytics.tracking.trace.BexTrace;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.androidcommon.BexSystemClock;
import com.expedia.bookings.services.telemetry.ExternalTelemetryService;
import com.expedia.performance.PerfConfigResolver;
import com.google.firebase.perf.metrics.Trace;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import po3.C60766e;

/* compiled from: BexTraceProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\u0003\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/performance/trace/BexTraceProviderImpl;", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "Lpo3/e;", "fbPerformance", "Lcom/expedia/bookings/services/telemetry/ExternalTelemetryService;", "telemetryService", "Lcom/expedia/performance/trace/BexTraceMetadata;", "bexTraceMetadata", "Lcom/expedia/bookings/androidcommon/BexSystemClock;", "clock", "Lcom/expedia/performance/PerfConfigResolver;", "configResolver", "<init>", "(Lpo3/e;Lcom/expedia/bookings/services/telemetry/ExternalTelemetryService;Lcom/expedia/performance/trace/BexTraceMetadata;Lcom/expedia/bookings/androidcommon/BexSystemClock;Lcom/expedia/performance/PerfConfigResolver;)V", "", "metricName", "traceName", "Lcom/expedia/analytics/tracking/trace/BexTrace;", "newTrace", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/analytics/tracking/trace/BexTrace;", "newTraceIfNotExists", "Lpo3/e;", "Lcom/expedia/bookings/services/telemetry/ExternalTelemetryService;", "Lcom/expedia/performance/trace/BexTraceMetadata;", "Lcom/expedia/bookings/androidcommon/BexSystemClock;", "Lcom/expedia/performance/PerfConfigResolver;", "", "existingTraces", "Ljava/util/Set;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class BexTraceProviderImpl implements BexTraceProvider {

    @NotNull
    private final BexTraceMetadata bexTraceMetadata;

    @NotNull
    private final BexSystemClock clock;

    @NotNull
    private final PerfConfigResolver configResolver;

    @NotNull
    private final Set<String> existingTraces;

    @NotNull
    private final C60766e fbPerformance;

    @NotNull
    private final ExternalTelemetryService telemetryService;

    public BexTraceProviderImpl(@NotNull C60766e fbPerformance, @NotNull ExternalTelemetryService telemetryService, @NotNull BexTraceMetadata bexTraceMetadata, @NotNull BexSystemClock clock, @NotNull PerfConfigResolver configResolver) {
        Intrinsics.checkNotNullParameter(fbPerformance, "fbPerformance");
        Intrinsics.checkNotNullParameter(telemetryService, "telemetryService");
        Intrinsics.checkNotNullParameter(bexTraceMetadata, "bexTraceMetadata");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(configResolver, "configResolver");
        this.fbPerformance = fbPerformance;
        this.telemetryService = telemetryService;
        this.bexTraceMetadata = bexTraceMetadata;
        this.clock = clock;
        this.configResolver = configResolver;
        this.existingTraces = new LinkedHashSet();
    }

    @Override // com.expedia.analytics.tracking.trace.BexTraceProvider
    @NotNull
    public BexTrace newTrace(@NotNull String metricName, @NotNull String traceName) {
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        Trace traceM189716f = this.fbPerformance.m189716f(traceName);
        Intrinsics.checkNotNullExpressionValue(traceM189716f, "newTrace(...)");
        return new BexTraceImpl(metricName, traceName, traceM189716f, this.telemetryService, this.bexTraceMetadata, this.clock, this.configResolver);
    }

    @Override // com.expedia.analytics.tracking.trace.BexTraceProvider
    public BexTrace newTraceIfNotExists(@NotNull String metricName, @NotNull String traceName) {
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        if (this.existingTraces.contains(traceName)) {
            return null;
        }
        this.existingTraces.add(traceName);
        return newTrace(metricName, traceName);
    }
}
