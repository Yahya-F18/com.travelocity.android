package com.expedia.performance.rum.listener;

import com.expedia.performance.rum.validation.ViewTimeline;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72669x;

/* compiled from: RumPerformanceEventListener.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J:\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0011¨\u0006$"}, m122960d2 = {"Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;", "", "Ltj0/x;", "currentEvent", "Lcom/expedia/performance/rum/validation/ViewTimeline;", "viewTimeline", "", "Lcom/expedia/performance/rum/listener/Metrics;", "", "metricsCalculated", "<init>", "(Ltj0/x;Lcom/expedia/performance/rum/validation/ViewTimeline;Ljava/util/Map;)V", "component1", "()Ltj0/x;", "component2", "()Lcom/expedia/performance/rum/validation/ViewTimeline;", "component3", "()Ljava/util/Map;", "copy", "(Ltj0/x;Lcom/expedia/performance/rum/validation/ViewTimeline;Ljava/util/Map;)Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ltj0/x;", "getCurrentEvent", "Lcom/expedia/performance/rum/validation/ViewTimeline;", "getViewTimeline", "Ljava/util/Map;", "getMetricsCalculated", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class RumPerformanceEventContext {

    @NotNull
    private final InterfaceC72669x currentEvent;

    @NotNull
    private final Map<Metrics, Long> metricsCalculated;

    @NotNull
    private final ViewTimeline viewTimeline;

    public RumPerformanceEventContext(@NotNull InterfaceC72669x currentEvent, @NotNull ViewTimeline viewTimeline, @NotNull Map<Metrics, Long> metricsCalculated) {
        Intrinsics.checkNotNullParameter(currentEvent, "currentEvent");
        Intrinsics.checkNotNullParameter(viewTimeline, "viewTimeline");
        Intrinsics.checkNotNullParameter(metricsCalculated, "metricsCalculated");
        this.currentEvent = currentEvent;
        this.viewTimeline = viewTimeline;
        this.metricsCalculated = metricsCalculated;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RumPerformanceEventContext copy$default(RumPerformanceEventContext rumPerformanceEventContext, InterfaceC72669x interfaceC72669x, ViewTimeline viewTimeline, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC72669x = rumPerformanceEventContext.currentEvent;
        }
        if ((i14 & 2) != 0) {
            viewTimeline = rumPerformanceEventContext.viewTimeline;
        }
        if ((i14 & 4) != 0) {
            map = rumPerformanceEventContext.metricsCalculated;
        }
        return rumPerformanceEventContext.copy(interfaceC72669x, viewTimeline, map);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final InterfaceC72669x getCurrentEvent() {
        return this.currentEvent;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final ViewTimeline getViewTimeline() {
        return this.viewTimeline;
    }

    @NotNull
    public final Map<Metrics, Long> component3() {
        return this.metricsCalculated;
    }

    @NotNull
    public final RumPerformanceEventContext copy(@NotNull InterfaceC72669x currentEvent, @NotNull ViewTimeline viewTimeline, @NotNull Map<Metrics, Long> metricsCalculated) {
        Intrinsics.checkNotNullParameter(currentEvent, "currentEvent");
        Intrinsics.checkNotNullParameter(viewTimeline, "viewTimeline");
        Intrinsics.checkNotNullParameter(metricsCalculated, "metricsCalculated");
        return new RumPerformanceEventContext(currentEvent, viewTimeline, metricsCalculated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RumPerformanceEventContext)) {
            return false;
        }
        RumPerformanceEventContext rumPerformanceEventContext = (RumPerformanceEventContext) other;
        return Intrinsics.m123810e(this.currentEvent, rumPerformanceEventContext.currentEvent) && Intrinsics.m123810e(this.viewTimeline, rumPerformanceEventContext.viewTimeline) && Intrinsics.m123810e(this.metricsCalculated, rumPerformanceEventContext.metricsCalculated);
    }

    @NotNull
    public final InterfaceC72669x getCurrentEvent() {
        return this.currentEvent;
    }

    @NotNull
    public final Map<Metrics, Long> getMetricsCalculated() {
        return this.metricsCalculated;
    }

    @NotNull
    public final ViewTimeline getViewTimeline() {
        return this.viewTimeline;
    }

    public int hashCode() {
        return (((this.currentEvent.hashCode() * 31) + this.viewTimeline.hashCode()) * 31) + this.metricsCalculated.hashCode();
    }

    @NotNull
    public String toString() {
        return "RumPerformanceEventContext(currentEvent=" + this.currentEvent + ", viewTimeline=" + this.viewTimeline + ", metricsCalculated=" + this.metricsCalculated + ")";
    }

    public /* synthetic */ RumPerformanceEventContext(InterfaceC72669x interfaceC72669x, ViewTimeline viewTimeline, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC72669x, viewTimeline, (i14 & 4) != 0 ? Collections.synchronizedMap(new LinkedHashMap()) : map);
    }
}
