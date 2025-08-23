package com.expedia.legacy.data;

import com.expedia.bookings.data.flights.FlightTripDetails;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TermsAndConditionsCreateTripData.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/legacy/data/Evolable;", "", "isEvolable", "", "evolableUrls", "Lcom/expedia/bookings/data/flights/FlightTripDetails$FlightEvolable;", "<init>", "(ZLcom/expedia/bookings/data/flights/FlightTripDetails$FlightEvolable;)V", "()Z", "getEvolableUrls", "()Lcom/expedia/bookings/data/flights/FlightTripDetails$FlightEvolable;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Evolable {
    public static final int $stable = 8;
    private final FlightTripDetails.FlightEvolable evolableUrls;
    private final boolean isEvolable;

    public Evolable(boolean z14, FlightTripDetails.FlightEvolable flightEvolable) {
        this.isEvolable = z14;
        this.evolableUrls = flightEvolable;
    }

    public static /* synthetic */ Evolable copy$default(Evolable evolable, boolean z14, FlightTripDetails.FlightEvolable flightEvolable, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = evolable.isEvolable;
        }
        if ((i14 & 2) != 0) {
            flightEvolable = evolable.evolableUrls;
        }
        return evolable.copy(z14, flightEvolable);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsEvolable() {
        return this.isEvolable;
    }

    /* renamed from: component2, reason: from getter */
    public final FlightTripDetails.FlightEvolable getEvolableUrls() {
        return this.evolableUrls;
    }

    @NotNull
    public final Evolable copy(boolean isEvolable, FlightTripDetails.FlightEvolable evolableUrls) {
        return new Evolable(isEvolable, evolableUrls);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Evolable)) {
            return false;
        }
        Evolable evolable = (Evolable) other;
        return this.isEvolable == evolable.isEvolable && Intrinsics.m123810e(this.evolableUrls, evolable.evolableUrls);
    }

    public final FlightTripDetails.FlightEvolable getEvolableUrls() {
        return this.evolableUrls;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isEvolable) * 31;
        FlightTripDetails.FlightEvolable flightEvolable = this.evolableUrls;
        return iHashCode + (flightEvolable == null ? 0 : flightEvolable.hashCode());
    }

    public final boolean isEvolable() {
        return this.isEvolable;
    }

    @NotNull
    public String toString() {
        return "Evolable(isEvolable=" + this.isEvolable + ", evolableUrls=" + this.evolableUrls + ")";
    }
}
