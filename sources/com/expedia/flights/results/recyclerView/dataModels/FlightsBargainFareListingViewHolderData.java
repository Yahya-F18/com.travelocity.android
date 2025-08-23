package com.expedia.flights.results.recyclerView.dataModels;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsBargainFareOffer;

/* compiled from: FlightsBargainFareListingViewHolderData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ0\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u0005\u0010\f\"\u0004\b\u001d\u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/dataModels/FlightsBargainFareListingViewHolderData;", "", "Lwr/l3;", "flightsBargainFareOffer", "", "isExpanded", "isElementExpanded", "<init>", "(Lwr/l3;ZLjava/lang/Boolean;)V", "component1", "()Lwr/l3;", "component2", "()Z", "component3", "()Ljava/lang/Boolean;", "copy", "(Lwr/l3;ZLjava/lang/Boolean;)Lcom/expedia/flights/results/recyclerView/dataModels/FlightsBargainFareListingViewHolderData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lwr/l3;", "getFlightsBargainFareOffer", "Z", "setExpanded", "(Z)V", "Ljava/lang/Boolean;", "setElementExpanded", "(Ljava/lang/Boolean;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsBargainFareListingViewHolderData {
    public static final int $stable = 8;

    @NotNull
    private final FlightsBargainFareOffer flightsBargainFareOffer;
    private Boolean isElementExpanded;
    private boolean isExpanded;

    public FlightsBargainFareListingViewHolderData(@NotNull FlightsBargainFareOffer flightsBargainFareOffer, boolean z14, Boolean bool) {
        Intrinsics.checkNotNullParameter(flightsBargainFareOffer, "flightsBargainFareOffer");
        this.flightsBargainFareOffer = flightsBargainFareOffer;
        this.isExpanded = z14;
        this.isElementExpanded = bool;
    }

    public static /* synthetic */ FlightsBargainFareListingViewHolderData copy$default(FlightsBargainFareListingViewHolderData flightsBargainFareListingViewHolderData, FlightsBargainFareOffer flightsBargainFareOffer, boolean z14, Boolean bool, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightsBargainFareOffer = flightsBargainFareListingViewHolderData.flightsBargainFareOffer;
        }
        if ((i14 & 2) != 0) {
            z14 = flightsBargainFareListingViewHolderData.isExpanded;
        }
        if ((i14 & 4) != 0) {
            bool = flightsBargainFareListingViewHolderData.isElementExpanded;
        }
        return flightsBargainFareListingViewHolderData.copy(flightsBargainFareOffer, z14, bool);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final FlightsBargainFareOffer getFlightsBargainFareOffer() {
        return this.flightsBargainFareOffer;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    /* renamed from: component3, reason: from getter */
    public final Boolean getIsElementExpanded() {
        return this.isElementExpanded;
    }

    @NotNull
    public final FlightsBargainFareListingViewHolderData copy(@NotNull FlightsBargainFareOffer flightsBargainFareOffer, boolean isExpanded, Boolean isElementExpanded) {
        Intrinsics.checkNotNullParameter(flightsBargainFareOffer, "flightsBargainFareOffer");
        return new FlightsBargainFareListingViewHolderData(flightsBargainFareOffer, isExpanded, isElementExpanded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBargainFareListingViewHolderData)) {
            return false;
        }
        FlightsBargainFareListingViewHolderData flightsBargainFareListingViewHolderData = (FlightsBargainFareListingViewHolderData) other;
        return Intrinsics.m123810e(this.flightsBargainFareOffer, flightsBargainFareListingViewHolderData.flightsBargainFareOffer) && this.isExpanded == flightsBargainFareListingViewHolderData.isExpanded && Intrinsics.m123810e(this.isElementExpanded, flightsBargainFareListingViewHolderData.isElementExpanded);
    }

    @NotNull
    public final FlightsBargainFareOffer getFlightsBargainFareOffer() {
        return this.flightsBargainFareOffer;
    }

    public int hashCode() {
        int iHashCode = ((this.flightsBargainFareOffer.hashCode() * 31) + Boolean.hashCode(this.isExpanded)) * 31;
        Boolean bool = this.isElementExpanded;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final Boolean isElementExpanded() {
        return this.isElementExpanded;
    }

    public final boolean isExpanded() {
        return this.isExpanded;
    }

    public final void setElementExpanded(Boolean bool) {
        this.isElementExpanded = bool;
    }

    public final void setExpanded(boolean z14) {
        this.isExpanded = z14;
    }

    @NotNull
    public String toString() {
        return "FlightsBargainFareListingViewHolderData(flightsBargainFareOffer=" + this.flightsBargainFareOffer + ", isExpanded=" + this.isExpanded + ", isElementExpanded=" + this.isElementExpanded + ")";
    }

    public /* synthetic */ FlightsBargainFareListingViewHolderData(FlightsBargainFareOffer flightsBargainFareOffer, boolean z14, Boolean bool, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(flightsBargainFareOffer, z14, (i14 & 4) != 0 ? null : bool);
    }
}
