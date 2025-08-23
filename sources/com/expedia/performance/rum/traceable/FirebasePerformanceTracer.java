package com.expedia.performance.rum.traceable;

import androidx.collection.C1738a0;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.cars.utils.Extensions;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.performance.rum.traceable.FirebasePerformanceTracer;
import com.expedia.performance.rum.traceable.Traceable;
import com.expedia.performance.rum.utils.RumPerformanceTrackerConstants;
import com.expedia.performance.rum.utils.RumPerformanceTrackerWarnLoggerEvent;
import com.google.firebase.perf.metrics.Trace;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;
import po3.C60766e;
import tj0.InterfaceC72669x;

/* compiled from: FirebasePerformanceTracer.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 <2\u00020\u0001:\u0002<=B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J=\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J;\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010!\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"JK\u0010'\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\t2 \u0010&\u001a\u001c\u0012\u0004\u0012\u00020$\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010%0#0#H\u0016¢\u0006\u0004\b'\u0010(J1\u0010'\u001a\u00020\f2 \u0010&\u001a\u001c\u0012\u0004\u0012\u00020$\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010%0#0#H\u0016¢\u0006\u0004\b'\u0010)J\u001f\u0010+\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0001¢\u0006\u0004\b*\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010,R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010-R#\u00103\u001a\n .*\u0004\u0018\u00010\u00030\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R,\u00106\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u000205048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b6\u00107\u0012\u0004\b:\u0010;\u001a\u0004\b8\u00109¨\u0006>"}, m122960d2 = {"Lcom/expedia/performance/rum/traceable/FirebasePerformanceTracer;", "Lcom/expedia/performance/rum/traceable/Traceable;", "Lmr3/a;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLoggerLazy", "", "traceCacheSize", "<init>", "(Lmr3/a;I)V", "", "viewName", GrowthMobileProviderImpl.MESSAGE, "", "logWarningToSplunk", "(Ljava/lang/String;Ljava/lang/String;)V", "metricName", "getTraceName", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "viewId", "parentChildName", "", "millisSinceEpoch", "start", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "", "isError", "stop", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Z)V", "drop", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "customMetricName", "", "value", "addCustomMetric", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;)V", "", "Ltj0/x$a;", "", C20314k.a.f69536h, "addAttributes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "(Ljava/util/Map;)V", "getCacheKey$PerformanceTracker_release", "getCacheKey", "Lmr3/a;", "I", "kotlin.jvm.PlatformType", "systemEventLogger$delegate", "Lkotlin/Lazy;", "getSystemEventLogger", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Landroidx/collection/a0;", "Lcom/expedia/performance/rum/traceable/FirebasePerformanceTracer$ViewNameTrace;", "trackedScreensTrace", "Landroidx/collection/a0;", "getTrackedScreensTrace$PerformanceTracker_release", "()Landroidx/collection/a0;", "getTrackedScreensTrace$PerformanceTracker_release$annotations", "()V", "Companion", "ViewNameTrace", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class FirebasePerformanceTracer implements Traceable {

    @NotNull
    private static final String PLATFORM = "android";

    /* renamed from: systemEventLogger$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy systemEventLogger;

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> systemEventLoggerLazy;
    private final int traceCacheSize;

    @NotNull
    private final C1738a0<String, ViewNameTrace> trackedScreensTrace;

    /* compiled from: FirebasePerformanceTracer.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/performance/rum/traceable/FirebasePerformanceTracer$ViewNameTrace;", "", "viewName", "", "metricName", Extensions.KEY_TRACE, "Lcom/google/firebase/perf/metrics/Trace;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/perf/metrics/Trace;)V", "getViewName", "()Ljava/lang/String;", "getMetricName", "getTrace", "()Lcom/google/firebase/perf/metrics/Trace;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ViewNameTrace {

        @NotNull
        private final String metricName;

        @NotNull
        private final Trace trace;

        @NotNull
        private final String viewName;

        public ViewNameTrace(@NotNull String viewName, @NotNull String metricName, @NotNull Trace trace) {
            Intrinsics.checkNotNullParameter(viewName, "viewName");
            Intrinsics.checkNotNullParameter(metricName, "metricName");
            Intrinsics.checkNotNullParameter(trace, "trace");
            this.viewName = viewName;
            this.metricName = metricName;
            this.trace = trace;
        }

        public static /* synthetic */ ViewNameTrace copy$default(ViewNameTrace viewNameTrace, String str, String str2, Trace trace, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = viewNameTrace.viewName;
            }
            if ((i14 & 2) != 0) {
                str2 = viewNameTrace.metricName;
            }
            if ((i14 & 4) != 0) {
                trace = viewNameTrace.trace;
            }
            return viewNameTrace.copy(str, str2, trace);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getViewName() {
            return this.viewName;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getMetricName() {
            return this.metricName;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final Trace getTrace() {
            return this.trace;
        }

        @NotNull
        public final ViewNameTrace copy(@NotNull String viewName, @NotNull String metricName, @NotNull Trace trace) {
            Intrinsics.checkNotNullParameter(viewName, "viewName");
            Intrinsics.checkNotNullParameter(metricName, "metricName");
            Intrinsics.checkNotNullParameter(trace, "trace");
            return new ViewNameTrace(viewName, metricName, trace);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewNameTrace)) {
                return false;
            }
            ViewNameTrace viewNameTrace = (ViewNameTrace) other;
            return Intrinsics.m123810e(this.viewName, viewNameTrace.viewName) && Intrinsics.m123810e(this.metricName, viewNameTrace.metricName) && Intrinsics.m123810e(this.trace, viewNameTrace.trace);
        }

        @NotNull
        public final String getMetricName() {
            return this.metricName;
        }

        @NotNull
        public final Trace getTrace() {
            return this.trace;
        }

        @NotNull
        public final String getViewName() {
            return this.viewName;
        }

        public int hashCode() {
            return (((this.viewName.hashCode() * 31) + this.metricName.hashCode()) * 31) + this.trace.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewNameTrace(viewName=" + this.viewName + ", metricName=" + this.metricName + ", trace=" + this.trace + ")";
        }
    }

    public FirebasePerformanceTracer(@NotNull InterfaceC53109a<SystemEventLogger> systemEventLoggerLazy, final int i14) {
        Intrinsics.checkNotNullParameter(systemEventLoggerLazy, "systemEventLoggerLazy");
        this.systemEventLoggerLazy = systemEventLoggerLazy;
        this.traceCacheSize = i14;
        this.systemEventLogger = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.performance.rum.traceable.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FirebasePerformanceTracer.systemEventLogger_delegate$lambda$0(this.f54154d);
            }
        });
        this.trackedScreensTrace = new C1738a0<String, ViewNameTrace>(i14) { // from class: com.expedia.performance.rum.traceable.FirebasePerformanceTracer$trackedScreensTrace$1
            @Override // androidx.collection.C1738a0
            public void entryRemoved(boolean evicted, String key, FirebasePerformanceTracer.ViewNameTrace oldValue, FirebasePerformanceTracer.ViewNameTrace newValue) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(oldValue, "oldValue");
                if (evicted) {
                    FirebasePerformanceTracer firebasePerformanceTracer = this.this$0;
                    firebasePerformanceTracer.logWarningToSplunk(key, "[The trace: '" + firebasePerformanceTracer.getTraceName(oldValue.getViewName(), oldValue.getMetricName()) + "' has been removed without finishing");
                }
            }
        };
    }

    private final SystemEventLogger getSystemEventLogger() {
        return (SystemEventLogger) this.systemEventLogger.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTraceName(String viewName, String metricName) {
        return "android_" + viewName + "_" + metricName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logWarningToSplunk(String viewName, String message) {
        SystemEventLogger systemEventLogger = getSystemEventLogger();
        if (systemEventLogger != null) {
            SystemEventLogger.DefaultImpls.log$default(systemEventLogger, RumPerformanceTrackerWarnLoggerEvent.INSTANCE, C41077t.m123594n(TuplesKt.m122991a(RumPerformanceTrackerConstants.VIEW_NAME, viewName), TuplesKt.m122991a("Message", "[RumPerformanceTracker]: " + message)), null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SystemEventLogger systemEventLogger_delegate$lambda$0(FirebasePerformanceTracer firebasePerformanceTracer) {
        return firebasePerformanceTracer.systemEventLoggerLazy.get();
    }

    @Override // com.expedia.performance.rum.traceable.Traceable
    public void addAttributes(@NotNull String viewId, String parentChildName, @NotNull String metricName, @NotNull Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        ViewNameTrace viewNameTrace = this.trackedScreensTrace.get(getCacheKey$PerformanceTracker_release(viewId, metricName));
        if (viewNameTrace != null) {
            Map<String, ? extends Object> mapM123590j = attributes.get(InterfaceC72669x.a.f293464d);
            if (mapM123590j == null) {
                mapM123590j = C41077t.m123590j();
            }
            Map<String, ? extends Object> mapM123590j2 = attributes.get(InterfaceC72669x.a.f293465e);
            if (mapM123590j2 == null) {
                mapM123590j2 = C41077t.m123590j();
            }
            Map mapM123597q = C41077t.m123597q(mapM123590j, mapM123590j2);
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(mapM123597q.size()));
            for (Map.Entry entry : mapM123597q.entrySet()) {
                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                viewNameTrace.getTrace().putAttribute((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
    }

    @Override // com.expedia.performance.rum.traceable.Traceable
    public void addCustomMetric(@NotNull String viewId, @NotNull String metricName, @NotNull String customMetricName, @NotNull Number value) {
        Trace trace;
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        Intrinsics.checkNotNullParameter(customMetricName, "customMetricName");
        Intrinsics.checkNotNullParameter(value, "value");
        ViewNameTrace viewNameTrace = this.trackedScreensTrace.get(getCacheKey$PerformanceTracker_release(viewId, metricName));
        if (viewNameTrace == null || (trace = viewNameTrace.getTrace()) == null) {
            return;
        }
        trace.putMetric(customMetricName, value.longValue());
    }

    @Override // com.expedia.performance.rum.traceable.Traceable
    public void drop(@NotNull String viewId, String parentChildName, @NotNull String metricName) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        this.trackedScreensTrace.remove(getCacheKey$PerformanceTracker_release(viewId, metricName));
    }

    @Override // com.expedia.performance.rum.traceable.Traceable
    public void extendParentSpanTimeout(@NotNull String str) {
        Traceable.DefaultImpls.extendParentSpanTimeout(this, str);
    }

    @NotNull
    public final String getCacheKey$PerformanceTracker_release(@NotNull String viewId, @NotNull String metricName) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        return viewId + FlightsConstants.MINUS_OPERATOR + metricName;
    }

    @NotNull
    public final C1738a0<String, ViewNameTrace> getTrackedScreensTrace$PerformanceTracker_release() {
        return this.trackedScreensTrace;
    }

    @Override // com.expedia.performance.rum.traceable.Traceable
    public void start(@NotNull String viewId, String parentChildName, String viewName, @NotNull String metricName, Long millisSinceEpoch) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        if (viewName == null) {
            return;
        }
        synchronized (this.trackedScreensTrace) {
            try {
                ViewNameTrace viewNameTraceRemove = this.trackedScreensTrace.remove(getCacheKey$PerformanceTracker_release(viewId, metricName));
                if (viewNameTraceRemove != null) {
                    logWarningToSplunk(viewId, "The trace: '" + getTraceName(viewNameTraceRemove.getViewName(), viewNameTraceRemove.getMetricName()) + "' has been removed without finishing");
                }
                C1738a0<String, ViewNameTrace> c1738a0 = this.trackedScreensTrace;
                String cacheKey$PerformanceTracker_release = getCacheKey$PerformanceTracker_release(viewId, metricName);
                Trace traceM189712g = C60766e.m189712g(getTraceName(viewName, metricName));
                Intrinsics.checkNotNullExpressionValue(traceM189712g, "startTrace(...)");
                c1738a0.put(cacheKey$PerformanceTracker_release, new ViewNameTrace(viewName, metricName, traceM189712g));
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.expedia.performance.rum.traceable.Traceable
    public void stop(@NotNull String viewId, String parentChildName, @NotNull String metricName, Long millisSinceEpoch, boolean isError) {
        Trace trace;
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        ViewNameTrace viewNameTraceRemove = this.trackedScreensTrace.remove(getCacheKey$PerformanceTracker_release(viewId, metricName));
        if (viewNameTraceRemove != null && (trace = viewNameTraceRemove.getTrace()) != null) {
            trace.stop();
            return;
        }
        logWarningToSplunk(viewId, "The trace: '" + viewId + " " + metricName + "' has not been started");
    }

    public /* synthetic */ FirebasePerformanceTracer(InterfaceC53109a interfaceC53109a, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC53109a, (i15 & 2) != 0 ? 100 : i14);
    }

    @Override // com.expedia.performance.rum.traceable.Traceable
    public void addAttributes(@NotNull Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        for (Map.Entry<String, ViewNameTrace> entry : this.trackedScreensTrace.snapshot().entrySet()) {
            Map<String, ? extends Object> mapM123590j = attributes.get(InterfaceC72669x.a.f293464d);
            if (mapM123590j == null) {
                mapM123590j = C41077t.m123590j();
            }
            Map<String, ? extends Object> mapM123590j2 = attributes.get(InterfaceC72669x.a.f293465e);
            if (mapM123590j2 == null) {
                mapM123590j2 = C41077t.m123590j();
            }
            Map mapM123597q = C41077t.m123597q(mapM123590j, mapM123590j2);
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(mapM123597q.size()));
            for (Map.Entry entry2 : mapM123597q.entrySet()) {
                linkedHashMap.put(entry2.getKey(), String.valueOf(entry2.getValue()));
            }
            for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                entry.getValue().getTrace().putAttribute((String) entry3.getKey(), (String) entry3.getValue());
            }
        }
    }

    public static /* synthetic */ void getTrackedScreensTrace$PerformanceTracker_release$annotations() {
    }
}
