package com.expedia.performance.analytics.collector.p134v1.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataStreamCollectorRequest.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/performance/analytics/collector/v1/model/DataStreamCollectorRequest;", "", "context", "Lcom/expedia/performance/analytics/collector/v1/model/DataStreamCollectorContext;", "metrics", "Lcom/expedia/performance/analytics/collector/v1/model/DataStreamCollectorPerformanceMetrics;", "<init>", "(Lcom/expedia/performance/analytics/collector/v1/model/DataStreamCollectorContext;Lcom/expedia/performance/analytics/collector/v1/model/DataStreamCollectorPerformanceMetrics;)V", "getContext", "()Lcom/expedia/performance/analytics/collector/v1/model/DataStreamCollectorContext;", "getMetrics", "()Lcom/expedia/performance/analytics/collector/v1/model/DataStreamCollectorPerformanceMetrics;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class DataStreamCollectorRequest {

    @NotNull
    private final DataStreamCollectorContext context;

    @NotNull
    private final DataStreamCollectorPerformanceMetrics metrics;

    public DataStreamCollectorRequest(@NotNull DataStreamCollectorContext context, @NotNull DataStreamCollectorPerformanceMetrics metrics) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        this.context = context;
        this.metrics = metrics;
    }

    public static /* synthetic */ DataStreamCollectorRequest copy$default(DataStreamCollectorRequest dataStreamCollectorRequest, DataStreamCollectorContext dataStreamCollectorContext, DataStreamCollectorPerformanceMetrics dataStreamCollectorPerformanceMetrics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dataStreamCollectorContext = dataStreamCollectorRequest.context;
        }
        if ((i14 & 2) != 0) {
            dataStreamCollectorPerformanceMetrics = dataStreamCollectorRequest.metrics;
        }
        return dataStreamCollectorRequest.copy(dataStreamCollectorContext, dataStreamCollectorPerformanceMetrics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DataStreamCollectorContext getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final DataStreamCollectorPerformanceMetrics getMetrics() {
        return this.metrics;
    }

    @NotNull
    public final DataStreamCollectorRequest copy(@NotNull DataStreamCollectorContext context, @NotNull DataStreamCollectorPerformanceMetrics metrics) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        return new DataStreamCollectorRequest(context, metrics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataStreamCollectorRequest)) {
            return false;
        }
        DataStreamCollectorRequest dataStreamCollectorRequest = (DataStreamCollectorRequest) other;
        return Intrinsics.m123810e(this.context, dataStreamCollectorRequest.context) && Intrinsics.m123810e(this.metrics, dataStreamCollectorRequest.metrics);
    }

    @NotNull
    public final DataStreamCollectorContext getContext() {
        return this.context;
    }

    @NotNull
    public final DataStreamCollectorPerformanceMetrics getMetrics() {
        return this.metrics;
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.metrics.hashCode();
    }

    @NotNull
    public String toString() {
        return "DataStreamCollectorRequest(context=" + this.context + ", metrics=" + this.metrics + ")";
    }
}
