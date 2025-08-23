package com.expedia.flights.flightsInfoSite.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.InsuranceCriteriaInput;
import md0.i91;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsInfoSiteQueryInput.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJP\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b \u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b!\u0010\u000eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b\"\u0010\u000e¨\u0006#"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInput;", "", "Lma/w0;", "Lmd0/i91;", "queryState", "Lmd0/x21;", "flightsDetailCriteria", "Lmd0/v21;", "flightsDetailComponentsCriteria", "Lmd0/hq1;", "insuranceCriteriaInput", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "component1", "()Lma/w0;", "component2", "component3", "component4", "copy", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;)Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInput;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "getQueryState", "getFlightsDetailCriteria", "getFlightsDetailComponentsCriteria", "getInsuranceCriteriaInput", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsInfoSiteQueryInput {
    public static final int $stable = 8;

    @NotNull
    private final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria;

    @NotNull
    private final AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria;

    @NotNull
    private final AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteriaInput;

    @NotNull
    private final AbstractC46506w0<i91> queryState;

    public FlightsInfoSiteQueryInput() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlightsInfoSiteQueryInput copy$default(FlightsInfoSiteQueryInput flightsInfoSiteQueryInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = flightsInfoSiteQueryInput.queryState;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w02 = flightsInfoSiteQueryInput.flightsDetailCriteria;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w03 = flightsInfoSiteQueryInput.flightsDetailComponentsCriteria;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w04 = flightsInfoSiteQueryInput.insuranceCriteriaInput;
        }
        return flightsInfoSiteQueryInput.copy(abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04);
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
    public final AbstractC46506w0<InsuranceCriteriaInput> component4() {
        return this.insuranceCriteriaInput;
    }

    @NotNull
    public final FlightsInfoSiteQueryInput copy(@NotNull AbstractC46506w0<? extends i91> queryState, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteriaInput) {
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(insuranceCriteriaInput, "insuranceCriteriaInput");
        return new FlightsInfoSiteQueryInput(queryState, flightsDetailCriteria, flightsDetailComponentsCriteria, insuranceCriteriaInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsInfoSiteQueryInput)) {
            return false;
        }
        FlightsInfoSiteQueryInput flightsInfoSiteQueryInput = (FlightsInfoSiteQueryInput) other;
        return Intrinsics.m123810e(this.queryState, flightsInfoSiteQueryInput.queryState) && Intrinsics.m123810e(this.flightsDetailCriteria, flightsInfoSiteQueryInput.flightsDetailCriteria) && Intrinsics.m123810e(this.flightsDetailComponentsCriteria, flightsInfoSiteQueryInput.flightsDetailComponentsCriteria) && Intrinsics.m123810e(this.insuranceCriteriaInput, flightsInfoSiteQueryInput.insuranceCriteriaInput);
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
    public final AbstractC46506w0<InsuranceCriteriaInput> getInsuranceCriteriaInput() {
        return this.insuranceCriteriaInput;
    }

    @NotNull
    public final AbstractC46506w0<i91> getQueryState() {
        return this.queryState;
    }

    public int hashCode() {
        return (((((this.queryState.hashCode() * 31) + this.flightsDetailCriteria.hashCode()) * 31) + this.flightsDetailComponentsCriteria.hashCode()) * 31) + this.insuranceCriteriaInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsInfoSiteQueryInput(queryState=" + this.queryState + ", flightsDetailCriteria=" + this.flightsDetailCriteria + ", flightsDetailComponentsCriteria=" + this.flightsDetailComponentsCriteria + ", insuranceCriteriaInput=" + this.insuranceCriteriaInput + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsInfoSiteQueryInput(@NotNull AbstractC46506w0<? extends i91> queryState, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteriaInput) {
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(insuranceCriteriaInput, "insuranceCriteriaInput");
        this.queryState = queryState;
        this.flightsDetailCriteria = flightsDetailCriteria;
        this.flightsDetailComponentsCriteria = flightsDetailComponentsCriteria;
        this.insuranceCriteriaInput = insuranceCriteriaInput;
    }

    public /* synthetic */ FlightsInfoSiteQueryInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w04);
    }
}
