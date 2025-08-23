package com.expedia.performance.rum.listener;

import com.expedia.performance.providers.RumInstanceIdProvider;
import com.expedia.performance.rum.listener.RumPerformanceEventListener;
import com.expedia.performance.rum.providers.DatadogRumTraceProvider;
import com.expedia.performance.rum.providers.DefaultDatadogRumTraceProvider;
import com.expedia.performance.rum.utils.EgCoreToDatadogTypeConverterKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.C41404j;
import org.jetbrains.annotations.NotNull;
import tj0.AbstractC72660o;
import tj0.ActionStart;
import tj0.ActionStop;
import tj0.ComponentStart;
import tj0.Error;
import tj0.FeatureFlagsEvaluated;
import tj0.InterfaceC72669x;
import tj0.ResourceError;
import tj0.ResourceStart;
import tj0.ResourceStop;
import tj0.SingleAction;
import tj0.Timing;
import tj0.ViewInit;
import tj0.ViewStart;
import tj0.ViewStop;
import zg0.C87222a;
import zg0.EnumC87226e;
import zg0.EnumC87231j;
import zg0.InterfaceC87227f;

/* compiled from: DatadogPreRumPerformanceEventListener.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R4\u0010\u0016\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\u00150\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/performance/rum/listener/DatadogPreRumPerformanceEventListener;", "Lcom/expedia/performance/rum/listener/RumPerformanceEventListener;", "Lcom/expedia/performance/rum/providers/DatadogRumTraceProvider;", "datadogRumTraceProvider", "Lcom/expedia/performance/providers/RumInstanceIdProvider;", "rumInstanceIdProvider", "<init>", "(Lcom/expedia/performance/rum/providers/DatadogRumTraceProvider;Lcom/expedia/performance/providers/RumInstanceIdProvider;)V", "Ltj0/x;", "event", "", "startDatadogViewAndParentSpan", "(Ltj0/x;)V", "Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;", "context", "onEvent", "(Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;)V", "Lcom/expedia/performance/rum/providers/DatadogRumTraceProvider;", "Lcom/expedia/performance/providers/RumInstanceIdProvider;", "", "Lkotlin/reflect/KClass;", "Lkotlin/Function1;", "eventHandlers", "Ljava/util/Map;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class DatadogPreRumPerformanceEventListener implements RumPerformanceEventListener {

    @NotNull
    private final DatadogRumTraceProvider datadogRumTraceProvider;

    @NotNull
    private final Map<KClass<? extends InterfaceC72669x>, Function1<RumPerformanceEventContext, Unit>> eventHandlers;

    @NotNull
    private final RumInstanceIdProvider rumInstanceIdProvider;

    public DatadogPreRumPerformanceEventListener(@NotNull DatadogRumTraceProvider datadogRumTraceProvider, @NotNull RumInstanceIdProvider rumInstanceIdProvider) {
        Intrinsics.checkNotNullParameter(datadogRumTraceProvider, "datadogRumTraceProvider");
        Intrinsics.checkNotNullParameter(rumInstanceIdProvider, "rumInstanceIdProvider");
        this.datadogRumTraceProvider = datadogRumTraceProvider;
        this.rumInstanceIdProvider = rumInstanceIdProvider;
        this.eventHandlers = C41077t.m123594n(TuplesKt.m122991a(Reflection.m123839c(ViewInit.class), new Function1() { // from class: com.expedia.performance.rum.listener.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DatadogPreRumPerformanceEventListener.eventHandlers$lambda$0(this.f54145d, (RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ViewStart.class), new Function1() { // from class: com.expedia.performance.rum.listener.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DatadogPreRumPerformanceEventListener.eventHandlers$lambda$1(this.f54148d, (RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ComponentStart.class), new Function1() { // from class: com.expedia.performance.rum.listener.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DatadogPreRumPerformanceEventListener.eventHandlers$lambda$2(this.f54149d, (RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ActionStart.class), new Function1() { // from class: com.expedia.performance.rum.listener.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DatadogPreRumPerformanceEventListener.eventHandlers$lambda$3((RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ActionStop.class), new Function1() { // from class: com.expedia.performance.rum.listener.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DatadogPreRumPerformanceEventListener.eventHandlers$lambda$4((RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(SingleAction.class), new Function1() { // from class: com.expedia.performance.rum.listener.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DatadogPreRumPerformanceEventListener.eventHandlers$lambda$5((RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(Timing.class), new Function1() { // from class: com.expedia.performance.rum.listener.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DatadogPreRumPerformanceEventListener.eventHandlers$lambda$6((RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(FeatureFlagsEvaluated.class), new Function1() { // from class: com.expedia.performance.rum.listener.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DatadogPreRumPerformanceEventListener.eventHandlers$lambda$10((RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(Error.class), new Function1() { // from class: com.expedia.performance.rum.listener.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DatadogPreRumPerformanceEventListener.eventHandlers$lambda$11((RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ResourceStart.class), new Function1() { // from class: com.expedia.performance.rum.listener.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DatadogPreRumPerformanceEventListener.eventHandlers$lambda$12((RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ResourceStop.class), new Function1() { // from class: com.expedia.performance.rum.listener.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DatadogPreRumPerformanceEventListener.eventHandlers$lambda$13((RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ResourceError.class), new Function1() { // from class: com.expedia.performance.rum.listener.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DatadogPreRumPerformanceEventListener.eventHandlers$lambda$14((RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ViewStop.class), new Function1() { // from class: com.expedia.performance.rum.listener.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DatadogPreRumPerformanceEventListener.eventHandlers$lambda$15((RumPerformanceEventContext) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$0(DatadogPreRumPerformanceEventListener datadogPreRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        datadogPreRumPerformanceEventListener.rumInstanceIdProvider.refreshRumInstanceId(currentEvent.getViewId());
        datadogPreRumPerformanceEventListener.startDatadogViewAndParentSpan(currentEvent);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$1(DatadogPreRumPerformanceEventListener datadogPreRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        datadogPreRumPerformanceEventListener.startDatadogViewAndParentSpan(context.getCurrentEvent());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$10(RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.FeatureFlagsEvaluated");
        FeatureFlagsEvaluated featureFlagsEvaluated = (FeatureFlagsEvaluated) currentEvent;
        C87222a.m274016b(null, 1, null).mo171567p(featureFlagsEvaluated.m228899c());
        Map<String, Object> mapM228899c = featureFlagsEvaluated.m228899c();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : mapM228899c.entrySet()) {
            if (C41404j.m130394k(entry.getKey()) != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            linkedHashMap = null;
        }
        if (linkedHashMap != null) {
            Object obj = C87222a.m274016b(null, 1, null).getAttributes().get("feature_flags");
            Map mapM123590j = obj instanceof Map ? (Map) obj : null;
            if (mapM123590j == null) {
                mapM123590j = C41077t.m123590j();
            }
            C87222a.m274016b(null, 1, null).addAttribute("feature_flags", C41077t.m123597q(mapM123590j, linkedHashMap));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$11(RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.Error");
        Error error = (Error) currentEvent;
        C87222a.m274016b(null, 1, null).mo171562b(error.getMessage(), EgCoreToDatadogTypeConverterKt.toDatadogRumErrorSource(error.getSource()), error.getError(), RumPerformanceEventListenerKt.getAllAttributes(error, InterfaceC72669x.a.f293467g));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$12(RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ResourceStart");
        ResourceStart resourceStart = (ResourceStart) currentEvent;
        InterfaceC87227f interfaceC87227fM274016b = C87222a.m274016b(null, 1, null);
        String resourceKey = resourceStart.getResourceKey();
        EnumC87231j datadogRumResourceMethod = EgCoreToDatadogTypeConverterKt.toDatadogRumResourceMethod(resourceStart.getMethod());
        String string = resourceStart.getUri().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        interfaceC87227fM274016b.mo171569r(resourceKey, datadogRumResourceMethod, string, RumPerformanceEventListenerKt.getAllAttributes(resourceStart, InterfaceC72669x.a.f293467g));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$13(RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ResourceStop");
        ResourceStop resourceStop = (ResourceStop) currentEvent;
        C87222a.m274016b(null, 1, null).mo171563d(resourceStop.getResourceKey(), resourceStop.getStatusCode(), resourceStop.getSize(), EgCoreToDatadogTypeConverterKt.toDatadogRumResourceKind(resourceStop.getKind()), RumPerformanceEventListenerKt.getAllAttributes(resourceStop, InterfaceC72669x.a.f293467g));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$14(RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ResourceError");
        ResourceError resourceError = (ResourceError) currentEvent;
        C87222a.m274016b(null, 1, null).mo171570s(resourceError.getKey(), null, resourceError.getMessage(), EgCoreToDatadogTypeConverterKt.toDatadogRumErrorSource(resourceError.getSource()), resourceError.getError(), RumPerformanceEventListenerKt.getAllAttributes(resourceError, InterfaceC72669x.a.f293467g));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$15(RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ViewStop");
        ViewStop viewStop = (ViewStop) currentEvent;
        if (viewStop.getIsError()) {
            C87222a.m274016b(null, 1, null).mo171562b("View Failed: " + viewStop.getViewId(), EnumC87226e.SOURCE, viewStop.getError(), RumPerformanceEventListenerKt.getAllAttributes(viewStop, InterfaceC72669x.a.f293467g));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$2(DatadogPreRumPerformanceEventListener datadogPreRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ComponentStart");
        ComponentStart componentStart = (ComponentStart) currentEvent;
        DatadogRumTraceProvider datadogRumTraceProvider = datadogPreRumPerformanceEventListener.datadogRumTraceProvider;
        DefaultDatadogRumTraceProvider defaultDatadogRumTraceProvider = datadogRumTraceProvider instanceof DefaultDatadogRumTraceProvider ? (DefaultDatadogRumTraceProvider) datadogRumTraceProvider : null;
        if (defaultDatadogRumTraceProvider != null) {
            defaultDatadogRumTraceProvider.extendParentSpanTimeout(componentStart.getViewId());
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$3(RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ActionStart");
        ActionStart actionStart = (ActionStart) currentEvent;
        C87222a.m274016b(null, 1, null).mo171568q(EgCoreToDatadogTypeConverterKt.toDatadogRumActionType(actionStart.getActionType()), actionStart.getActionName(), RumPerformanceEventListenerKt.getAllAttributes(actionStart, InterfaceC72669x.a.f293467g));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$4(RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ActionStop");
        ActionStop actionStop = (ActionStop) currentEvent;
        C87222a.m274016b(null, 1, null).mo171571v(EgCoreToDatadogTypeConverterKt.toDatadogRumActionType(actionStop.getActionType()), actionStop.getActionName(), RumPerformanceEventListenerKt.getAllAttributes(actionStop, InterfaceC72669x.a.f293467g));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$5(RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.SingleAction");
        SingleAction singleAction = (SingleAction) currentEvent;
        C87222a.m274016b(null, 1, null).mo171573y(EgCoreToDatadogTypeConverterKt.toDatadogRumActionType(singleAction.getActionType()), singleAction.getActionName(), RumPerformanceEventListenerKt.getAllAttributes(singleAction, InterfaceC72669x.a.f293467g));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$6(RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.Timing");
        C87222a.m274016b(null, 1, null).mo171561a(((Timing) currentEvent).getName());
        return Unit.f159932a;
    }

    private final void startDatadogViewAndParentSpan(InterfaceC72669x event) {
        String viewName;
        if (event instanceof ViewInit) {
            viewName = ((ViewInit) event).getViewName();
        } else if (!(event instanceof ViewStart)) {
            return;
        } else {
            viewName = ((ViewStart) event).getViewName();
        }
        AbstractC72660o abstractC72660o = (AbstractC72660o) event;
        C87222a.m274016b(null, 1, null).mo171572w(abstractC72660o.getViewId(), viewName, RumPerformanceEventListenerKt.getAllAttributes(event, InterfaceC72669x.a.f293467g));
        DatadogRumTraceProvider datadogRumTraceProvider = this.datadogRumTraceProvider;
        DefaultDatadogRumTraceProvider defaultDatadogRumTraceProvider = datadogRumTraceProvider instanceof DefaultDatadogRumTraceProvider ? (DefaultDatadogRumTraceProvider) datadogRumTraceProvider : null;
        if (defaultDatadogRumTraceProvider != null) {
            defaultDatadogRumTraceProvider.startParentSpan(abstractC72660o.getViewId(), viewName + "_screen");
        }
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
    }
}
