package com.expedia.flights.rateDetails;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.FlightsAncillaryCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsRateDetailsViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/FlightsAncillaryCardInput;", "", "Lmd0/b01;", "flightsAncillaryCriteriaInput", "", "inlineErrorMessage", "<init>", "(Lmd0/b01;Ljava/lang/String;)V", "component1", "()Lmd0/b01;", "component2", "()Ljava/lang/String;", "copy", "(Lmd0/b01;Ljava/lang/String;)Lcom/expedia/flights/rateDetails/FlightsAncillaryCardInput;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/b01;", "getFlightsAncillaryCriteriaInput", "Ljava/lang/String;", "getInlineErrorMessage", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsAncillaryCardInput {
    public static final int $stable = 8;

    @NotNull
    private final FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput;
    private final String inlineErrorMessage;

    public FlightsAncillaryCardInput(@NotNull FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, String str) {
        Intrinsics.checkNotNullParameter(flightsAncillaryCriteriaInput, "flightsAncillaryCriteriaInput");
        this.flightsAncillaryCriteriaInput = flightsAncillaryCriteriaInput;
        this.inlineErrorMessage = str;
    }

    public static /* synthetic */ FlightsAncillaryCardInput copy$default(FlightsAncillaryCardInput flightsAncillaryCardInput, FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightsAncillaryCriteriaInput = flightsAncillaryCardInput.flightsAncillaryCriteriaInput;
        }
        if ((i14 & 2) != 0) {
            str = flightsAncillaryCardInput.inlineErrorMessage;
        }
        return flightsAncillaryCardInput.copy(flightsAncillaryCriteriaInput, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final FlightsAncillaryCriteriaInput getFlightsAncillaryCriteriaInput() {
        return this.flightsAncillaryCriteriaInput;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInlineErrorMessage() {
        return this.inlineErrorMessage;
    }

    @NotNull
    public final FlightsAncillaryCardInput copy(@NotNull FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, String inlineErrorMessage) {
        Intrinsics.checkNotNullParameter(flightsAncillaryCriteriaInput, "flightsAncillaryCriteriaInput");
        return new FlightsAncillaryCardInput(flightsAncillaryCriteriaInput, inlineErrorMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsAncillaryCardInput)) {
            return false;
        }
        FlightsAncillaryCardInput flightsAncillaryCardInput = (FlightsAncillaryCardInput) other;
        return Intrinsics.m123810e(this.flightsAncillaryCriteriaInput, flightsAncillaryCardInput.flightsAncillaryCriteriaInput) && Intrinsics.m123810e(this.inlineErrorMessage, flightsAncillaryCardInput.inlineErrorMessage);
    }

    @NotNull
    public final FlightsAncillaryCriteriaInput getFlightsAncillaryCriteriaInput() {
        return this.flightsAncillaryCriteriaInput;
    }

    public final String getInlineErrorMessage() {
        return this.inlineErrorMessage;
    }

    public int hashCode() {
        int iHashCode = this.flightsAncillaryCriteriaInput.hashCode() * 31;
        String str = this.inlineErrorMessage;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "FlightsAncillaryCardInput(flightsAncillaryCriteriaInput=" + this.flightsAncillaryCriteriaInput + ", inlineErrorMessage=" + this.inlineErrorMessage + ")";
    }

    public /* synthetic */ FlightsAncillaryCardInput(FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(flightsAncillaryCriteriaInput, (i14 & 2) != 0 ? null : str);
    }
}
