package com.expedia.performance.analytics.collector.p136v2.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataStreamCollectorRequestV2.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m122960d2 = {"Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorRequestV2;", "", "context", "Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorContextV2;", "metrics", "Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorPerformanceMetricsV2;", "deviceInformation", "Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorDeviceInformationV2;", "geolocation", "Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorPerformanceMetricsGeolocationV2;", "<init>", "(Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorContextV2;Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorPerformanceMetricsV2;Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorDeviceInformationV2;Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorPerformanceMetricsGeolocationV2;)V", "getContext", "()Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorContextV2;", "getMetrics", "()Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorPerformanceMetricsV2;", "getDeviceInformation", "()Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorDeviceInformationV2;", "getGeolocation", "()Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorPerformanceMetricsGeolocationV2;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class DataStreamCollectorRequestV2 {

    @NotNull
    private final DataStreamCollectorContextV2 context;

    @NotNull
    private final DataStreamCollectorDeviceInformationV2 deviceInformation;

    @NotNull
    private final DataStreamCollectorPerformanceMetricsGeolocationV2 geolocation;

    @NotNull
    private final DataStreamCollectorPerformanceMetricsV2 metrics;

    public DataStreamCollectorRequestV2(@NotNull DataStreamCollectorContextV2 context, @NotNull DataStreamCollectorPerformanceMetricsV2 metrics, @NotNull DataStreamCollectorDeviceInformationV2 deviceInformation, @NotNull DataStreamCollectorPerformanceMetricsGeolocationV2 geolocation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(deviceInformation, "deviceInformation");
        Intrinsics.checkNotNullParameter(geolocation, "geolocation");
        this.context = context;
        this.metrics = metrics;
        this.deviceInformation = deviceInformation;
        this.geolocation = geolocation;
    }

    public static /* synthetic */ DataStreamCollectorRequestV2 copy$default(DataStreamCollectorRequestV2 dataStreamCollectorRequestV2, DataStreamCollectorContextV2 dataStreamCollectorContextV2, DataStreamCollectorPerformanceMetricsV2 dataStreamCollectorPerformanceMetricsV2, DataStreamCollectorDeviceInformationV2 dataStreamCollectorDeviceInformationV2, DataStreamCollectorPerformanceMetricsGeolocationV2 dataStreamCollectorPerformanceMetricsGeolocationV2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dataStreamCollectorContextV2 = dataStreamCollectorRequestV2.context;
        }
        if ((i14 & 2) != 0) {
            dataStreamCollectorPerformanceMetricsV2 = dataStreamCollectorRequestV2.metrics;
        }
        if ((i14 & 4) != 0) {
            dataStreamCollectorDeviceInformationV2 = dataStreamCollectorRequestV2.deviceInformation;
        }
        if ((i14 & 8) != 0) {
            dataStreamCollectorPerformanceMetricsGeolocationV2 = dataStreamCollectorRequestV2.geolocation;
        }
        return dataStreamCollectorRequestV2.copy(dataStreamCollectorContextV2, dataStreamCollectorPerformanceMetricsV2, dataStreamCollectorDeviceInformationV2, dataStreamCollectorPerformanceMetricsGeolocationV2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DataStreamCollectorContextV2 getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final DataStreamCollectorPerformanceMetricsV2 getMetrics() {
        return this.metrics;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final DataStreamCollectorDeviceInformationV2 getDeviceInformation() {
        return this.deviceInformation;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final DataStreamCollectorPerformanceMetricsGeolocationV2 getGeolocation() {
        return this.geolocation;
    }

    @NotNull
    public final DataStreamCollectorRequestV2 copy(@NotNull DataStreamCollectorContextV2 context, @NotNull DataStreamCollectorPerformanceMetricsV2 metrics, @NotNull DataStreamCollectorDeviceInformationV2 deviceInformation, @NotNull DataStreamCollectorPerformanceMetricsGeolocationV2 geolocation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(deviceInformation, "deviceInformation");
        Intrinsics.checkNotNullParameter(geolocation, "geolocation");
        return new DataStreamCollectorRequestV2(context, metrics, deviceInformation, geolocation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataStreamCollectorRequestV2)) {
            return false;
        }
        DataStreamCollectorRequestV2 dataStreamCollectorRequestV2 = (DataStreamCollectorRequestV2) other;
        return Intrinsics.m123810e(this.context, dataStreamCollectorRequestV2.context) && Intrinsics.m123810e(this.metrics, dataStreamCollectorRequestV2.metrics) && Intrinsics.m123810e(this.deviceInformation, dataStreamCollectorRequestV2.deviceInformation) && Intrinsics.m123810e(this.geolocation, dataStreamCollectorRequestV2.geolocation);
    }

    @NotNull
    public final DataStreamCollectorContextV2 getContext() {
        return this.context;
    }

    @NotNull
    public final DataStreamCollectorDeviceInformationV2 getDeviceInformation() {
        return this.deviceInformation;
    }

    @NotNull
    public final DataStreamCollectorPerformanceMetricsGeolocationV2 getGeolocation() {
        return this.geolocation;
    }

    @NotNull
    public final DataStreamCollectorPerformanceMetricsV2 getMetrics() {
        return this.metrics;
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.metrics.hashCode()) * 31) + this.deviceInformation.hashCode()) * 31) + this.geolocation.hashCode();
    }

    @NotNull
    public String toString() {
        return "DataStreamCollectorRequestV2(context=" + this.context + ", metrics=" + this.metrics + ", deviceInformation=" + this.deviceInformation + ", geolocation=" + this.geolocation + ")";
    }
}
