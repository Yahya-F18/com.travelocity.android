package com.expedia.flights.searchresults.domain;

import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchResultsScreenStates.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ0\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/flights/searchresults/domain/FlightSearchResultsScreenStates;", "", "Ln0/d3;", "Lcom/expedia/flights/searchresults/domain/FlightSearchResultState;", "uiState", "Lcom/expedia/flights/searchresults/domain/FlightSearchResultInput;", "inputState", "<init>", "(Ln0/d3;Ln0/d3;)V", "component1", "()Ln0/d3;", "component2", "copy", "(Ln0/d3;Ln0/d3;)Lcom/expedia/flights/searchresults/domain/FlightSearchResultsScreenStates;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ln0/d3;", "getUiState", "getInputState", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightSearchResultsScreenStates {
    public static final int $stable = 0;

    @NotNull
    private final InterfaceC53426d3<FlightSearchResultInput> inputState;

    @NotNull
    private final InterfaceC53426d3<FlightSearchResultState> uiState;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightSearchResultsScreenStates(@NotNull InterfaceC53426d3<? extends FlightSearchResultState> uiState, @NotNull InterfaceC53426d3<FlightSearchResultInput> inputState) {
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(inputState, "inputState");
        this.uiState = uiState;
        this.inputState = inputState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlightSearchResultsScreenStates copy$default(FlightSearchResultsScreenStates flightSearchResultsScreenStates, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC53426d3 = flightSearchResultsScreenStates.uiState;
        }
        if ((i14 & 2) != 0) {
            interfaceC53426d32 = flightSearchResultsScreenStates.inputState;
        }
        return flightSearchResultsScreenStates.copy(interfaceC53426d3, interfaceC53426d32);
    }

    @NotNull
    public final InterfaceC53426d3<FlightSearchResultState> component1() {
        return this.uiState;
    }

    @NotNull
    public final InterfaceC53426d3<FlightSearchResultInput> component2() {
        return this.inputState;
    }

    @NotNull
    public final FlightSearchResultsScreenStates copy(@NotNull InterfaceC53426d3<? extends FlightSearchResultState> uiState, @NotNull InterfaceC53426d3<FlightSearchResultInput> inputState) {
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(inputState, "inputState");
        return new FlightSearchResultsScreenStates(uiState, inputState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightSearchResultsScreenStates)) {
            return false;
        }
        FlightSearchResultsScreenStates flightSearchResultsScreenStates = (FlightSearchResultsScreenStates) other;
        return Intrinsics.m123810e(this.uiState, flightSearchResultsScreenStates.uiState) && Intrinsics.m123810e(this.inputState, flightSearchResultsScreenStates.inputState);
    }

    @NotNull
    public final InterfaceC53426d3<FlightSearchResultInput> getInputState() {
        return this.inputState;
    }

    @NotNull
    public final InterfaceC53426d3<FlightSearchResultState> getUiState() {
        return this.uiState;
    }

    public int hashCode() {
        return (this.uiState.hashCode() * 31) + this.inputState.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightSearchResultsScreenStates(uiState=" + this.uiState + ", inputState=" + this.inputState + ")";
    }
}
