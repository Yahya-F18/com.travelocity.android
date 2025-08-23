package com.expedia.performance.rum.listener;

import com.expedia.performance.rum.reportable.Reportable;
import com.expedia.performance.rum.reportable.ReporterContext;
import com.expedia.performance.rum.traceable.Traceable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import tj0.AbstractC72649h;
import tj0.ComponentFailed;
import tj0.ComponentReadyForInteraction;
import tj0.InterfaceC72669x;
import tj0.ViewInit;
import tj0.ViewUpdate;

/* compiled from: NTTIRumPerformanceEventListener.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR&\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R4\u0010'\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0%\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140&0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"Lcom/expedia/performance/rum/listener/NTTIRumPerformanceEventListener;", "Lcom/expedia/performance/rum/listener/RumPerformanceEventListener;", "", "Lcom/expedia/performance/rum/reportable/Reportable;", "reporters", "Lcom/expedia/performance/rum/traceable/Traceable;", "tracers", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "Ltj0/x;", "eventsTimeline", "", "getPrimaryComponents", "(Ljava/util/List;)Ljava/util/List;", "Ltj0/f0;", "viewInitEvent", "Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;", "context", "", "isError", "", "reportNtti", "(Ltj0/f0;Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;Z)V", "Ltj0/f;", "event", "reportComponentTiming", "(Ltj0/f0;Ltj0/f;)V", "onEvent", "(Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;)V", "Ljava/util/List;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isMetricAlreadyReported", "Ljava/util/concurrent/ConcurrentHashMap;", "isMetricAlreadyReported$PerformanceTracker_release", "()Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlin/reflect/KClass;", "Lkotlin/Function1;", "eventHandlers", "Ljava/util/Map;", "getMetricName", "()Ljava/lang/String;", "metricName", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class NTTIRumPerformanceEventListener implements RumPerformanceEventListener {

    @NotNull
    private final Map<KClass<? extends InterfaceC72669x>, Function1<RumPerformanceEventContext, Unit>> eventHandlers;

    @NotNull
    private final ConcurrentHashMap<String, AtomicBoolean> isMetricAlreadyReported;

    @NotNull
    private final List<Reportable> reporters;

    @NotNull
    private final List<Traceable> tracers;

    /* JADX WARN: Multi-variable type inference failed */
    public NTTIRumPerformanceEventListener(@NotNull List<? extends Reportable> reporters, @NotNull List<? extends Traceable> tracers) {
        Intrinsics.checkNotNullParameter(reporters, "reporters");
        Intrinsics.checkNotNullParameter(tracers, "tracers");
        this.reporters = reporters;
        this.tracers = tracers;
        this.isMetricAlreadyReported = new ConcurrentHashMap<>();
        this.eventHandlers = C41077t.m123594n(TuplesKt.m122991a(Reflection.m123839c(ViewInit.class), new Function1() { // from class: com.expedia.performance.rum.listener.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NTTIRumPerformanceEventListener.eventHandlers$lambda$1(this.f54125d, (RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ComponentReadyForInteraction.class), new Function1() { // from class: com.expedia.performance.rum.listener.c0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NTTIRumPerformanceEventListener.eventHandlers$lambda$5(this.f54126d, (RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ComponentFailed.class), new Function1() { // from class: com.expedia.performance.rum.listener.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NTTIRumPerformanceEventListener.eventHandlers$lambda$7(this.f54128d, (RumPerformanceEventContext) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$1(NTTIRumPerformanceEventListener nTTIRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ViewInit");
        ViewInit viewInit = (ViewInit) currentEvent;
        Iterator<T> it = nTTIRumPerformanceEventListener.tracers.iterator();
        while (it.hasNext()) {
            Traceable.DefaultImpls.start$default((Traceable) it.next(), viewInit.getViewId(), null, viewInit.getViewName(), nTTIRumPerformanceEventListener.getMetricName(), null, 18, null);
        }
        nTTIRumPerformanceEventListener.isMetricAlreadyReported.put(viewInit.getViewId(), new AtomicBoolean(false));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$5(NTTIRumPerformanceEventListener nTTIRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ComponentReadyForInteraction");
        ComponentReadyForInteraction componentReadyForInteraction = (ComponentReadyForInteraction) currentEvent;
        List<InterfaceC72669x> events = context.getViewTimeline().getEvents();
        List<String> primaryComponents = nTTIRumPerformanceEventListener.getPrimaryComponents(events);
        if (!primaryComponents.contains(componentReadyForInteraction.getComponentId())) {
            return Unit.f159932a;
        }
        List<InterfaceC72669x> list = events;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof ViewInit) {
                arrayList.add(obj);
            }
        }
        ViewInit viewInit = (ViewInit) CollectionsKt.m123306I0(arrayList);
        if (viewInit != null) {
            nTTIRumPerformanceEventListener.reportComponentTiming(viewInit, componentReadyForInteraction);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof ComponentReadyForInteraction) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : arrayList2) {
                if (((ComponentReadyForInteraction) obj3).getTimestamp() > viewInit.getTimestamp()) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList(C41064g.m123540y(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(((ComponentReadyForInteraction) it.next()).getComponentId());
            }
            if (CollectionsKt.m123341l0(arrayList4).containsAll(primaryComponents)) {
                reportNtti$default(nTTIRumPerformanceEventListener, viewInit, context, false, 4, null);
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$7(NTTIRumPerformanceEventListener nTTIRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ComponentFailed");
        List<InterfaceC72669x> events = context.getViewTimeline().getEvents();
        if (!nTTIRumPerformanceEventListener.getPrimaryComponents(events).contains(((ComponentFailed) currentEvent).getComponentId())) {
            return Unit.f159932a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : events) {
            if (obj instanceof ViewInit) {
                arrayList.add(obj);
            }
        }
        ViewInit viewInit = (ViewInit) CollectionsKt.m123306I0(arrayList);
        if (viewInit != null) {
            nTTIRumPerformanceEventListener.reportNtti(viewInit, context, true);
        }
        return Unit.f159932a;
    }

    private final List<String> getPrimaryComponents(List<? extends InterfaceC72669x> eventsTimeline) {
        List<String> listM228888c;
        List<? extends InterfaceC72669x> list = eventsTimeline;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof ViewUpdate) {
                arrayList.add(obj);
            }
        }
        ViewUpdate viewUpdate = (ViewUpdate) CollectionsKt.m123306I0(arrayList);
        if (viewUpdate == null || (listM228888c = viewUpdate.m228896c()) == null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof ViewInit) {
                    arrayList2.add(obj2);
                }
            }
            ViewInit viewInit = (ViewInit) CollectionsKt.m123306I0(arrayList2);
            listM228888c = viewInit != null ? viewInit.m228888c() : null;
        }
        return listM228888c == null ? C41063f.m123527n() : listM228888c;
    }

    private final void reportComponentTiming(ViewInit viewInitEvent, ComponentReadyForInteraction event) {
        Iterator<T> it = this.tracers.iterator();
        while (it.hasNext()) {
            ((Traceable) it.next()).addCustomMetric(viewInitEvent.getViewId(), getMetricName(), event.getComponentId(), Long.valueOf(event.getTimestamp() - viewInitEvent.getTimestamp()));
        }
    }

    private final void reportNtti(ViewInit viewInitEvent, RumPerformanceEventContext context, boolean isError) {
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ComponentRumEvent");
        AbstractC72649h abstractC72649h = (AbstractC72649h) currentEvent;
        AtomicBoolean atomicBoolean = this.isMetricAlreadyReported.get(abstractC72649h.getViewId());
        if (atomicBoolean == null || atomicBoolean.compareAndSet(false, true)) {
            long timestamp = abstractC72649h.getTimestamp() - viewInitEvent.getTimestamp();
            context.getMetricsCalculated().put(Metrics.NTTI, Long.valueOf(timestamp));
            if (!isError) {
                Iterator<T> it = this.reporters.iterator();
                while (it.hasNext()) {
                    ((Reportable) it.next()).report(new ReporterContext(viewInitEvent.getViewId(), viewInitEvent.getViewName(), getMetricName(), Long.valueOf(timestamp), null, 16, null));
                }
            }
            Iterator<T> it4 = this.tracers.iterator();
            while (it4.hasNext()) {
                Traceable.DefaultImpls.stop$default((Traceable) it4.next(), abstractC72649h.getViewId(), null, getMetricName(), null, isError, 10, null);
            }
        }
    }

    public static /* synthetic */ void reportNtti$default(NTTIRumPerformanceEventListener nTTIRumPerformanceEventListener, ViewInit viewInit, RumPerformanceEventContext rumPerformanceEventContext, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        nTTIRumPerformanceEventListener.reportNtti(viewInit, rumPerformanceEventContext, z14);
    }

    @Override // com.expedia.performance.rum.listener.RumPerformanceEventListener
    @NotNull
    public String getMetricName() {
        return "ntti";
    }

    @NotNull
    public final ConcurrentHashMap<String, AtomicBoolean> isMetricAlreadyReported$PerformanceTracker_release() {
        return this.isMetricAlreadyReported;
    }

    @Override // com.expedia.performance.rum.listener.RumPerformanceEventListener
    public void onEvent(@NotNull RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Function1<RumPerformanceEventContext, Unit> function1 = this.eventHandlers.get(Reflection.m123839c(currentEvent.getClass()));
        if (function1 != null) {
            function1.invoke(context);
        }
        Map<InterfaceC72669x.a, Map<String, Object>> attributes = currentEvent.getAttributes();
        if (attributes != null) {
            if (attributes.isEmpty()) {
                attributes = null;
            }
            Map<InterfaceC72669x.a, Map<String, Object>> map = attributes;
            if (map != null) {
                Iterator<T> it = this.tracers.iterator();
                while (it.hasNext()) {
                    Traceable.DefaultImpls.addAttributes$default((Traceable) it.next(), currentEvent.getViewId(), null, getMetricName(), map, 2, null);
                }
            }
        }
    }
}
