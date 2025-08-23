package com.expedia.cars.data;

import com.expedia.cars.data.details.PickupRequirements;
import com.expedia.cars.data.details.RentalLocations;
import com.expedia.cars.utils.CarsKeyRentalPolicy;
import com.expedia.cars.utils.CarsMapOnPdp;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LocationDisplayConfig.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m122960d2 = {"Lcom/expedia/cars/data/LocationDisplayConfig;", "", "rentalLocation", "Lcom/expedia/cars/data/details/RentalLocations;", "pickupRequirements", "Lcom/expedia/cars/data/details/PickupRequirements;", "carsKeyRentalPolicy", "Lcom/expedia/cars/utils/CarsKeyRentalPolicy;", "showMapsOnPdp", "Lcom/expedia/cars/utils/CarsMapOnPdp;", "<init>", "(Lcom/expedia/cars/data/details/RentalLocations;Lcom/expedia/cars/data/details/PickupRequirements;Lcom/expedia/cars/utils/CarsKeyRentalPolicy;Lcom/expedia/cars/utils/CarsMapOnPdp;)V", "getRentalLocation", "()Lcom/expedia/cars/data/details/RentalLocations;", "getPickupRequirements", "()Lcom/expedia/cars/data/details/PickupRequirements;", "getCarsKeyRentalPolicy", "()Lcom/expedia/cars/utils/CarsKeyRentalPolicy;", "getShowMapsOnPdp", "()Lcom/expedia/cars/utils/CarsMapOnPdp;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LocationDisplayConfig {
    public static final int $stable = 0;

    @NotNull
    private final CarsKeyRentalPolicy carsKeyRentalPolicy;
    private final PickupRequirements pickupRequirements;

    @NotNull
    private final RentalLocations rentalLocation;

    @NotNull
    private final CarsMapOnPdp showMapsOnPdp;

    public LocationDisplayConfig(@NotNull RentalLocations rentalLocation, PickupRequirements pickupRequirements, @NotNull CarsKeyRentalPolicy carsKeyRentalPolicy, @NotNull CarsMapOnPdp showMapsOnPdp) {
        Intrinsics.checkNotNullParameter(rentalLocation, "rentalLocation");
        Intrinsics.checkNotNullParameter(carsKeyRentalPolicy, "carsKeyRentalPolicy");
        Intrinsics.checkNotNullParameter(showMapsOnPdp, "showMapsOnPdp");
        this.rentalLocation = rentalLocation;
        this.pickupRequirements = pickupRequirements;
        this.carsKeyRentalPolicy = carsKeyRentalPolicy;
        this.showMapsOnPdp = showMapsOnPdp;
    }

    public static /* synthetic */ LocationDisplayConfig copy$default(LocationDisplayConfig locationDisplayConfig, RentalLocations rentalLocations, PickupRequirements pickupRequirements, CarsKeyRentalPolicy carsKeyRentalPolicy, CarsMapOnPdp carsMapOnPdp, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            rentalLocations = locationDisplayConfig.rentalLocation;
        }
        if ((i14 & 2) != 0) {
            pickupRequirements = locationDisplayConfig.pickupRequirements;
        }
        if ((i14 & 4) != 0) {
            carsKeyRentalPolicy = locationDisplayConfig.carsKeyRentalPolicy;
        }
        if ((i14 & 8) != 0) {
            carsMapOnPdp = locationDisplayConfig.showMapsOnPdp;
        }
        return locationDisplayConfig.copy(rentalLocations, pickupRequirements, carsKeyRentalPolicy, carsMapOnPdp);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final RentalLocations getRentalLocation() {
        return this.rentalLocation;
    }

    /* renamed from: component2, reason: from getter */
    public final PickupRequirements getPickupRequirements() {
        return this.pickupRequirements;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final CarsKeyRentalPolicy getCarsKeyRentalPolicy() {
        return this.carsKeyRentalPolicy;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final CarsMapOnPdp getShowMapsOnPdp() {
        return this.showMapsOnPdp;
    }

    @NotNull
    public final LocationDisplayConfig copy(@NotNull RentalLocations rentalLocation, PickupRequirements pickupRequirements, @NotNull CarsKeyRentalPolicy carsKeyRentalPolicy, @NotNull CarsMapOnPdp showMapsOnPdp) {
        Intrinsics.checkNotNullParameter(rentalLocation, "rentalLocation");
        Intrinsics.checkNotNullParameter(carsKeyRentalPolicy, "carsKeyRentalPolicy");
        Intrinsics.checkNotNullParameter(showMapsOnPdp, "showMapsOnPdp");
        return new LocationDisplayConfig(rentalLocation, pickupRequirements, carsKeyRentalPolicy, showMapsOnPdp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationDisplayConfig)) {
            return false;
        }
        LocationDisplayConfig locationDisplayConfig = (LocationDisplayConfig) other;
        return Intrinsics.m123810e(this.rentalLocation, locationDisplayConfig.rentalLocation) && Intrinsics.m123810e(this.pickupRequirements, locationDisplayConfig.pickupRequirements) && this.carsKeyRentalPolicy == locationDisplayConfig.carsKeyRentalPolicy && this.showMapsOnPdp == locationDisplayConfig.showMapsOnPdp;
    }

    @NotNull
    public final CarsKeyRentalPolicy getCarsKeyRentalPolicy() {
        return this.carsKeyRentalPolicy;
    }

    public final PickupRequirements getPickupRequirements() {
        return this.pickupRequirements;
    }

    @NotNull
    public final RentalLocations getRentalLocation() {
        return this.rentalLocation;
    }

    @NotNull
    public final CarsMapOnPdp getShowMapsOnPdp() {
        return this.showMapsOnPdp;
    }

    public int hashCode() {
        int iHashCode = this.rentalLocation.hashCode() * 31;
        PickupRequirements pickupRequirements = this.pickupRequirements;
        return ((((iHashCode + (pickupRequirements == null ? 0 : pickupRequirements.hashCode())) * 31) + this.carsKeyRentalPolicy.hashCode()) * 31) + this.showMapsOnPdp.hashCode();
    }

    @NotNull
    public String toString() {
        return "LocationDisplayConfig(rentalLocation=" + this.rentalLocation + ", pickupRequirements=" + this.pickupRequirements + ", carsKeyRentalPolicy=" + this.carsKeyRentalPolicy + ", showMapsOnPdp=" + this.showMapsOnPdp + ")";
    }

    public /* synthetic */ LocationDisplayConfig(RentalLocations rentalLocations, PickupRequirements pickupRequirements, CarsKeyRentalPolicy carsKeyRentalPolicy, CarsMapOnPdp carsMapOnPdp, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(rentalLocations, pickupRequirements, (i14 & 4) != 0 ? CarsKeyRentalPolicy.NO_POLICY : carsKeyRentalPolicy, (i14 & 8) != 0 ? CarsMapOnPdp.DEFAULT : carsMapOnPdp);
    }
}
