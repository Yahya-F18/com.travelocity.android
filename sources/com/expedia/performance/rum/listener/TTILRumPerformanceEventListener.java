package com.expedia.performance.rum.listener;

import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.performance.rum.reportable.Reportable;
import com.expedia.performance.rum.reportable.ReporterContext;
import com.expedia.performance.rum.traceable.Traceable;
import com.expedia.performance.rum.validation.RumPerformanceState;
import com.expedia.performance.rum.validation.ViewTimeline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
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
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import tj0.ComponentReadyForInteraction;
import tj0.ComponentStart;
import tj0.InitialLoadTimeout;
import tj0.InterfaceC72669x;
import tj0.ViewInit;
import tj0.ViewStop;
import tj0.ViewUnload;

/* compiled from: TTILRumPerformanceEventListener.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R&\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R4\u0010%\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020#0\"\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0$0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"Lcom/expedia/performance/rum/listener/TTILRumPerformanceEventListener;", "Lcom/expedia/performance/rum/listener/RumPerformanceEventListener;", "", "Lcom/expedia/performance/rum/reportable/Reportable;", "reporters", "Lcom/expedia/performance/rum/traceable/Traceable;", "tracers", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "Lcom/expedia/performance/rum/validation/ViewTimeline;", "viewTimeline", "Ltj0/f;", "event", "", "calculateAndReportComponentDuration", "(Lcom/expedia/performance/rum/validation/ViewTimeline;Ltj0/f;)V", "Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;", "context", "calculateAndReportTTIL", "(Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;)V", "", "isComponentDurationValid", "(Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;)Z", "isTimelineValidForTTIL", "onEvent", "Ljava/util/List;", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isMetricAlreadyReported", "Ljava/util/concurrent/ConcurrentHashMap;", "isMetricAlreadyReported$PerformanceTracker_release", "()Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlin/reflect/KClass;", "Ltj0/x;", "Lkotlin/Function1;", "eventHandlers", "Ljava/util/Map;", "getMetricName", "()Ljava/lang/String;", "metricName", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TTILRumPerformanceEventListener implements RumPerformanceEventListener {

    @NotNull
    private final Map<KClass<? extends InterfaceC72669x>, Function1<RumPerformanceEventContext, Unit>> eventHandlers;

    @NotNull
    private final ConcurrentHashMap<String, AtomicBoolean> isMetricAlreadyReported;

    @NotNull
    private final List<Reportable> reporters;

    @NotNull
    private final List<Traceable> tracers;

    /* JADX WARN: Multi-variable type inference failed */
    public TTILRumPerformanceEventListener(@NotNull List<? extends Reportable> reporters, @NotNull List<? extends Traceable> tracers) {
        Intrinsics.checkNotNullParameter(reporters, "reporters");
        Intrinsics.checkNotNullParameter(tracers, "tracers");
        this.reporters = reporters;
        this.tracers = tracers;
        this.isMetricAlreadyReported = new ConcurrentHashMap<>();
        this.eventHandlers = C41077t.m123594n(TuplesKt.m122991a(Reflection.m123839c(ViewInit.class), new Function1() { // from class: com.expedia.performance.rum.listener.l0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TTILRumPerformanceEventListener.eventHandlers$lambda$1(this.f54141d, (RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ComponentReadyForInteraction.class), new Function1() { // from class: com.expedia.performance.rum.listener.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TTILRumPerformanceEventListener.eventHandlers$lambda$2(this.f54142d, (RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(InitialLoadTimeout.class), new Function1() { // from class: com.expedia.performance.rum.listener.n0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TTILRumPerformanceEventListener.eventHandlers$lambda$3(this.f54144d, (RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ViewStop.class), new Function1() { // from class: com.expedia.performance.rum.listener.o0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TTILRumPerformanceEventListener.eventHandlers$lambda$4(this.f54146d, (RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ViewUnload.class), new Function1() { // from class: com.expedia.performance.rum.listener.p0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TTILRumPerformanceEventListener.eventHandlers$lambda$5(this.f54147d, (RumPerformanceEventContext) obj);
            }
        }));
    }

    private final void calculateAndReportComponentDuration(ViewTimeline viewTimeline, ComponentReadyForInteraction event) {
        Object next;
        List<InterfaceC72669x> events = viewTimeline.getEvents();
        ArrayList arrayList = new ArrayList();
        for (Object obj : events) {
            if (obj instanceof ComponentStart) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.m123810e(((ComponentStart) next).getComponentId(), event.getComponentId())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ComponentStart componentStart = (ComponentStart) next;
        if (componentStart != null) {
            Iterator<T> it4 = this.tracers.iterator();
            while (it4.hasNext()) {
                ((Traceable) it4.next()).addCustomMetric(event.getViewId(), getMetricName(), event.getComponentId(), Long.valueOf(event.getTimestamp() - componentStart.getTimestamp()));
            }
        }
    }

    private final void calculateAndReportTTIL(RumPerformanceEventContext context) {
        Object objPrevious;
        AtomicBoolean atomicBoolean = this.isMetricAlreadyReported.get(context.getCurrentEvent().getViewId());
        if (atomicBoolean == null || atomicBoolean.compareAndSet(false, true)) {
            List<InterfaceC72669x> events = context.getViewTimeline().getEvents();
            InterfaceC72669x currentEvent = context.getCurrentEvent();
            List<InterfaceC72669x> list = events;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof ViewInit) {
                    arrayList.add(obj);
                }
            }
            ViewInit viewInit = (ViewInit) CollectionsKt.m123306I0(arrayList);
            if (viewInit != null) {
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
                ListIterator listIterator = arrayList3.listIterator(arrayList3.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        objPrevious = listIterator.previous();
                        if (((ComponentReadyForInteraction) objPrevious).getVisiblePercentage() > 0) {
                            break;
                        }
                    } else {
                        objPrevious = null;
                        break;
                    }
                }
                ComponentReadyForInteraction componentReadyForInteraction = (ComponentReadyForInteraction) objPrevious;
                if (componentReadyForInteraction != null) {
                    long timestamp = componentReadyForInteraction.getTimestamp() - viewInit.getTimestamp();
                    context.getMetricsCalculated().put(Metrics.TTIL, Long.valueOf(timestamp));
                    Iterator<T> it = this.reporters.iterator();
                    while (it.hasNext()) {
                        ((Reportable) it.next()).report(new ReporterContext(currentEvent.getViewId(), viewInit.getViewName(), getMetricName(), Long.valueOf(timestamp), null, 16, null));
                    }
                    for (Traceable traceable : this.tracers) {
                        traceable.addCustomMetric(currentEvent.getViewId(), getMetricName(), getMetricName(), Long.valueOf(timestamp));
                        Traceable.DefaultImpls.stop$default(traceable, currentEvent.getViewId(), null, getMetricName(), Long.valueOf(RumPerformanceEventListenerKt.toMillisSinceEpoch(componentReadyForInteraction.getTimestamp())), false, 18, null);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$1(TTILRumPerformanceEventListener tTILRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ViewInit");
        ViewInit viewInit = (ViewInit) currentEvent;
        Iterator<T> it = tTILRumPerformanceEventListener.tracers.iterator();
        while (it.hasNext()) {
            Traceable.DefaultImpls.start$default((Traceable) it.next(), viewInit.getViewId(), null, viewInit.getViewName(), tTILRumPerformanceEventListener.getMetricName(), null, 18, null);
        }
        tTILRumPerformanceEventListener.isMetricAlreadyReported.put(viewInit.getViewId(), new AtomicBoolean(false));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$2(TTILRumPerformanceEventListener tTILRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ComponentReadyForInteraction");
        ComponentReadyForInteraction componentReadyForInteraction = (ComponentReadyForInteraction) currentEvent;
        ViewTimeline viewTimeline = context.getViewTimeline();
        if (tTILRumPerformanceEventListener.isComponentDurationValid(context)) {
            tTILRumPerformanceEventListener.calculateAndReportComponentDuration(viewTimeline, componentReadyForInteraction);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$3(TTILRumPerformanceEventListener tTILRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getViewTimeline().getStateMachine().getOldState() == RumPerformanceState.INITIAL_LOAD && tTILRumPerformanceEventListener.isTimelineValidForTTIL(context)) {
            tTILRumPerformanceEventListener.calculateAndReportTTIL(context);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$4(TTILRumPerformanceEventListener tTILRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getViewTimeline().getStateMachine().getOldState() == RumPerformanceState.INITIAL_LOAD && tTILRumPerformanceEventListener.isTimelineValidForTTIL(context)) {
            tTILRumPerformanceEventListener.calculateAndReportTTIL(context);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$5(TTILRumPerformanceEventListener tTILRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getViewTimeline().getStateMachine().getOldState() == RumPerformanceState.INITIAL_LOAD && tTILRumPerformanceEventListener.isTimelineValidForTTIL(context)) {
            tTILRumPerformanceEventListener.calculateAndReportTTIL(context);
        }
        return Unit.f159932a;
    }

    private final boolean isComponentDurationValid(RumPerformanceEventContext context) {
        Object next;
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ComponentReadyForInteraction");
        ComponentReadyForInteraction componentReadyForInteraction = (ComponentReadyForInteraction) currentEvent;
        Boolean boolValueOf = null;
        if ((componentReadyForInteraction.getVisiblePercentage() > 0 ? componentReadyForInteraction : null) != null) {
            List<InterfaceC72669x> events = context.getViewTimeline().getEvents();
            ArrayList arrayList = new ArrayList();
            for (Object obj : events) {
                if (obj instanceof ComponentStart) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((ComponentStart) next).getComponentId(), componentReadyForInteraction.getComponentId())) {
                    break;
                }
            }
            ComponentStart componentStart = (ComponentStart) next;
            if (componentStart != null) {
                boolValueOf = Boolean.valueOf(componentReadyForInteraction.getTimestamp() > componentStart.getTimestamp());
            }
        }
        return BoolExtensionsKt.orFalse(boolValueOf);
    }

    private final boolean isTimelineValidForTTIL(RumPerformanceEventContext context) {
        Boolean boolValueOf;
        List<InterfaceC72669x> events = context.getViewTimeline().getEvents();
        ArrayList arrayList = new ArrayList();
        for (Object obj : events) {
            if (obj instanceof ViewInit) {
                arrayList.add(obj);
            }
        }
        final ViewInit viewInit = (ViewInit) CollectionsKt.m123306I0(arrayList);
        if (viewInit != null) {
            Sequence sequenceM130138r = SequencesKt___SequencesKt.m130138r(CollectionsKt.m123333h0(events), new Function1<Object, Boolean>() { // from class: com.expedia.performance.rum.listener.TTILRumPerformanceEventListener$isTimelineValidForTTIL$lambda$24$$inlined$filterIsInstance$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Object obj2) {
                    return Boolean.valueOf(obj2 instanceof ComponentStart);
                }
            });
            Intrinsics.m123813h(sequenceM130138r, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
            Set setM130132L = SequencesKt___SequencesKt.m130132L(SequencesKt___SequencesKt.m130121A(SequencesKt___SequencesKt.m130138r(sequenceM130138r, new Function1() { // from class: com.expedia.performance.rum.listener.g0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(TTILRumPerformanceEventListener.isTimelineValidForTTIL$lambda$24$lambda$19(viewInit, (ComponentStart) obj2));
                }
            }), new Function1() { // from class: com.expedia.performance.rum.listener.h0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return TTILRumPerformanceEventListener.isTimelineValidForTTIL$lambda$24$lambda$20((ComponentStart) obj2);
                }
            }));
            Sequence sequenceM130138r2 = SequencesKt___SequencesKt.m130138r(CollectionsKt.m123333h0(events), new Function1<Object, Boolean>() { // from class: com.expedia.performance.rum.listener.TTILRumPerformanceEventListener$isTimelineValidForTTIL$lambda$24$$inlined$filterIsInstance$2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Object obj2) {
                    return Boolean.valueOf(obj2 instanceof ComponentReadyForInteraction);
                }
            });
            Intrinsics.m123813h(sequenceM130138r2, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
            Set setM130132L2 = SequencesKt___SequencesKt.m130132L(SequencesKt___SequencesKt.m130121A(SequencesKt___SequencesKt.m130138r(SequencesKt___SequencesKt.m130138r(sequenceM130138r2, new Function1() { // from class: com.expedia.performance.rum.listener.i0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(TTILRumPerformanceEventListener.isTimelineValidForTTIL$lambda$24$lambda$21((ComponentReadyForInteraction) obj2));
                }
            }), new Function1() { // from class: com.expedia.performance.rum.listener.j0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(TTILRumPerformanceEventListener.isTimelineValidForTTIL$lambda$24$lambda$22(viewInit, (ComponentReadyForInteraction) obj2));
                }
            }), new Function1() { // from class: com.expedia.performance.rum.listener.k0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return TTILRumPerformanceEventListener.isTimelineValidForTTIL$lambda$24$lambda$23((ComponentReadyForInteraction) obj2);
                }
            }));
            boolValueOf = Boolean.valueOf(!setM130132L2.isEmpty() && setM130132L.containsAll(setM130132L2));
        } else {
            boolValueOf = null;
        }
        return BoolExtensionsKt.orFalse(boolValueOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isTimelineValidForTTIL$lambda$24$lambda$19(ViewInit viewInit, ComponentStart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTimestamp() > viewInit.getTimestamp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String isTimelineValidForTTIL$lambda$24$lambda$20(ComponentStart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getComponentId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isTimelineValidForTTIL$lambda$24$lambda$21(ComponentReadyForInteraction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getVisiblePercentage() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isTimelineValidForTTIL$lambda$24$lambda$22(ViewInit viewInit, ComponentReadyForInteraction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTimestamp() > viewInit.getTimestamp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String isTimelineValidForTTIL$lambda$24$lambda$23(ComponentReadyForInteraction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getComponentId();
    }

    @Override // com.expedia.performance.rum.listener.RumPerformanceEventListener
    @NotNull
    public String getMetricName() {
        return "ttil";
    }

    @NotNull
    public final ConcurrentHashMap<String, AtomicBoolean> isMetricAlreadyReported$PerformanceTracker_release() {
        return this.isMetricAlreadyReported;
    }

    @Override // com.expedia.performance.rum.listener.RumPerformanceEventListener
    public void onEvent(@NotNull RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getViewTimeline().getStateMachine().getLastTransitionValid()) {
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
}
