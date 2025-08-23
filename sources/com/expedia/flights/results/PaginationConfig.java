package com.expedia.flights.results;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.b41;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchLoadingResult.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/flights/results/PaginationConfig;", "", "Lmd0/b41;", "faresSeparationType", "Lcom/expedia/flights/results/Pagination;", "pagination", "<init>", "(Lmd0/b41;Lcom/expedia/flights/results/Pagination;)V", "component1", "()Lmd0/b41;", "component2", "()Lcom/expedia/flights/results/Pagination;", "copy", "(Lmd0/b41;Lcom/expedia/flights/results/Pagination;)Lcom/expedia/flights/results/PaginationConfig;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/b41;", "getFaresSeparationType", "Lcom/expedia/flights/results/Pagination;", "getPagination", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PaginationConfig {
    public static final int $stable = 0;
    private final b41 faresSeparationType;

    @NotNull
    private final Pagination pagination;

    public PaginationConfig(b41 b41Var, @NotNull Pagination pagination) {
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        this.faresSeparationType = b41Var;
        this.pagination = pagination;
    }

    public static /* synthetic */ PaginationConfig copy$default(PaginationConfig paginationConfig, b41 b41Var, Pagination pagination, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            b41Var = paginationConfig.faresSeparationType;
        }
        if ((i14 & 2) != 0) {
            pagination = paginationConfig.pagination;
        }
        return paginationConfig.copy(b41Var, pagination);
    }

    /* renamed from: component1, reason: from getter */
    public final b41 getFaresSeparationType() {
        return this.faresSeparationType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Pagination getPagination() {
        return this.pagination;
    }

    @NotNull
    public final PaginationConfig copy(b41 faresSeparationType, @NotNull Pagination pagination) {
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        return new PaginationConfig(faresSeparationType, pagination);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaginationConfig)) {
            return false;
        }
        PaginationConfig paginationConfig = (PaginationConfig) other;
        return this.faresSeparationType == paginationConfig.faresSeparationType && Intrinsics.m123810e(this.pagination, paginationConfig.pagination);
    }

    public final b41 getFaresSeparationType() {
        return this.faresSeparationType;
    }

    @NotNull
    public final Pagination getPagination() {
        return this.pagination;
    }

    public int hashCode() {
        b41 b41Var = this.faresSeparationType;
        return ((b41Var == null ? 0 : b41Var.hashCode()) * 31) + this.pagination.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaginationConfig(faresSeparationType=" + this.faresSeparationType + ", pagination=" + this.pagination + ")";
    }
}
