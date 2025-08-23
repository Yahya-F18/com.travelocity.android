package com.expedia.bookings.services.destination;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.TravelGuidePageContextInput;
import md0.uf0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationTravelGuideQueryParams.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/services/destination/DestinationTravelGuideQueryParams;", "", "Lmd0/uf0;", "policy", "Lmd0/lo3;", "pageContextInput", "<init>", "(Lmd0/uf0;Lmd0/lo3;)V", "component1", "()Lmd0/uf0;", "component2", "()Lmd0/lo3;", "copy", "(Lmd0/uf0;Lmd0/lo3;)Lcom/expedia/bookings/services/destination/DestinationTravelGuideQueryParams;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/uf0;", "getPolicy", "Lmd0/lo3;", "getPageContextInput", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DestinationTravelGuideQueryParams {
    private final TravelGuidePageContextInput pageContextInput;

    @NotNull
    private final uf0 policy;

    public DestinationTravelGuideQueryParams(@NotNull uf0 policy, TravelGuidePageContextInput travelGuidePageContextInput) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        this.policy = policy;
        this.pageContextInput = travelGuidePageContextInput;
    }

    public static /* synthetic */ DestinationTravelGuideQueryParams copy$default(DestinationTravelGuideQueryParams destinationTravelGuideQueryParams, uf0 uf0Var, TravelGuidePageContextInput travelGuidePageContextInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            uf0Var = destinationTravelGuideQueryParams.policy;
        }
        if ((i14 & 2) != 0) {
            travelGuidePageContextInput = destinationTravelGuideQueryParams.pageContextInput;
        }
        return destinationTravelGuideQueryParams.copy(uf0Var, travelGuidePageContextInput);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final uf0 getPolicy() {
        return this.policy;
    }

    /* renamed from: component2, reason: from getter */
    public final TravelGuidePageContextInput getPageContextInput() {
        return this.pageContextInput;
    }

    @NotNull
    public final DestinationTravelGuideQueryParams copy(@NotNull uf0 policy, TravelGuidePageContextInput pageContextInput) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        return new DestinationTravelGuideQueryParams(policy, pageContextInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationTravelGuideQueryParams)) {
            return false;
        }
        DestinationTravelGuideQueryParams destinationTravelGuideQueryParams = (DestinationTravelGuideQueryParams) other;
        return this.policy == destinationTravelGuideQueryParams.policy && Intrinsics.m123810e(this.pageContextInput, destinationTravelGuideQueryParams.pageContextInput);
    }

    public final TravelGuidePageContextInput getPageContextInput() {
        return this.pageContextInput;
    }

    @NotNull
    public final uf0 getPolicy() {
        return this.policy;
    }

    public int hashCode() {
        int iHashCode = this.policy.hashCode() * 31;
        TravelGuidePageContextInput travelGuidePageContextInput = this.pageContextInput;
        return iHashCode + (travelGuidePageContextInput == null ? 0 : travelGuidePageContextInput.hashCode());
    }

    @NotNull
    public String toString() {
        return "DestinationTravelGuideQueryParams(policy=" + this.policy + ", pageContextInput=" + this.pageContextInput + ")";
    }
}
