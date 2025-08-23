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
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72669x;
import tj0.ViewInit;
import tj0.ViewUsable;

/* compiled from: PUTRumPerformanceEventListener.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR&\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R4\u0010\u001a\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u00190\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/performance/rum/listener/PUTRumPerformanceEventListener;", "Lcom/expedia/performance/rum/listener/RumPerformanceEventListener;", "", "Lcom/expedia/performance/rum/reportable/Reportable;", "reporters", "Lcom/expedia/performance/rum/traceable/Traceable;", "tracers", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;", "context", "", "onEvent", "(Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;)V", "Ljava/util/List;", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isMetricAlreadyReported", "Ljava/util/concurrent/ConcurrentHashMap;", "isMetricAlreadyReported$PerformanceTracker_release", "()Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlin/reflect/KClass;", "Ltj0/x;", "Lkotlin/Function1;", "eventHandlers", "Ljava/util/Map;", "getMetricName", "()Ljava/lang/String;", "metricName", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PUTRumPerformanceEventListener implements RumPerformanceEventListener {

    @NotNull
    private final Map<KClass<? extends InterfaceC72669x>, Function1<RumPerformanceEventContext, Unit>> eventHandlers;

    @NotNull
    private final ConcurrentHashMap<String, AtomicBoolean> isMetricAlreadyReported;

    @NotNull
    private final List<Reportable> reporters;

    @NotNull
    private final List<Traceable> tracers;

    /* JADX WARN: Multi-variable type inference failed */
    public PUTRumPerformanceEventListener(@NotNull List<? extends Reportable> reporters, @NotNull List<? extends Traceable> tracers) {
        Intrinsics.checkNotNullParameter(reporters, "reporters");
        Intrinsics.checkNotNullParameter(tracers, "tracers");
        this.reporters = reporters;
        this.tracers = tracers;
        this.isMetricAlreadyReported = new ConcurrentHashMap<>();
        this.eventHandlers = C41077t.m123594n(TuplesKt.m122991a(Reflection.m123839c(ViewInit.class), new Function1() { // from class: com.expedia.performance.rum.listener.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PUTRumPerformanceEventListener.eventHandlers$lambda$1(this.f54130d, (RumPerformanceEventContext) obj);
            }
        }), TuplesKt.m122991a(Reflection.m123839c(ViewUsable.class), new Function1() { // from class: com.expedia.performance.rum.listener.f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PUTRumPerformanceEventListener.eventHandlers$lambda$5(this.f54132d, (RumPerformanceEventContext) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$1(PUTRumPerformanceEventListener pUTRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ViewInit");
        ViewInit viewInit = (ViewInit) currentEvent;
        Iterator<T> it = pUTRumPerformanceEventListener.tracers.iterator();
        while (it.hasNext()) {
            Traceable.DefaultImpls.start$default((Traceable) it.next(), viewInit.getViewId(), null, viewInit.getViewName(), pUTRumPerformanceEventListener.getMetricName(), null, 18, null);
        }
        pUTRumPerformanceEventListener.isMetricAlreadyReported.put(viewInit.getViewId(), new AtomicBoolean(false));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$5(PUTRumPerformanceEventListener pUTRumPerformanceEventListener, RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ViewUsable");
        ViewUsable viewUsable = (ViewUsable) currentEvent;
        List<InterfaceC72669x> events = context.getViewTimeline().getEvents();
        ArrayList arrayList = new ArrayList();
        for (Object obj : events) {
            if (obj instanceof ViewInit) {
                arrayList.add(obj);
            }
        }
        ViewInit viewInit = (ViewInit) CollectionsKt.m123306I0(arrayList);
        if (viewInit != null) {
            AtomicBoolean atomicBoolean = pUTRumPerformanceEventListener.isMetricAlreadyReported.get(viewUsable.getViewId());
            if (atomicBoolean != null && !atomicBoolean.compareAndSet(false, true)) {
                return Unit.f159932a;
            }
            long timestamp = viewUsable.getTimestamp() - viewInit.getTimestamp();
            context.getMetricsCalculated().put(Metrics.PUT, Long.valueOf(timestamp));
            Iterator<T> it = pUTRumPerformanceEventListener.reporters.iterator();
            while (it.hasNext()) {
                ((Reportable) it.next()).report(new ReporterContext(viewInit.getViewId(), viewInit.getViewName(), pUTRumPerformanceEventListener.getMetricName(), Long.valueOf(timestamp), null, 16, null));
            }
            Iterator<T> it4 = pUTRumPerformanceEventListener.tracers.iterator();
            while (it4.hasNext()) {
                Traceable.DefaultImpls.stop$default((Traceable) it4.next(), viewUsable.getViewId(), null, pUTRumPerformanceEventListener.getMetricName(), null, false, 26, null);
            }
        }
        return Unit.f159932a;
    }

    @Override // com.expedia.performance.rum.listener.RumPerformanceEventListener
    @NotNull
    public String getMetricName() {
        return "put";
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
