package com.expedia.bookings.services.destination;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.CostEstimatorInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripCostEstimatorQueryParams.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/services/destination/TripCostEstimatorQueryParams;", "", "Lmd0/q50;", "costEstimatorInput", "<init>", "(Lmd0/q50;)V", "component1", "()Lmd0/q50;", "copy", "(Lmd0/q50;)Lcom/expedia/bookings/services/destination/TripCostEstimatorQueryParams;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/q50;", "getCostEstimatorInput", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripCostEstimatorQueryParams {

    @NotNull
    private final CostEstimatorInput costEstimatorInput;

    public TripCostEstimatorQueryParams(@NotNull CostEstimatorInput costEstimatorInput) {
        Intrinsics.checkNotNullParameter(costEstimatorInput, "costEstimatorInput");
        this.costEstimatorInput = costEstimatorInput;
    }

    public static /* synthetic */ TripCostEstimatorQueryParams copy$default(TripCostEstimatorQueryParams tripCostEstimatorQueryParams, CostEstimatorInput q50Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            q50Var = tripCostEstimatorQueryParams.costEstimatorInput;
        }
        return tripCostEstimatorQueryParams.copy(q50Var);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CostEstimatorInput getCostEstimatorInput() {
        return this.costEstimatorInput;
    }

    @NotNull
    public final TripCostEstimatorQueryParams copy(@NotNull CostEstimatorInput costEstimatorInput) {
        Intrinsics.checkNotNullParameter(costEstimatorInput, "costEstimatorInput");
        return new TripCostEstimatorQueryParams(costEstimatorInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripCostEstimatorQueryParams) && Intrinsics.m123810e(this.costEstimatorInput, ((TripCostEstimatorQueryParams) other).costEstimatorInput);
    }

    @NotNull
    public final CostEstimatorInput getCostEstimatorInput() {
        return this.costEstimatorInput;
    }

    public int hashCode() {
        return this.costEstimatorInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripCostEstimatorQueryParams(costEstimatorInput=" + this.costEstimatorInput + ")";
    }
}
