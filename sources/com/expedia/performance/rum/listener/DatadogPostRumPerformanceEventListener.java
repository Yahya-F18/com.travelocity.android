package com.expedia.performance.rum.listener;

import androidx.collection.C1738a0;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.performance.rum.listener.RumPerformanceEventListener;
import com.expedia.performance.rum.providers.DatadogRumTraceProvider;
import com.expedia.performance.rum.providers.DefaultDatadogRumTraceProvider;
import com.expedia.performance.rum.traceable.Traceable;
import com.expedia.performance.rum.utils.RumPerformanceTrackerWarnLoggerEvent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.C41404j;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;
import tj0.FeatureFlagsEvaluated;
import tj0.InterfaceC72669x;
import tj0.ViewStop;
import tj0.ViewUnload;
import zg0.C87222a;

/* compiled from: DatadogPostRumPerformanceEventListener.kt */
@Metadata(m122959d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001)\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR#\u0010$\u001a\n \u001f*\u0004\u0018\u00010\n0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R#\u0010(\u001a\n \u001f*\u0004\u0018\u00010\b0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R4\u00100\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020.0-\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000e0/0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, m122960d2 = {"Lcom/expedia/performance/rum/listener/DatadogPostRumPerformanceEventListener;", "Lcom/expedia/performance/rum/listener/RumPerformanceEventListener;", "Lcom/expedia/performance/rum/providers/DatadogRumTraceProvider;", "datadogRumTraceProvider", "", "Lcom/expedia/performance/rum/traceable/Traceable;", "tracers", "Lmr3/a;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLoggerLazy", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluatorLazy", "<init>", "(Lcom/expedia/performance/rum/providers/DatadogRumTraceProvider;Ljava/util/List;Lmr3/a;Lmr3/a;)V", "", "addFeatureFlagsAsAttributes", "()V", "", GrowthMobileProviderImpl.MESSAGE, "logWarningToSplunk", "(Ljava/lang/String;)V", "", "shouldAddFeatureFlags", "()Z", "Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;", "context", "onEvent", "(Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;)V", "Lcom/expedia/performance/rum/providers/DatadogRumTraceProvider;", "Ljava/util/List;", "Lmr3/a;", "kotlin.jvm.PlatformType", "tnLEvaluator$delegate", "Lkotlin/Lazy;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "systemEventLogger$delegate", "getSystemEventLogger", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "com/expedia/performance/rum/listener/DatadogPostRumPerformanceEventListener$featureFlagsEvaluated$1", "featureFlagsEvaluated", "Lcom/expedia/performance/rum/listener/DatadogPostRumPerformanceEventListener$featureFlagsEvaluated$1;", "", "Lkotlin/reflect/KClass;", "Ltj0/x;", "Lkotlin/Function1;", "eventHandlers", "Ljava/util/Map;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class DatadogPostRumPerformanceEventListener implements RumPerformanceEventListener {

    @NotNull
    private final DatadogRumTraceProvider datadogRumTraceProvider;

    @NotNull
    private final Map<KClass<? extends InterfaceC72669x>, Function1<RumPerformanceEventContext, Unit>> eventHandlers;

    @NotNull
    private final DatadogPostRumPerformanceEventListener$featureFlagsEvaluated$1 featureFlagsEvaluated;

    /* renamed from: systemEventLogger$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy systemEventLogger;

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> systemEventLoggerLazy;

    /* renamed from: tnLEvaluator$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tnLEvaluator;

    @NotNull
    private final InterfaceC53109a<TnLEvaluator> tnLEvaluatorLazy;

    @NotNull
    private final List<Traceable> tracers;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.expedia.performance.rum.listener.DatadogPostRumPerformanceEventListener$featureFlagsEvaluated$1] */
    public DatadogPostRumPerformanceEventListener(@NotNull DatadogRumTraceProvider datadogRumTraceProvider, @NotNull List<? extends Traceable> tracers, @NotNull InterfaceC53109a<SystemEventLogger> systemEventLoggerLazy, @NotNull InterfaceC53109a<TnLEvaluator> tnLEvaluatorLazy) {
        Intrinsics.checkNotNullParameter(datadogRumTraceProvider, "datadogRumTraceProvider");
        Intrinsics.checkNotNullParameter(tracers, "tracers");
        Intrinsics.checkNotNullParameter(systemEventLoggerLazy, "systemEventLoggerLazy");
        Intrinsics.checkNotNullParameter(tnLEvaluatorLazy, "tnLEvaluatorLazy");
        this.datadogRumTraceProvider = datadogRumTraceProvider;
        this.tracers = tracers;
        this.systemEventLoggerLazy = systemEventLoggerLazy;
        this.tnLEvaluatorLazy = tnLEvaluatorLazy;
        this.tnLEvaluator = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.performance.rum.listener.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DatadogPostRumPerformanceEventListener.tnLEvaluator_delegate$lambda$0(this.f54137d);
            }
        });
        this.systemEventLogger = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.performance.rum.listener.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DatadogPostRumPerformanceEventListener.systemEventLogger_delegate$lambda$1(this.f54139d);
            }
        });
        this.featureFlagsEvaluated = new C1738a0<String, Object>() { // from class: com.expedia.performance.rum.listener.DatadogPostRumPerformanceEventListener$featureFlagsEvaluated$1
            {
                super(30);
            }

            @Override // androidx.collection.C1738a0
            public void entryRemoved(boolean evicted, String key, Object oldValue, Object newValue) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(oldValue, "oldValue");
                if (evicted) {
                    this.this$0.logWarningToSplunk("The feature flag: '" + key + "' has been evicted. Some feature flags may not be reported.");
                }
            }
        };
        this.eventHandlers = C41077t.m123594n(TuplesKt.m122991a(Reflection.m123839c(ViewUnload.class), new Function1() { // from class: com.expedia.performance.rum.listener.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DatadogPostRumPerformanceEventListener.eventHandlers$lambda$2(this.f54140d, (RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ViewStop.class), new Function1() { // from class: com.expedia.performance.rum.listener.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DatadogPostRumPerformanceEventListener.eventHandlers$lambda$3((RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(FeatureFlagsEvaluated.class), new Function1() { // from class: com.expedia.performance.rum.listener.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DatadogPostRumPerformanceEventListener.eventHandlers$lambda$5(this.f54143d, (RumPerformanceEventContext) obj);
            }
        }));
    }

    private final void addFeatureFlagsAsAttributes() {
        Map<String, Object> mapSnapshot = snapshot();
        if (shouldAddFeatureFlags()) {
            for (Traceable traceable : this.tracers) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, Object> entry : mapSnapshot.entrySet()) {
                    if (C41404j.m130394k(entry.getKey()) != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    traceable.addAttributes(C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293467g, C41076s.m123584f(TuplesKt.m122991a("feature_flags." + entry2.getKey(), entry2.getValue())))));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$2(DatadogPostRumPerformanceEventListener datadogPostRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ViewUnload");
        ViewUnload viewUnload = (ViewUnload) currentEvent;
        DatadogRumTraceProvider datadogRumTraceProvider = datadogPostRumPerformanceEventListener.datadogRumTraceProvider;
        DefaultDatadogRumTraceProvider defaultDatadogRumTraceProvider = datadogRumTraceProvider instanceof DefaultDatadogRumTraceProvider ? (DefaultDatadogRumTraceProvider) datadogRumTraceProvider : null;
        if (defaultDatadogRumTraceProvider != null) {
            DefaultDatadogRumTraceProvider.stopParentSpan$default(defaultDatadogRumTraceProvider, viewUnload.getViewId(), false, 2, null);
        }
        C87222a.m274016b(null, 1, null).mo171564f(viewUnload.getViewId(), RumPerformanceEventListenerKt.getAllAttributes(viewUnload, InterfaceC72669x.a.f293467g));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$3(RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ViewStop");
        ViewStop viewStop = (ViewStop) currentEvent;
        C87222a.m274016b(null, 1, null).mo171564f(viewStop.getViewId(), RumPerformanceEventListenerKt.getAllAttributes(viewStop, InterfaceC72669x.a.f293467g));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$5(DatadogPostRumPerformanceEventListener datadogPostRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (datadogPostRumPerformanceEventListener.shouldAddFeatureFlags()) {
            InterfaceC72669x currentEvent = context.getCurrentEvent();
            Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.FeatureFlagsEvaluated");
            for (Map.Entry<String, Object> entry : ((FeatureFlagsEvaluated) currentEvent).m228899c().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!Intrinsics.m123810e(key, String.valueOf(TnLMVTValue.ANDROID_REPORT_FEATURE_FLAGS_INTO_DD_SPANS.getExperimentId()))) {
                    datadogPostRumPerformanceEventListener.featureFlagsEvaluated.put(key, value);
                }
            }
        }
        return Unit.f159932a;
    }

    private final SystemEventLogger getSystemEventLogger() {
        return (SystemEventLogger) this.systemEventLogger.getValue();
    }

    private final TnLEvaluator getTnLEvaluator() {
        return (TnLEvaluator) this.tnLEvaluator.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logWarningToSplunk(String message) {
        SystemEventLogger systemEventLogger = getSystemEventLogger();
        if (systemEventLogger != null) {
            SystemEventLogger.DefaultImpls.log$default(systemEventLogger, RumPerformanceTrackerWarnLoggerEvent.INSTANCE, C41076s.m123584f(TuplesKt.m122991a("Message", "[RumPerformanceTracker]: " + message)), null, 4, null);
        }
    }

    private final boolean shouldAddFeatureFlags() {
        TnLEvaluator tnLEvaluator = getTnLEvaluator();
        if (tnLEvaluator != null) {
            return TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.ANDROID_REPORT_FEATURE_FLAGS_INTO_DD_SPANS, false, 2, null);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SystemEventLogger systemEventLogger_delegate$lambda$1(DatadogPostRumPerformanceEventListener datadogPostRumPerformanceEventListener) {
        return datadogPostRumPerformanceEventListener.systemEventLoggerLazy.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TnLEvaluator tnLEvaluator_delegate$lambda$0(DatadogPostRumPerformanceEventListener datadogPostRumPerformanceEventListener) {
        return datadogPostRumPerformanceEventListener.tnLEvaluatorLazy.get();
    }

    @Override // com.expedia.performance.rum.listener.RumPerformanceEventListener
    @NotNull
    public String getMetricName() {
        return RumPerformanceEventListener.DefaultImpls.getMetricName(this);
    }

    @Override // com.expedia.performance.rum.listener.RumPerformanceEventListener
    public void onEvent(@NotNull RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Function1<RumPerformanceEventContext, Unit> function1 = this.eventHandlers.get(Reflection.m123839c(context.getCurrentEvent().getClass()));
        if (function1 != null) {
            function1.invoke(context);
        }
        addFeatureFlagsAsAttributes();
    }
}
