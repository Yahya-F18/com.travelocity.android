package com.expedia.flights.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsCrossSellMessage;

/* compiled from: PackageCrossSellState.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/flights/data/PackageCrossSellState;", "", "Lwr/r5;", "action", "<init>", "(Lwr/r5;)V", "component1", "()Lwr/r5;", "copy", "(Lwr/r5;)Lcom/expedia/flights/data/PackageCrossSellState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lwr/r5;", "getAction", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PackageCrossSellState {
    public static final int $stable = 0;
    private final FlightsCrossSellMessage action;

    /* JADX WARN: Multi-variable type inference failed */
    public PackageCrossSellState() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PackageCrossSellState copy$default(PackageCrossSellState packageCrossSellState, FlightsCrossSellMessage flightsCrossSellMessage, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightsCrossSellMessage = packageCrossSellState.action;
        }
        return packageCrossSellState.copy(flightsCrossSellMessage);
    }

    /* renamed from: component1, reason: from getter */
    public final FlightsCrossSellMessage getAction() {
        return this.action;
    }

    @NotNull
    public final PackageCrossSellState copy(FlightsCrossSellMessage action) {
        return new PackageCrossSellState(action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PackageCrossSellState) && Intrinsics.m123810e(this.action, ((PackageCrossSellState) other).action);
    }

    public final FlightsCrossSellMessage getAction() {
        return this.action;
    }

    public int hashCode() {
        FlightsCrossSellMessage flightsCrossSellMessage = this.action;
        if (flightsCrossSellMessage == null) {
            return 0;
        }
        return flightsCrossSellMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "PackageCrossSellState(action=" + this.action + ")";
    }

    public PackageCrossSellState(FlightsCrossSellMessage flightsCrossSellMessage) {
        this.action = flightsCrossSellMessage;
    }

    public /* synthetic */ PackageCrossSellState(FlightsCrossSellMessage flightsCrossSellMessage, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : flightsCrossSellMessage);
    }
}
