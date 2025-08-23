package com.expedia.cars.data.details;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.CarPickupRequirementDetailsForSupplier;
import tl.PickUpInstructions;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\\\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b \u0010\u001bJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b\u0005\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b*\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b.\u0010\u0019R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b0\u0010\u001bR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b2\u0010\u001d¨\u00063"}, m122960d2 = {"Lcom/expedia/cars/data/details/RentalLocations;", "", "Lcom/expedia/cars/data/details/Location;", "dropOffLocation", "", "isLocationDataMerged", "pickUpLocation", "Ltl/n9;", "pickUpLocationInstructions", "Ltl/k4;", "pickupRequirementDetailsForSupplier", "", "title", "Lcom/expedia/cars/data/details/PickupRequirements;", "pickupRequirements", "<init>", "(Lcom/expedia/cars/data/details/Location;ZLcom/expedia/cars/data/details/Location;Ltl/n9;Ltl/k4;Ljava/lang/String;Lcom/expedia/cars/data/details/PickupRequirements;)V", "component1", "()Lcom/expedia/cars/data/details/Location;", "component2", "()Z", "component3", "component4", "()Ltl/n9;", "component5", "()Ltl/k4;", "component6", "()Ljava/lang/String;", "component7", "()Lcom/expedia/cars/data/details/PickupRequirements;", "copy", "(Lcom/expedia/cars/data/details/Location;ZLcom/expedia/cars/data/details/Location;Ltl/n9;Ltl/k4;Ljava/lang/String;Lcom/expedia/cars/data/details/PickupRequirements;)Lcom/expedia/cars/data/details/RentalLocations;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/cars/data/details/Location;", "getDropOffLocation", "Z", "getPickUpLocation", "Ltl/n9;", "getPickUpLocationInstructions", "Ltl/k4;", "getPickupRequirementDetailsForSupplier", "Ljava/lang/String;", "getTitle", "Lcom/expedia/cars/data/details/PickupRequirements;", "getPickupRequirements", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class RentalLocations {
    public static final int $stable = 8;

    @NotNull
    private final Location dropOffLocation;
    private final boolean isLocationDataMerged;

    @NotNull
    private final Location pickUpLocation;
    private final PickUpInstructions pickUpLocationInstructions;
    private final CarPickupRequirementDetailsForSupplier pickupRequirementDetailsForSupplier;
    private final PickupRequirements pickupRequirements;

    @NotNull
    private final String title;

    public RentalLocations(@NotNull Location dropOffLocation, boolean z14, @NotNull Location pickUpLocation, PickUpInstructions pickUpInstructions, CarPickupRequirementDetailsForSupplier carPickupRequirementDetailsForSupplier, @NotNull String title, PickupRequirements pickupRequirements) {
        Intrinsics.checkNotNullParameter(dropOffLocation, "dropOffLocation");
        Intrinsics.checkNotNullParameter(pickUpLocation, "pickUpLocation");
        Intrinsics.checkNotNullParameter(title, "title");
        this.dropOffLocation = dropOffLocation;
        this.isLocationDataMerged = z14;
        this.pickUpLocation = pickUpLocation;
        this.pickUpLocationInstructions = pickUpInstructions;
        this.pickupRequirementDetailsForSupplier = carPickupRequirementDetailsForSupplier;
        this.title = title;
        this.pickupRequirements = pickupRequirements;
    }

    public static /* synthetic */ RentalLocations copy$default(RentalLocations rentalLocations, Location location, boolean z14, Location location2, PickUpInstructions pickUpInstructions, CarPickupRequirementDetailsForSupplier carPickupRequirementDetailsForSupplier, String str, PickupRequirements pickupRequirements, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            location = rentalLocations.dropOffLocation;
        }
        if ((i14 & 2) != 0) {
            z14 = rentalLocations.isLocationDataMerged;
        }
        if ((i14 & 4) != 0) {
            location2 = rentalLocations.pickUpLocation;
        }
        if ((i14 & 8) != 0) {
            pickUpInstructions = rentalLocations.pickUpLocationInstructions;
        }
        if ((i14 & 16) != 0) {
            carPickupRequirementDetailsForSupplier = rentalLocations.pickupRequirementDetailsForSupplier;
        }
        if ((i14 & 32) != 0) {
            str = rentalLocations.title;
        }
        if ((i14 & 64) != 0) {
            pickupRequirements = rentalLocations.pickupRequirements;
        }
        String str2 = str;
        PickupRequirements pickupRequirements2 = pickupRequirements;
        CarPickupRequirementDetailsForSupplier carPickupRequirementDetailsForSupplier2 = carPickupRequirementDetailsForSupplier;
        Location location3 = location2;
        return rentalLocations.copy(location, z14, location3, pickUpInstructions, carPickupRequirementDetailsForSupplier2, str2, pickupRequirements2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Location getDropOffLocation() {
        return this.dropOffLocation;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsLocationDataMerged() {
        return this.isLocationDataMerged;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Location getPickUpLocation() {
        return this.pickUpLocation;
    }

    /* renamed from: component4, reason: from getter */
    public final PickUpInstructions getPickUpLocationInstructions() {
        return this.pickUpLocationInstructions;
    }

    /* renamed from: component5, reason: from getter */
    public final CarPickupRequirementDetailsForSupplier getPickupRequirementDetailsForSupplier() {
        return this.pickupRequirementDetailsForSupplier;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component7, reason: from getter */
    public final PickupRequirements getPickupRequirements() {
        return this.pickupRequirements;
    }

    @NotNull
    public final RentalLocations copy(@NotNull Location dropOffLocation, boolean isLocationDataMerged, @NotNull Location pickUpLocation, PickUpInstructions pickUpLocationInstructions, CarPickupRequirementDetailsForSupplier pickupRequirementDetailsForSupplier, @NotNull String title, PickupRequirements pickupRequirements) {
        Intrinsics.checkNotNullParameter(dropOffLocation, "dropOffLocation");
        Intrinsics.checkNotNullParameter(pickUpLocation, "pickUpLocation");
        Intrinsics.checkNotNullParameter(title, "title");
        return new RentalLocations(dropOffLocation, isLocationDataMerged, pickUpLocation, pickUpLocationInstructions, pickupRequirementDetailsForSupplier, title, pickupRequirements);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RentalLocations)) {
            return false;
        }
        RentalLocations rentalLocations = (RentalLocations) other;
        return Intrinsics.m123810e(this.dropOffLocation, rentalLocations.dropOffLocation) && this.isLocationDataMerged == rentalLocations.isLocationDataMerged && Intrinsics.m123810e(this.pickUpLocation, rentalLocations.pickUpLocation) && Intrinsics.m123810e(this.pickUpLocationInstructions, rentalLocations.pickUpLocationInstructions) && Intrinsics.m123810e(this.pickupRequirementDetailsForSupplier, rentalLocations.pickupRequirementDetailsForSupplier) && Intrinsics.m123810e(this.title, rentalLocations.title) && Intrinsics.m123810e(this.pickupRequirements, rentalLocations.pickupRequirements);
    }

    @NotNull
    public final Location getDropOffLocation() {
        return this.dropOffLocation;
    }

    @NotNull
    public final Location getPickUpLocation() {
        return this.pickUpLocation;
    }

    public final PickUpInstructions getPickUpLocationInstructions() {
        return this.pickUpLocationInstructions;
    }

    public final CarPickupRequirementDetailsForSupplier getPickupRequirementDetailsForSupplier() {
        return this.pickupRequirementDetailsForSupplier;
    }

    public final PickupRequirements getPickupRequirements() {
        return this.pickupRequirements;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((this.dropOffLocation.hashCode() * 31) + Boolean.hashCode(this.isLocationDataMerged)) * 31) + this.pickUpLocation.hashCode()) * 31;
        PickUpInstructions pickUpInstructions = this.pickUpLocationInstructions;
        int iHashCode2 = (iHashCode + (pickUpInstructions == null ? 0 : pickUpInstructions.hashCode())) * 31;
        CarPickupRequirementDetailsForSupplier carPickupRequirementDetailsForSupplier = this.pickupRequirementDetailsForSupplier;
        int iHashCode3 = (((iHashCode2 + (carPickupRequirementDetailsForSupplier == null ? 0 : carPickupRequirementDetailsForSupplier.hashCode())) * 31) + this.title.hashCode()) * 31;
        PickupRequirements pickupRequirements = this.pickupRequirements;
        return iHashCode3 + (pickupRequirements != null ? pickupRequirements.hashCode() : 0);
    }

    public final boolean isLocationDataMerged() {
        return this.isLocationDataMerged;
    }

    @NotNull
    public String toString() {
        return "RentalLocations(dropOffLocation=" + this.dropOffLocation + ", isLocationDataMerged=" + this.isLocationDataMerged + ", pickUpLocation=" + this.pickUpLocation + ", pickUpLocationInstructions=" + this.pickUpLocationInstructions + ", pickupRequirementDetailsForSupplier=" + this.pickupRequirementDetailsForSupplier + ", title=" + this.title + ", pickupRequirements=" + this.pickupRequirements + ")";
    }
}
