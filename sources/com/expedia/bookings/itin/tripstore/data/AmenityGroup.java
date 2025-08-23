package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Amenities.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/AmenityGroup;", "", "notIncluded", "Lcom/expedia/bookings/itin/tripstore/data/AmenityList;", "included", "additionalFees", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/AmenityList;Lcom/expedia/bookings/itin/tripstore/data/AmenityList;Lcom/expedia/bookings/itin/tripstore/data/AmenityList;)V", "getNotIncluded", "()Lcom/expedia/bookings/itin/tripstore/data/AmenityList;", "getIncluded", "getAdditionalFees", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AmenityGroup {

    @NotNull
    private final AmenityList additionalFees;

    @NotNull
    private final AmenityList included;

    @NotNull
    private final AmenityList notIncluded;

    public AmenityGroup(@NotNull AmenityList notIncluded, @NotNull AmenityList included, @NotNull AmenityList additionalFees) {
        Intrinsics.checkNotNullParameter(notIncluded, "notIncluded");
        Intrinsics.checkNotNullParameter(included, "included");
        Intrinsics.checkNotNullParameter(additionalFees, "additionalFees");
        this.notIncluded = notIncluded;
        this.included = included;
        this.additionalFees = additionalFees;
    }

    public static /* synthetic */ AmenityGroup copy$default(AmenityGroup amenityGroup, AmenityList amenityList, AmenityList amenityList2, AmenityList amenityList3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            amenityList = amenityGroup.notIncluded;
        }
        if ((i14 & 2) != 0) {
            amenityList2 = amenityGroup.included;
        }
        if ((i14 & 4) != 0) {
            amenityList3 = amenityGroup.additionalFees;
        }
        return amenityGroup.copy(amenityList, amenityList2, amenityList3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final AmenityList getNotIncluded() {
        return this.notIncluded;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final AmenityList getIncluded() {
        return this.included;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final AmenityList getAdditionalFees() {
        return this.additionalFees;
    }

    @NotNull
    public final AmenityGroup copy(@NotNull AmenityList notIncluded, @NotNull AmenityList included, @NotNull AmenityList additionalFees) {
        Intrinsics.checkNotNullParameter(notIncluded, "notIncluded");
        Intrinsics.checkNotNullParameter(included, "included");
        Intrinsics.checkNotNullParameter(additionalFees, "additionalFees");
        return new AmenityGroup(notIncluded, included, additionalFees);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmenityGroup)) {
            return false;
        }
        AmenityGroup amenityGroup = (AmenityGroup) other;
        return Intrinsics.m123810e(this.notIncluded, amenityGroup.notIncluded) && Intrinsics.m123810e(this.included, amenityGroup.included) && Intrinsics.m123810e(this.additionalFees, amenityGroup.additionalFees);
    }

    @NotNull
    public final AmenityList getAdditionalFees() {
        return this.additionalFees;
    }

    @NotNull
    public final AmenityList getIncluded() {
        return this.included;
    }

    @NotNull
    public final AmenityList getNotIncluded() {
        return this.notIncluded;
    }

    public int hashCode() {
        return (((this.notIncluded.hashCode() * 31) + this.included.hashCode()) * 31) + this.additionalFees.hashCode();
    }

    @NotNull
    public String toString() {
        return "AmenityGroup(notIncluded=" + this.notIncluded + ", included=" + this.included + ", additionalFees=" + this.additionalFees + ")";
    }
}
