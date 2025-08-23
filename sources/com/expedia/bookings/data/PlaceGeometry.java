package com.expedia.bookings.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GooglePlacesResponse.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/data/PlaceGeometry;", "", "location", "Lcom/expedia/bookings/data/PlaceLocation;", "<init>", "(Lcom/expedia/bookings/data/PlaceLocation;)V", "getLocation", "()Lcom/expedia/bookings/data/PlaceLocation;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PlaceGeometry {

    @NotNull
    private final PlaceLocation location;

    public PlaceGeometry(@NotNull PlaceLocation location) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.location = location;
    }

    public static /* synthetic */ PlaceGeometry copy$default(PlaceGeometry placeGeometry, PlaceLocation placeLocation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            placeLocation = placeGeometry.location;
        }
        return placeGeometry.copy(placeLocation);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final PlaceLocation getLocation() {
        return this.location;
    }

    @NotNull
    public final PlaceGeometry copy(@NotNull PlaceLocation location) {
        Intrinsics.checkNotNullParameter(location, "location");
        return new PlaceGeometry(location);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PlaceGeometry) && Intrinsics.m123810e(this.location, ((PlaceGeometry) other).location);
    }

    @NotNull
    public final PlaceLocation getLocation() {
        return this.location;
    }

    public int hashCode() {
        return this.location.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlaceGeometry(location=" + this.location + ")";
    }
}
