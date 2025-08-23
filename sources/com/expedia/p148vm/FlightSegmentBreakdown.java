package com.expedia.p148vm;

import com.expedia.bookings.data.flights.FlightLeg;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSegmentBreakdown.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\r¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/vm/FlightSegmentBreakdown;", "", "segment", "Lcom/expedia/bookings/data/flights/FlightLeg$FlightSegment;", "hasLayover", "", "showSeatClassAndBookingCode", "isBasicEconomy", "<init>", "(Lcom/expedia/bookings/data/flights/FlightLeg$FlightSegment;ZZZ)V", "getSegment", "()Lcom/expedia/bookings/data/flights/FlightLeg$FlightSegment;", "getHasLayover", "()Z", "getShowSeatClassAndBookingCode", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class FlightSegmentBreakdown {
    public static final int $stable = 8;
    private final boolean hasLayover;
    private final boolean isBasicEconomy;

    @NotNull
    private final FlightLeg.FlightSegment segment;
    private final boolean showSeatClassAndBookingCode;

    public FlightSegmentBreakdown(@NotNull FlightLeg.FlightSegment segment, boolean z14, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        this.segment = segment;
        this.hasLayover = z14;
        this.showSeatClassAndBookingCode = z15;
        this.isBasicEconomy = z16;
    }

    public static /* synthetic */ FlightSegmentBreakdown copy$default(FlightSegmentBreakdown flightSegmentBreakdown, FlightLeg.FlightSegment flightSegment, boolean z14, boolean z15, boolean z16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightSegment = flightSegmentBreakdown.segment;
        }
        if ((i14 & 2) != 0) {
            z14 = flightSegmentBreakdown.hasLayover;
        }
        if ((i14 & 4) != 0) {
            z15 = flightSegmentBreakdown.showSeatClassAndBookingCode;
        }
        if ((i14 & 8) != 0) {
            z16 = flightSegmentBreakdown.isBasicEconomy;
        }
        return flightSegmentBreakdown.copy(flightSegment, z14, z15, z16);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final FlightLeg.FlightSegment getSegment() {
        return this.segment;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getHasLayover() {
        return this.hasLayover;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getShowSeatClassAndBookingCode() {
        return this.showSeatClassAndBookingCode;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsBasicEconomy() {
        return this.isBasicEconomy;
    }

    @NotNull
    public final FlightSegmentBreakdown copy(@NotNull FlightLeg.FlightSegment segment, boolean hasLayover, boolean showSeatClassAndBookingCode, boolean isBasicEconomy) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        return new FlightSegmentBreakdown(segment, hasLayover, showSeatClassAndBookingCode, isBasicEconomy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightSegmentBreakdown)) {
            return false;
        }
        FlightSegmentBreakdown flightSegmentBreakdown = (FlightSegmentBreakdown) other;
        return Intrinsics.m123810e(this.segment, flightSegmentBreakdown.segment) && this.hasLayover == flightSegmentBreakdown.hasLayover && this.showSeatClassAndBookingCode == flightSegmentBreakdown.showSeatClassAndBookingCode && this.isBasicEconomy == flightSegmentBreakdown.isBasicEconomy;
    }

    public final boolean getHasLayover() {
        return this.hasLayover;
    }

    @NotNull
    public final FlightLeg.FlightSegment getSegment() {
        return this.segment;
    }

    public final boolean getShowSeatClassAndBookingCode() {
        return this.showSeatClassAndBookingCode;
    }

    public int hashCode() {
        return (((((this.segment.hashCode() * 31) + Boolean.hashCode(this.hasLayover)) * 31) + Boolean.hashCode(this.showSeatClassAndBookingCode)) * 31) + Boolean.hashCode(this.isBasicEconomy);
    }

    public final boolean isBasicEconomy() {
        return this.isBasicEconomy;
    }

    @NotNull
    public String toString() {
        return "FlightSegmentBreakdown(segment=" + this.segment + ", hasLayover=" + this.hasLayover + ", showSeatClassAndBookingCode=" + this.showSeatClassAndBookingCode + ", isBasicEconomy=" + this.isBasicEconomy + ")";
    }
}
