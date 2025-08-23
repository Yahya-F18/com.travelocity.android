package com.expedia.performance.analytics.collector.p136v2.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataStreamCollectorRequestV2.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorPerformanceMetricsV2;", "", "ntti", "", "ttil", "put", "<init>", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "getNtti", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getTtil", "getPut", "component1", "component2", "component3", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorPerformanceMetricsV2;", "equals", "", "other", "hashCode", "", "toString", "", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class DataStreamCollectorPerformanceMetricsV2 {
    private final Float ntti;
    private final Float put;
    private final Float ttil;

    public DataStreamCollectorPerformanceMetricsV2() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ DataStreamCollectorPerformanceMetricsV2 copy$default(DataStreamCollectorPerformanceMetricsV2 dataStreamCollectorPerformanceMetricsV2, Float f14, Float f15, Float f16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = dataStreamCollectorPerformanceMetricsV2.ntti;
        }
        if ((i14 & 2) != 0) {
            f15 = dataStreamCollectorPerformanceMetricsV2.ttil;
        }
        if ((i14 & 4) != 0) {
            f16 = dataStreamCollectorPerformanceMetricsV2.put;
        }
        return dataStreamCollectorPerformanceMetricsV2.copy(f14, f15, f16);
    }

    /* renamed from: component1, reason: from getter */
    public final Float getNtti() {
        return this.ntti;
    }

    /* renamed from: component2, reason: from getter */
    public final Float getTtil() {
        return this.ttil;
    }

    /* renamed from: component3, reason: from getter */
    public final Float getPut() {
        return this.put;
    }

    @NotNull
    public final DataStreamCollectorPerformanceMetricsV2 copy(Float ntti, Float ttil, Float put) {
        return new DataStreamCollectorPerformanceMetricsV2(ntti, ttil, put);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataStreamCollectorPerformanceMetricsV2)) {
            return false;
        }
        DataStreamCollectorPerformanceMetricsV2 dataStreamCollectorPerformanceMetricsV2 = (DataStreamCollectorPerformanceMetricsV2) other;
        return Intrinsics.m123810e(this.ntti, dataStreamCollectorPerformanceMetricsV2.ntti) && Intrinsics.m123810e(this.ttil, dataStreamCollectorPerformanceMetricsV2.ttil) && Intrinsics.m123810e(this.put, dataStreamCollectorPerformanceMetricsV2.put);
    }

    public final Float getNtti() {
        return this.ntti;
    }

    public final Float getPut() {
        return this.put;
    }

    public final Float getTtil() {
        return this.ttil;
    }

    public int hashCode() {
        Float f14 = this.ntti;
        int iHashCode = (f14 == null ? 0 : f14.hashCode()) * 31;
        Float f15 = this.ttil;
        int iHashCode2 = (iHashCode + (f15 == null ? 0 : f15.hashCode())) * 31;
        Float f16 = this.put;
        return iHashCode2 + (f16 != null ? f16.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DataStreamCollectorPerformanceMetricsV2(ntti=" + this.ntti + ", ttil=" + this.ttil + ", put=" + this.put + ")";
    }

    public DataStreamCollectorPerformanceMetricsV2(Float f14, Float f15, Float f16) {
        this.ntti = f14;
        this.ttil = f15;
        this.put = f16;
    }

    public /* synthetic */ DataStreamCollectorPerformanceMetricsV2(Float f14, Float f15, Float f16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : f14, (i14 & 2) != 0 ? null : f15, (i14 & 4) != 0 ? null : f16);
    }
}
