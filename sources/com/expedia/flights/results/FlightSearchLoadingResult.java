package com.expedia.flights.results;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchLoadingResult.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/flights/results/FlightSearchLoadingResult;", "", "detailConfig", "Lcom/expedia/flights/results/Pagination;", "paginationConfig", "", "Lcom/expedia/flights/results/PaginationConfig;", "pendingLoadingSearchCacheHydration", "", "<init>", "(Lcom/expedia/flights/results/Pagination;Ljava/util/List;Z)V", "getDetailConfig", "()Lcom/expedia/flights/results/Pagination;", "getPaginationConfig", "()Ljava/util/List;", "getPendingLoadingSearchCacheHydration", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightSearchLoadingResult {
    public static final int $stable = 8;
    private final Pagination detailConfig;
    private final List<PaginationConfig> paginationConfig;
    private final boolean pendingLoadingSearchCacheHydration;

    public FlightSearchLoadingResult(Pagination pagination, List<PaginationConfig> list, boolean z14) {
        this.detailConfig = pagination;
        this.paginationConfig = list;
        this.pendingLoadingSearchCacheHydration = z14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlightSearchLoadingResult copy$default(FlightSearchLoadingResult flightSearchLoadingResult, Pagination pagination, List list, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            pagination = flightSearchLoadingResult.detailConfig;
        }
        if ((i14 & 2) != 0) {
            list = flightSearchLoadingResult.paginationConfig;
        }
        if ((i14 & 4) != 0) {
            z14 = flightSearchLoadingResult.pendingLoadingSearchCacheHydration;
        }
        return flightSearchLoadingResult.copy(pagination, list, z14);
    }

    /* renamed from: component1, reason: from getter */
    public final Pagination getDetailConfig() {
        return this.detailConfig;
    }

    public final List<PaginationConfig> component2() {
        return this.paginationConfig;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getPendingLoadingSearchCacheHydration() {
        return this.pendingLoadingSearchCacheHydration;
    }

    @NotNull
    public final FlightSearchLoadingResult copy(Pagination detailConfig, List<PaginationConfig> paginationConfig, boolean pendingLoadingSearchCacheHydration) {
        return new FlightSearchLoadingResult(detailConfig, paginationConfig, pendingLoadingSearchCacheHydration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightSearchLoadingResult)) {
            return false;
        }
        FlightSearchLoadingResult flightSearchLoadingResult = (FlightSearchLoadingResult) other;
        return Intrinsics.m123810e(this.detailConfig, flightSearchLoadingResult.detailConfig) && Intrinsics.m123810e(this.paginationConfig, flightSearchLoadingResult.paginationConfig) && this.pendingLoadingSearchCacheHydration == flightSearchLoadingResult.pendingLoadingSearchCacheHydration;
    }

    public final Pagination getDetailConfig() {
        return this.detailConfig;
    }

    public final List<PaginationConfig> getPaginationConfig() {
        return this.paginationConfig;
    }

    public final boolean getPendingLoadingSearchCacheHydration() {
        return this.pendingLoadingSearchCacheHydration;
    }

    public int hashCode() {
        Pagination pagination = this.detailConfig;
        int iHashCode = (pagination == null ? 0 : pagination.hashCode()) * 31;
        List<PaginationConfig> list = this.paginationConfig;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.pendingLoadingSearchCacheHydration);
    }

    @NotNull
    public String toString() {
        return "FlightSearchLoadingResult(detailConfig=" + this.detailConfig + ", paginationConfig=" + this.paginationConfig + ", pendingLoadingSearchCacheHydration=" + this.pendingLoadingSearchCacheHydration + ")";
    }

    public /* synthetic */ FlightSearchLoadingResult(Pagination pagination, List list, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : pagination, list, (i14 & 4) != 0 ? false : z14);
    }
}
