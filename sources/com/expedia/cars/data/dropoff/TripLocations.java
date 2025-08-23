package com.expedia.cars.data.dropoff;

import com.expedia.cars.data.details.LocationInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DropOffSelection.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/cars/data/dropoff/TripLocations;", "", "dropOffLocation", "Lcom/expedia/cars/data/details/LocationInfo;", "pickUpLocation", "<init>", "(Lcom/expedia/cars/data/details/LocationInfo;Lcom/expedia/cars/data/details/LocationInfo;)V", "getDropOffLocation", "()Lcom/expedia/cars/data/details/LocationInfo;", "getPickUpLocation", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripLocations {
    public static final int $stable = 8;
    private final LocationInfo dropOffLocation;
    private final LocationInfo pickUpLocation;

    public TripLocations(LocationInfo locationInfo, LocationInfo locationInfo2) {
        this.dropOffLocation = locationInfo;
        this.pickUpLocation = locationInfo2;
    }

    public static /* synthetic */ TripLocations copy$default(TripLocations tripLocations, LocationInfo locationInfo, LocationInfo locationInfo2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            locationInfo = tripLocations.dropOffLocation;
        }
        if ((i14 & 2) != 0) {
            locationInfo2 = tripLocations.pickUpLocation;
        }
        return tripLocations.copy(locationInfo, locationInfo2);
    }

    /* renamed from: component1, reason: from getter */
    public final LocationInfo getDropOffLocation() {
        return this.dropOffLocation;
    }

    /* renamed from: component2, reason: from getter */
    public final LocationInfo getPickUpLocation() {
        return this.pickUpLocation;
    }

    @NotNull
    public final TripLocations copy(LocationInfo dropOffLocation, LocationInfo pickUpLocation) {
        return new TripLocations(dropOffLocation, pickUpLocation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripLocations)) {
            return false;
        }
        TripLocations tripLocations = (TripLocations) other;
        return Intrinsics.m123810e(this.dropOffLocation, tripLocations.dropOffLocation) && Intrinsics.m123810e(this.pickUpLocation, tripLocations.pickUpLocation);
    }

    public final LocationInfo getDropOffLocation() {
        return this.dropOffLocation;
    }

    public final LocationInfo getPickUpLocation() {
        return this.pickUpLocation;
    }

    public int hashCode() {
        LocationInfo locationInfo = this.dropOffLocation;
        int iHashCode = (locationInfo == null ? 0 : locationInfo.hashCode()) * 31;
        LocationInfo locationInfo2 = this.pickUpLocation;
        return iHashCode + (locationInfo2 != null ? locationInfo2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripLocations(dropOffLocation=" + this.dropOffLocation + ", pickUpLocation=" + this.pickUpLocation + ")";
    }
}
