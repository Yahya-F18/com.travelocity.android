package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinFlight.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J&\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0002\u0010\u0007R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0004\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/FlightAction;", "", "isChangeable", "", "isCancellable", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/expedia/bookings/itin/tripstore/data/FlightAction;", "equals", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FlightAction {
    private final Boolean isCancellable;
    private final Boolean isChangeable;

    public FlightAction(Boolean bool, Boolean bool2) {
        this.isChangeable = bool;
        this.isCancellable = bool2;
    }

    public static /* synthetic */ FlightAction copy$default(FlightAction flightAction, Boolean bool, Boolean bool2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bool = flightAction.isChangeable;
        }
        if ((i14 & 2) != 0) {
            bool2 = flightAction.isCancellable;
        }
        return flightAction.copy(bool, bool2);
    }

    /* renamed from: component1, reason: from getter */
    public final Boolean getIsChangeable() {
        return this.isChangeable;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getIsCancellable() {
        return this.isCancellable;
    }

    @NotNull
    public final FlightAction copy(Boolean isChangeable, Boolean isCancellable) {
        return new FlightAction(isChangeable, isCancellable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightAction)) {
            return false;
        }
        FlightAction flightAction = (FlightAction) other;
        return Intrinsics.m123810e(this.isChangeable, flightAction.isChangeable) && Intrinsics.m123810e(this.isCancellable, flightAction.isCancellable);
    }

    public int hashCode() {
        Boolean bool = this.isChangeable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isCancellable;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final Boolean isCancellable() {
        return this.isCancellable;
    }

    public final Boolean isChangeable() {
        return this.isChangeable;
    }

    @NotNull
    public String toString() {
        return "FlightAction(isChangeable=" + this.isChangeable + ", isCancellable=" + this.isCancellable + ")";
    }
}
