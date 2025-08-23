package com.expedia.trips.provider;

import com.expedia.bookings.androidcommon.location.LocationProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsLocationProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/trips/provider/TripsLocationProvider;", "", "locationProvider", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/location/LocationProvider;)V", "getLocationProvider", "()Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class TripsLocationProvider {
    public static final int $stable = 8;

    @NotNull
    private final LocationProvider locationProvider;

    public TripsLocationProvider(@NotNull LocationProvider locationProvider) {
        Intrinsics.checkNotNullParameter(locationProvider, "locationProvider");
        this.locationProvider = locationProvider;
    }

    public static /* synthetic */ TripsLocationProvider copy$default(TripsLocationProvider tripsLocationProvider, LocationProvider locationProvider, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            locationProvider = tripsLocationProvider.locationProvider;
        }
        return tripsLocationProvider.copy(locationProvider);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final LocationProvider getLocationProvider() {
        return this.locationProvider;
    }

    @NotNull
    public final TripsLocationProvider copy(@NotNull LocationProvider locationProvider) {
        Intrinsics.checkNotNullParameter(locationProvider, "locationProvider");
        return new TripsLocationProvider(locationProvider);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripsLocationProvider) && Intrinsics.m123810e(this.locationProvider, ((TripsLocationProvider) other).locationProvider);
    }

    @NotNull
    public final LocationProvider getLocationProvider() {
        return this.locationProvider;
    }

    public int hashCode() {
        return this.locationProvider.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsLocationProvider(locationProvider=" + this.locationProvider + ")";
    }
}
