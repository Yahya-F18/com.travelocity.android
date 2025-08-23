package com.expedia.flights.rateDetails;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.i91;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsRateDetailsViewModelImpl.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ@\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001e\u0010\f¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/FlightDetailQueryParams;", "", "Lma/w0;", "Lmd0/i91;", "queryState", "Lmd0/x21;", "flightsDetailCriteria", "Lmd0/v21;", "flightsDetailComponentsCriteria", "<init>", "(Lma/w0;Lma/w0;Lma/w0;)V", "component1", "()Lma/w0;", "component2", "component3", "copy", "(Lma/w0;Lma/w0;Lma/w0;)Lcom/expedia/flights/rateDetails/FlightDetailQueryParams;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "getQueryState", "getFlightsDetailCriteria", "getFlightsDetailComponentsCriteria", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
final /* data */ class FlightDetailQueryParams {

    @NotNull
    private final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria;

    @NotNull
    private final AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria;

    @NotNull
    private final AbstractC46506w0<i91> queryState;

    public FlightDetailQueryParams() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlightDetailQueryParams copy$default(FlightDetailQueryParams flightDetailQueryParams, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = flightDetailQueryParams.queryState;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w02 = flightDetailQueryParams.flightsDetailCriteria;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w03 = flightDetailQueryParams.flightsDetailComponentsCriteria;
        }
        return flightDetailQueryParams.copy(abstractC46506w0, abstractC46506w02, abstractC46506w03);
    }

    @NotNull
    public final AbstractC46506w0<i91> component1() {
        return this.queryState;
    }

    @NotNull
    public final AbstractC46506w0<FlightsDetailCriteriaInput> component2() {
        return this.flightsDetailCriteria;
    }

    @NotNull
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> component3() {
        return this.flightsDetailComponentsCriteria;
    }

    @NotNull
    public final FlightDetailQueryParams copy(@NotNull AbstractC46506w0<? extends i91> queryState, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria) {
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        return new FlightDetailQueryParams(queryState, flightsDetailCriteria, flightsDetailComponentsCriteria);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightDetailQueryParams)) {
            return false;
        }
        FlightDetailQueryParams flightDetailQueryParams = (FlightDetailQueryParams) other;
        return Intrinsics.m123810e(this.queryState, flightDetailQueryParams.queryState) && Intrinsics.m123810e(this.flightsDetailCriteria, flightDetailQueryParams.flightsDetailCriteria) && Intrinsics.m123810e(this.flightsDetailComponentsCriteria, flightDetailQueryParams.flightsDetailComponentsCriteria);
    }

    @NotNull
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> getFlightsDetailComponentsCriteria() {
        return this.flightsDetailComponentsCriteria;
    }

    @NotNull
    public final AbstractC46506w0<FlightsDetailCriteriaInput> getFlightsDetailCriteria() {
        return this.flightsDetailCriteria;
    }

    @NotNull
    public final AbstractC46506w0<i91> getQueryState() {
        return this.queryState;
    }

    public int hashCode() {
        return (((this.queryState.hashCode() * 31) + this.flightsDetailCriteria.hashCode()) * 31) + this.flightsDetailComponentsCriteria.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightDetailQueryParams(queryState=" + this.queryState + ", flightsDetailCriteria=" + this.flightsDetailCriteria + ", flightsDetailComponentsCriteria=" + this.flightsDetailComponentsCriteria + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlightDetailQueryParams(@NotNull AbstractC46506w0<? extends i91> queryState, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria) {
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        this.queryState = queryState;
        this.flightsDetailCriteria = flightsDetailCriteria;
        this.flightsDetailComponentsCriteria = flightsDetailComponentsCriteria;
    }

    public /* synthetic */ FlightDetailQueryParams(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w03);
    }
}
