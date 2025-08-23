package com.expedia.flights.fdo.domain;

import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.InsuranceCriteriaInput;
import md0.ShoppingContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDetailQueryParams.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0018\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0018\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019Jj\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00042\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0012R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0014R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b)\u0010\u0014R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b*\u0010\u0014R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b+\u0010\u0014R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010,\u001a\u0004\b\u000e\u0010\u0019¨\u0006-"}, m122960d2 = {"Lcom/expedia/flights/fdo/domain/FlightsDetailQueryParams;", "", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/v21;", "flightsDetailComponentsCriteria", "Lmd0/x21;", "flightsDetailCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/hq1;", "insuranceCriteria", "", "isPackagesUDP", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Z)V", "component1", "()Lmd0/u40;", "component2", "()Lma/w0;", "component3", "component4", "component5", "component6", "()Z", "copy", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Z)Lcom/expedia/flights/fdo/domain/FlightsDetailQueryParams;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lmd0/u40;", "getContext", "Lma/w0;", "getFlightsDetailComponentsCriteria", "getFlightsDetailCriteria", "getShoppingContext", "getInsuranceCriteria", "Z", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsDetailQueryParams {
    public static final int $stable = 8;

    @NotNull
    private final ContextInput context;

    @NotNull
    private final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria;

    @NotNull
    private final AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria;

    @NotNull
    private final AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria;
    private final boolean isPackagesUDP;

    @NotNull
    private final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    public FlightsDetailQueryParams(@NotNull ContextInput context, @NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria, boolean z14) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(insuranceCriteria, "insuranceCriteria");
        this.context = context;
        this.flightsDetailComponentsCriteria = flightsDetailComponentsCriteria;
        this.flightsDetailCriteria = flightsDetailCriteria;
        this.shoppingContext = shoppingContext;
        this.insuranceCriteria = insuranceCriteria;
        this.isPackagesUDP = z14;
    }

    public static /* synthetic */ FlightsDetailQueryParams copy$default(FlightsDetailQueryParams flightsDetailQueryParams, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = flightsDetailQueryParams.context;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = flightsDetailQueryParams.flightsDetailComponentsCriteria;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w02 = flightsDetailQueryParams.flightsDetailCriteria;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w03 = flightsDetailQueryParams.shoppingContext;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w04 = flightsDetailQueryParams.insuranceCriteria;
        }
        if ((i14 & 32) != 0) {
            z14 = flightsDetailQueryParams.isPackagesUDP;
        }
        AbstractC46506w0 abstractC46506w05 = abstractC46506w04;
        boolean z15 = z14;
        return flightsDetailQueryParams.copy(contextInput, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w05, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> component2() {
        return this.flightsDetailComponentsCriteria;
    }

    @NotNull
    public final AbstractC46506w0<FlightsDetailCriteriaInput> component3() {
        return this.flightsDetailCriteria;
    }

    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> component4() {
        return this.shoppingContext;
    }

    @NotNull
    public final AbstractC46506w0<InsuranceCriteriaInput> component5() {
        return this.insuranceCriteria;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsPackagesUDP() {
        return this.isPackagesUDP;
    }

    @NotNull
    public final FlightsDetailQueryParams copy(@NotNull ContextInput context, @NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria, boolean isPackagesUDP) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(insuranceCriteria, "insuranceCriteria");
        return new FlightsDetailQueryParams(context, flightsDetailComponentsCriteria, flightsDetailCriteria, shoppingContext, insuranceCriteria, isPackagesUDP);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsDetailQueryParams)) {
            return false;
        }
        FlightsDetailQueryParams flightsDetailQueryParams = (FlightsDetailQueryParams) other;
        return Intrinsics.m123810e(this.context, flightsDetailQueryParams.context) && Intrinsics.m123810e(this.flightsDetailComponentsCriteria, flightsDetailQueryParams.flightsDetailComponentsCriteria) && Intrinsics.m123810e(this.flightsDetailCriteria, flightsDetailQueryParams.flightsDetailCriteria) && Intrinsics.m123810e(this.shoppingContext, flightsDetailQueryParams.shoppingContext) && Intrinsics.m123810e(this.insuranceCriteria, flightsDetailQueryParams.insuranceCriteria) && this.isPackagesUDP == flightsDetailQueryParams.isPackagesUDP;
    }

    @NotNull
    public final ContextInput getContext() {
        return this.context;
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
    public final AbstractC46506w0<InsuranceCriteriaInput> getInsuranceCriteria() {
        return this.insuranceCriteria;
    }

    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> getShoppingContext() {
        return this.shoppingContext;
    }

    public int hashCode() {
        return (((((((((this.context.hashCode() * 31) + this.flightsDetailComponentsCriteria.hashCode()) * 31) + this.flightsDetailCriteria.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.insuranceCriteria.hashCode()) * 31) + Boolean.hashCode(this.isPackagesUDP);
    }

    public final boolean isPackagesUDP() {
        return this.isPackagesUDP;
    }

    @NotNull
    public String toString() {
        return "FlightsDetailQueryParams(context=" + this.context + ", flightsDetailComponentsCriteria=" + this.flightsDetailComponentsCriteria + ", flightsDetailCriteria=" + this.flightsDetailCriteria + ", shoppingContext=" + this.shoppingContext + ", insuranceCriteria=" + this.insuranceCriteria + ", isPackagesUDP=" + this.isPackagesUDP + ")";
    }

    public /* synthetic */ FlightsDetailQueryParams(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 32) != 0 ? false : z14);
    }
}
