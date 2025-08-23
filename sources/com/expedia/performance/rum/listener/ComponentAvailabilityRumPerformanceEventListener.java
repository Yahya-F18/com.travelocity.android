package com.expedia.performance.rum.listener;

import com.expedia.performance.rum.listener.RumPerformanceEventListener;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import tj0.ComponentFailed;
import tj0.ComponentReadyForInteraction;
import tj0.ComponentStart;
import tj0.InterfaceC72669x;
import zg0.C87222a;
import zg0.EnumC87224c;
import zg0.EnumC87226e;

/* compiled from: ComponentAvailabilityRumPerformanceEventListener.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR4\u0010\r\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\f0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/performance/rum/listener/ComponentAvailabilityRumPerformanceEventListener;", "Lcom/expedia/performance/rum/listener/RumPerformanceEventListener;", "<init>", "()V", "Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;", "context", "", "onEvent", "(Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;)V", "", "Lkotlin/reflect/KClass;", "Ltj0/x;", "Lkotlin/Function1;", "eventHandlers", "Ljava/util/Map;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ComponentAvailabilityRumPerformanceEventListener implements RumPerformanceEventListener {

    @NotNull
    private final Map<KClass<? extends InterfaceC72669x>, Function1<RumPerformanceEventContext, Unit>> eventHandlers = C41077t.m123594n(TuplesKt.m122991a(Reflection.m123839c(ComponentStart.class), new Function1() { // from class: com.expedia.performance.rum.listener.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ComponentAvailabilityRumPerformanceEventListener.eventHandlers$lambda$0((RumPerformanceEventContext) obj);
        }
    }), TuplesKt.m122991a(Reflection.m123839c(ComponentReadyForInteraction.class), new Function1() { // from class: com.expedia.performance.rum.listener.b
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ComponentAvailabilityRumPerformanceEventListener.eventHandlers$lambda$1((RumPerformanceEventContext) obj);
        }
    }), TuplesKt.m122991a(Reflection.m123839c(ComponentFailed.class), new Function1() { // from class: com.expedia.performance.rum.listener.c
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ComponentAvailabilityRumPerformanceEventListener.eventHandlers$lambda$2((RumPerformanceEventContext) obj);
        }
    }));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$0(RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ComponentStart");
        ComponentStart componentStart = (ComponentStart) currentEvent;
        C87222a.m274016b(null, 1, null).mo171573y(EnumC87224c.CUSTOM, componentStart.getComponentId() + "-initialized", RumPerformanceEventListenerKt.getAllAttributes(componentStart, InterfaceC72669x.a.f293467g));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$1(RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ComponentReadyForInteraction");
        ComponentReadyForInteraction componentReadyForInteraction = (ComponentReadyForInteraction) currentEvent;
        C87222a.m274016b(null, 1, null).mo171573y(EnumC87224c.CUSTOM, componentReadyForInteraction.getComponentId() + "-presented", RumPerformanceEventListenerKt.getAllAttributes(componentReadyForInteraction, InterfaceC72669x.a.f293467g));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventHandlers$lambda$2(RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ComponentFailed");
        ComponentFailed componentFailed = (ComponentFailed) currentEvent;
        Map<String, ? extends Object> mapM123598r = C41077t.m123598r(RumPerformanceEventListenerKt.getAllAttributes(componentFailed, InterfaceC72669x.a.f293467g), TuplesKt.m122991a("componentId", componentFailed.getComponentId()));
        C87222a.m274016b(null, 1, null).mo171562b(componentFailed.getComponentId() + "-failed", EnumC87226e.SOURCE, componentFailed.getError(), mapM123598r);
        return Unit.f159932a;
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
