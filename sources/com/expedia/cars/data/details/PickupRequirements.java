package com.expedia.cars.data.details;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J<\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b \u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011¨\u0006#"}, m122960d2 = {"Lcom/expedia/cars/data/details/PickupRequirements;", "", "", "title", "Lcom/expedia/cars/data/details/CardRequirement;", "licenseRequirement", "cardRequirement", "Ltl/j;", "pickUpRequirementAnalytics", "<init>", "(Ljava/lang/String;Lcom/expedia/cars/data/details/CardRequirement;Lcom/expedia/cars/data/details/CardRequirement;Ltl/j;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/cars/data/details/CardRequirement;", "component3", "component4", "()Ltl/j;", "copy", "(Ljava/lang/String;Lcom/expedia/cars/data/details/CardRequirement;Lcom/expedia/cars/data/details/CardRequirement;Ltl/j;)Lcom/expedia/cars/data/details/PickupRequirements;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "Lcom/expedia/cars/data/details/CardRequirement;", "getLicenseRequirement", "getCardRequirement", "Ltl/j;", "getPickUpRequirementAnalytics", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PickupRequirements {
    public static final int $stable = 8;
    private final CardRequirement cardRequirement;
    private final CardRequirement licenseRequirement;

    @NotNull
    private final CarAnalytics pickUpRequirementAnalytics;

    @NotNull
    private final String title;

    public PickupRequirements(@NotNull String title, CardRequirement cardRequirement, CardRequirement cardRequirement2, @NotNull CarAnalytics pickUpRequirementAnalytics) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pickUpRequirementAnalytics, "pickUpRequirementAnalytics");
        this.title = title;
        this.licenseRequirement = cardRequirement;
        this.cardRequirement = cardRequirement2;
        this.pickUpRequirementAnalytics = pickUpRequirementAnalytics;
    }

    public static /* synthetic */ PickupRequirements copy$default(PickupRequirements pickupRequirements, String str, CardRequirement cardRequirement, CardRequirement cardRequirement2, CarAnalytics carAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = pickupRequirements.title;
        }
        if ((i14 & 2) != 0) {
            cardRequirement = pickupRequirements.licenseRequirement;
        }
        if ((i14 & 4) != 0) {
            cardRequirement2 = pickupRequirements.cardRequirement;
        }
        if ((i14 & 8) != 0) {
            carAnalytics = pickupRequirements.pickUpRequirementAnalytics;
        }
        return pickupRequirements.copy(str, cardRequirement, cardRequirement2, carAnalytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final CardRequirement getLicenseRequirement() {
        return this.licenseRequirement;
    }

    /* renamed from: component3, reason: from getter */
    public final CardRequirement getCardRequirement() {
        return this.cardRequirement;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final CarAnalytics getPickUpRequirementAnalytics() {
        return this.pickUpRequirementAnalytics;
    }

    @NotNull
    public final PickupRequirements copy(@NotNull String title, CardRequirement licenseRequirement, CardRequirement cardRequirement, @NotNull CarAnalytics pickUpRequirementAnalytics) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pickUpRequirementAnalytics, "pickUpRequirementAnalytics");
        return new PickupRequirements(title, licenseRequirement, cardRequirement, pickUpRequirementAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupRequirements)) {
            return false;
        }
        PickupRequirements pickupRequirements = (PickupRequirements) other;
        return Intrinsics.m123810e(this.title, pickupRequirements.title) && Intrinsics.m123810e(this.licenseRequirement, pickupRequirements.licenseRequirement) && Intrinsics.m123810e(this.cardRequirement, pickupRequirements.cardRequirement) && Intrinsics.m123810e(this.pickUpRequirementAnalytics, pickupRequirements.pickUpRequirementAnalytics);
    }

    public final CardRequirement getCardRequirement() {
        return this.cardRequirement;
    }

    public final CardRequirement getLicenseRequirement() {
        return this.licenseRequirement;
    }

    @NotNull
    public final CarAnalytics getPickUpRequirementAnalytics() {
        return this.pickUpRequirementAnalytics;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        CardRequirement cardRequirement = this.licenseRequirement;
        int iHashCode2 = (iHashCode + (cardRequirement == null ? 0 : cardRequirement.hashCode())) * 31;
        CardRequirement cardRequirement2 = this.cardRequirement;
        return ((iHashCode2 + (cardRequirement2 != null ? cardRequirement2.hashCode() : 0)) * 31) + this.pickUpRequirementAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "PickupRequirements(title=" + this.title + ", licenseRequirement=" + this.licenseRequirement + ", cardRequirement=" + this.cardRequirement + ", pickUpRequirementAnalytics=" + this.pickUpRequirementAnalytics + ")";
    }
}
