package com.expedia.cars.data.details;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/cars/data/details/CarDetailsMapBounds;", "", "northeast", "Lcom/expedia/cars/data/details/Coordinates;", "southwest", "<init>", "(Lcom/expedia/cars/data/details/Coordinates;Lcom/expedia/cars/data/details/Coordinates;)V", "getNortheast", "()Lcom/expedia/cars/data/details/Coordinates;", "getSouthwest", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CarDetailsMapBounds {
    public static final int $stable = 0;
    private final Coordinates northeast;
    private final Coordinates southwest;

    public CarDetailsMapBounds(Coordinates coordinates, Coordinates coordinates2) {
        this.northeast = coordinates;
        this.southwest = coordinates2;
    }

    public static /* synthetic */ CarDetailsMapBounds copy$default(CarDetailsMapBounds carDetailsMapBounds, Coordinates coordinates, Coordinates coordinates2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            coordinates = carDetailsMapBounds.northeast;
        }
        if ((i14 & 2) != 0) {
            coordinates2 = carDetailsMapBounds.southwest;
        }
        return carDetailsMapBounds.copy(coordinates, coordinates2);
    }

    /* renamed from: component1, reason: from getter */
    public final Coordinates getNortheast() {
        return this.northeast;
    }

    /* renamed from: component2, reason: from getter */
    public final Coordinates getSouthwest() {
        return this.southwest;
    }

    @NotNull
    public final CarDetailsMapBounds copy(Coordinates northeast, Coordinates southwest) {
        return new CarDetailsMapBounds(northeast, southwest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarDetailsMapBounds)) {
            return false;
        }
        CarDetailsMapBounds carDetailsMapBounds = (CarDetailsMapBounds) other;
        return Intrinsics.m123810e(this.northeast, carDetailsMapBounds.northeast) && Intrinsics.m123810e(this.southwest, carDetailsMapBounds.southwest);
    }

    public final Coordinates getNortheast() {
        return this.northeast;
    }

    public final Coordinates getSouthwest() {
        return this.southwest;
    }

    public int hashCode() {
        Coordinates coordinates = this.northeast;
        int iHashCode = (coordinates == null ? 0 : coordinates.hashCode()) * 31;
        Coordinates coordinates2 = this.southwest;
        return iHashCode + (coordinates2 != null ? coordinates2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarDetailsMapBounds(northeast=" + this.northeast + ", southwest=" + this.southwest + ")";
    }
}
