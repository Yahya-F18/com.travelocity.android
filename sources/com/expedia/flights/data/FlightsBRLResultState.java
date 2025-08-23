package com.expedia.flights.data;

import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z20.BrandResultsListingFlightsAdFragment;

/* compiled from: FlightsBRLResultState.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u0005\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u000f¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/flights/data/FlightsBRLResultState;", "", "Lz20/k0;", "flightsBrlFragment", "", "isBRLLoading", "", ReqResponseLog.KEY_TRACE_ID, "<init>", "(Lz20/k0;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Lz20/k0;", "component2", "()Ljava/lang/Boolean;", "component3", "()Ljava/lang/String;", "copy", "(Lz20/k0;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/expedia/flights/data/FlightsBRLResultState;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lz20/k0;", "getFlightsBrlFragment", "Ljava/lang/Boolean;", "Ljava/lang/String;", "getTraceId", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsBRLResultState {
    public static final int $stable = 0;
    private final BrandResultsListingFlightsAdFragment flightsBrlFragment;
    private final Boolean isBRLLoading;
    private final String traceId;

    public FlightsBRLResultState() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ FlightsBRLResultState copy$default(FlightsBRLResultState flightsBRLResultState, BrandResultsListingFlightsAdFragment brandResultsListingFlightsAdFragment, Boolean bool, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            brandResultsListingFlightsAdFragment = flightsBRLResultState.flightsBrlFragment;
        }
        if ((i14 & 2) != 0) {
            bool = flightsBRLResultState.isBRLLoading;
        }
        if ((i14 & 4) != 0) {
            str = flightsBRLResultState.traceId;
        }
        return flightsBRLResultState.copy(brandResultsListingFlightsAdFragment, bool, str);
    }

    /* renamed from: component1, reason: from getter */
    public final BrandResultsListingFlightsAdFragment getFlightsBrlFragment() {
        return this.flightsBrlFragment;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getIsBRLLoading() {
        return this.isBRLLoading;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTraceId() {
        return this.traceId;
    }

    @NotNull
    public final FlightsBRLResultState copy(BrandResultsListingFlightsAdFragment flightsBrlFragment, Boolean isBRLLoading, String traceId) {
        return new FlightsBRLResultState(flightsBrlFragment, isBRLLoading, traceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBRLResultState)) {
            return false;
        }
        FlightsBRLResultState flightsBRLResultState = (FlightsBRLResultState) other;
        return Intrinsics.m123810e(this.flightsBrlFragment, flightsBRLResultState.flightsBrlFragment) && Intrinsics.m123810e(this.isBRLLoading, flightsBRLResultState.isBRLLoading) && Intrinsics.m123810e(this.traceId, flightsBRLResultState.traceId);
    }

    public final BrandResultsListingFlightsAdFragment getFlightsBrlFragment() {
        return this.flightsBrlFragment;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public int hashCode() {
        BrandResultsListingFlightsAdFragment brandResultsListingFlightsAdFragment = this.flightsBrlFragment;
        int iHashCode = (brandResultsListingFlightsAdFragment == null ? 0 : brandResultsListingFlightsAdFragment.hashCode()) * 31;
        Boolean bool = this.isBRLLoading;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.traceId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final Boolean isBRLLoading() {
        return this.isBRLLoading;
    }

    @NotNull
    public String toString() {
        return "FlightsBRLResultState(flightsBrlFragment=" + this.flightsBrlFragment + ", isBRLLoading=" + this.isBRLLoading + ", traceId=" + this.traceId + ")";
    }

    public FlightsBRLResultState(BrandResultsListingFlightsAdFragment brandResultsListingFlightsAdFragment, Boolean bool, String str) {
        this.flightsBrlFragment = brandResultsListingFlightsAdFragment;
        this.isBRLLoading = bool;
        this.traceId = str;
    }

    public /* synthetic */ FlightsBRLResultState(BrandResultsListingFlightsAdFragment brandResultsListingFlightsAdFragment, Boolean bool, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : brandResultsListingFlightsAdFragment, (i14 & 2) != 0 ? null : bool, (i14 & 4) != 0 ? null : str);
    }
}
