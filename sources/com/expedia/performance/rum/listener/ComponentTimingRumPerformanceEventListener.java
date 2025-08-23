package com.expedia.performance.rum.listener;

import com.expedia.performance.rum.listener.RumPerformanceEventListener;
import com.expedia.performance.rum.reportable.Reportable;
import com.expedia.performance.rum.reportable.ReporterContext;
import com.expedia.performance.rum.traceable.Traceable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import tj0.AbstractC72649h;
import tj0.ComponentContentReady;
import tj0.ComponentContentStart;
import tj0.ComponentFailed;
import tj0.ComponentReadyForInteraction;
import tj0.ComponentRenderStart;
import tj0.ComponentStart;
import tj0.InterfaceC72669x;
import tj0.ViewInit;

/* compiled from: ComponentTimingRumPerformanceEventListener.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R4\u0010\u001d\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0\u001c0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/performance/rum/listener/ComponentTimingRumPerformanceEventListener;", "Lcom/expedia/performance/rum/listener/RumPerformanceEventListener;", "", "Lcom/expedia/performance/rum/reportable/Reportable;", "reporters", "Lcom/expedia/performance/rum/traceable/Traceable;", "tracers", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;", "context", "", "isError", "", "calculateAndReportComponentTiming", "(Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;Z)V", "", "componentId", "getMetricName", "(Ljava/lang/String;)Ljava/lang/String;", "getContentChildMetricName", "getRenderChildMetricName", "onEvent", "(Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;)V", "Ljava/util/List;", "", "Lkotlin/reflect/KClass;", "Ltj0/x;", "Lkotlin/Function1;", "eventHandlers", "Ljava/util/Map;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ComponentTimingRumPerformanceEventListener implements RumPerformanceEventListener {

    @NotNull
    private final Map<KClass<? extends InterfaceC72669x>, Function1<RumPerformanceEventContext, Unit>> eventHandlers;

    @NotNull
    private final List<Reportable> reporters;

    @NotNull
    private final List<Traceable> tracers;

    /* JADX WARN: Multi-variable type inference failed */
    public ComponentTimingRumPerformanceEventListener(@NotNull List<? extends Reportable> reporters, @NotNull List<? extends Traceable> tracers) {
        Intrinsics.checkNotNullParameter(reporters, "reporters");
        Intrinsics.checkNotNullParameter(tracers, "tracers");
        this.reporters = reporters;
        this.tracers = tracers;
        this.eventHandlers = C41077t.m123594n(TuplesKt.m122991a(Reflection.m123839c(ComponentStart.class), new Function1() { // from class: com.expedia.performance.rum.listener.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ComponentTimingRumPerformanceEventListener.eventHandlers$lambda$1(this.f54127d, (RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ComponentContentStart.class), new Function1() { // from class: com.expedia.performance.rum.listener.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ComponentTimingRumPerformanceEventListener.eventHandlers$lambda$3(this.f54129d, (RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ComponentRenderStart.class), new Function1() { // from class: com.expedia.performance.rum.listener.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ComponentTimingRumPerformanceEventListener.eventHandlers$lambda$5(this.f54131d, (RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ComponentContentReady.class), new Function1() { // from class: com.expedia.performance.rum.listener.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ComponentTimingRumPerformanceEventListener.eventHandlers$lambda$7(this.f54133d, (RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ComponentReadyForInteraction.class), new Function1() { // from class: com.expedia.performance.rum.listener.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ComponentTimingRumPerformanceEventListener.eventHandlers$lambda$8(this.f54135d, (RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ComponentFailed.class), new Function1() { // from class: com.expedia.performance.rum.listener.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ComponentTimingRumPerformanceEventListener.eventHandlers$lambda$9(this.f54136d, (RumPerformanceEventContext) obj);
            }
        }));
    }

    private final void calculateAndReportComponentTiming(RumPerformanceEventContext context, boolean isError) {
        Object objPrevious;
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ComponentRumEvent");
        AbstractC72649h abstractC72649h = (AbstractC72649h) currentEvent;
        List<InterfaceC72669x> events = context.getViewTimeline().getEvents();
        ArrayList arrayList = new ArrayList();
        for (Object obj : events) {
            if (obj instanceof ComponentStart) {
                arrayList.add(obj);
            }
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                objPrevious = listIterator.previous();
                if (Intrinsics.m123810e(((ComponentStart) objPrevious).getComponentId(), abstractC72649h.getComponentId())) {
                    break;
                }
            } else {
                objPrevious = null;
                break;
            }
        }
        ComponentStart componentStart = (ComponentStart) objPrevious;
        if (componentStart != null) {
            Iterator<T> it = this.reporters.iterator();
            while (it.hasNext()) {
                ((Reportable) it.next()).report(new ReporterContext(abstractC72649h.getViewId(), null, getMetricName(abstractC72649h.getComponentId()), Long.valueOf(abstractC72649h.getTimestamp() - componentStart.getTimestamp()), null, 16, null));
            }
            for (Traceable traceable : this.tracers) {
                Traceable.DefaultImpls.stop$default(traceable, abstractC72649h.getViewId(), getMetricName(abstractC72649h.getComponentId()), getRenderChildMetricName(abstractC72649h.getComponentId()), null, isError, 8, null);
                Traceable.DefaultImpls.stop$default(traceable, abstractC72649h.getViewId(), null, getMetricName(abstractC72649h.getComponentId()), null, isError, 10, null);
            }
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : events) {
            if (obj2 instanceof ViewInit) {
                arrayList2.add(obj2);
            }
        }
        ViewInit viewInit = (ViewInit) CollectionsKt.m123306I0(arrayList2);
        if (viewInit != null) {
            Iterator<T> it4 = this.reporters.iterator();
            while (it4.hasNext()) {
                ((Reportable) it4.next()).report(new ReporterContext(abstractC72649h.getViewId(), viewInit.getViewName(), getMetricName(abstractC72649h.getComponentId()), Long.valueOf(abstractC72649h.getTimestamp() - viewInit.getTimestamp()), null, 16, null));
            }
            for (Traceable traceable2 : this.tracers) {
                Traceable.DefaultImpls.start$default(traceable2, abstractC72649h.getViewId(), null, viewInit.getViewName(), getMetricName(abstractC72649h.getComponentId()), Long.valueOf(RumPerformanceEventListenerKt.toMillisSinceEpoch(viewInit.getTimestamp())), 2, null);
                Traceable.DefaultImpls.stop$default(traceable2, abstractC72649h.getViewId(), getMetricName(abstractC72649h.getComponentId()), getRenderChildMetricName(abstractC72649h.getComponentId()), null, isError, 8, null);
                Traceable.DefaultImpls.stop$default(traceable2, abstractC72649h.getViewId(), null, getMetricName(abstractC72649h.getComponentId()), null, isError, 10, null);
            }
        }
    }

    public static /* synthetic */ void calculateAndReportComponentTiming$default(ComponentTimingRumPerformanceEventListener componentTimingRumPerformanceEventListener, RumPerformanceEventContext rumPerformanceEventContext, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        componentTimingRumPerformanceEventListener.calculateAndReportComponentTiming(rumPerformanceEventContext, z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$1(ComponentTimingRumPerformanceEventListener componentTimingRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ComponentStart");
        ComponentStart componentStart = (ComponentStart) currentEvent;
        List<InterfaceC72669x> events = context.getViewTimeline().getEvents();
        ArrayList arrayList = new ArrayList();
        for (Object obj : events) {
            if (obj instanceof ViewInit) {
                arrayList.add(obj);
            }
        }
        ViewInit viewInit = (ViewInit) CollectionsKt.m123306I0(arrayList);
        String viewName = viewInit != null ? viewInit.getViewName() : null;
        Iterator<T> it = componentTimingRumPerformanceEventListener.tracers.iterator();
        while (it.hasNext()) {
            Traceable.DefaultImpls.start$default((Traceable) it.next(), componentStart.getViewId(), null, viewName, componentTimingRumPerformanceEventListener.getMetricName(componentStart.getComponentId()), null, 18, null);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$3(ComponentTimingRumPerformanceEventListener componentTimingRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ComponentContentStart");
        ComponentContentStart componentContentStart = (ComponentContentStart) currentEvent;
        List<InterfaceC72669x> events = context.getViewTimeline().getEvents();
        ArrayList arrayList = new ArrayList();
        for (Object obj : events) {
            if (obj instanceof ViewInit) {
                arrayList.add(obj);
            }
        }
        ViewInit viewInit = (ViewInit) CollectionsKt.m123306I0(arrayList);
        String viewName = viewInit != null ? viewInit.getViewName() : null;
        Iterator<T> it = componentTimingRumPerformanceEventListener.tracers.iterator();
        while (it.hasNext()) {
            Traceable.DefaultImpls.start$default((Traceable) it.next(), componentContentStart.getViewId(), componentTimingRumPerformanceEventListener.getMetricName(componentContentStart.getComponentId()), viewName, componentTimingRumPerformanceEventListener.getContentChildMetricName(componentContentStart.getComponentId()), null, 16, null);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$5(ComponentTimingRumPerformanceEventListener componentTimingRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ComponentRenderStart");
        ComponentRenderStart componentRenderStart = (ComponentRenderStart) currentEvent;
        List<InterfaceC72669x> events = context.getViewTimeline().getEvents();
        ArrayList arrayList = new ArrayList();
        for (Object obj : events) {
            if (obj instanceof ViewInit) {
                arrayList.add(obj);
            }
        }
        ViewInit viewInit = (ViewInit) CollectionsKt.m123306I0(arrayList);
        String viewName = viewInit != null ? viewInit.getViewName() : null;
        Iterator<T> it = componentTimingRumPerformanceEventListener.tracers.iterator();
        while (it.hasNext()) {
            Traceable.DefaultImpls.start$default((Traceable) it.next(), componentRenderStart.getViewId(), componentTimingRumPerformanceEventListener.getMetricName(componentRenderStart.getComponentId()), viewName, componentTimingRumPerformanceEventListener.getRenderChildMetricName(componentRenderStart.getComponentId()), null, 16, null);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$7(ComponentTimingRumPerformanceEventListener componentTimingRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ComponentContentReady");
        ComponentContentReady componentContentReady = (ComponentContentReady) currentEvent;
        Iterator<T> it = componentTimingRumPerformanceEventListener.tracers.iterator();
        while (it.hasNext()) {
            Traceable.DefaultImpls.stop$default((Traceable) it.next(), componentContentReady.getViewId(), componentTimingRumPerformanceEventListener.getMetricName(componentContentReady.getComponentId()), componentTimingRumPerformanceEventListener.getContentChildMetricName(componentContentReady.getComponentId()), null, false, 24, null);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$8(ComponentTimingRumPerformanceEventListener componentTimingRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        componentTimingRumPerformanceEventListener.calculateAndReportComponentTiming(context, false);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$9(ComponentTimingRumPerformanceEventListener componentTimingRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        componentTimingRumPerformanceEventListener.calculateAndReportComponentTiming(context, true);
        return Unit.f159932a;
    }

    private final String getContentChildMetricName(String componentId) {
        return getMetricName(componentId) + "_content";
    }

    private final String getRenderChildMetricName(String componentId) {
        return getMetricName(componentId) + "_render";
    }

    @Override // com.expedia.performance.rum.listener.RumPerformanceEventListener
    @NotNull
    public String getMetricName() {
        return RumPerformanceEventListener.DefaultImpls.getMetricName(this);
    }

    @Override // com.expedia.performance.rum.listener.RumPerformanceEventListener
    public void onEvent(@NotNull RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Function1<RumPerformanceEventContext, Unit> function1 = this.eventHandlers.get(Reflection.m123839c(currentEvent.getClass()));
        if (function1 != null) {
            function1.invoke(context);
        }
        String componentId = currentEvent instanceof ComponentStart ? ((ComponentStart) currentEvent).getComponentId() : currentEvent instanceof ComponentReadyForInteraction ? ((ComponentReadyForInteraction) currentEvent).getComponentId() : getMetricName();
        String metricName = currentEvent instanceof ComponentContentStart ? getMetricName(((ComponentContentStart) currentEvent).getComponentId()) : currentEvent instanceof ComponentContentReady ? getMetricName(((ComponentContentReady) currentEvent).getComponentId()) : null;
        Map<InterfaceC72669x.a, Map<String, Object>> attributes = currentEvent.getAttributes();
        if (attributes != null) {
            Map<InterfaceC72669x.a, Map<String, Object>> map = attributes.isEmpty() ? null : attributes;
            if (map != null) {
                Iterator<T> it = this.tracers.iterator();
                while (it.hasNext()) {
                    ((Traceable) it.next()).addAttributes(currentEvent.getViewId(), metricName, componentId, map);
                }
            }
        }
    }

    private final String getMetricName(String componentId) {
        return componentId + "_component";
    }
}
