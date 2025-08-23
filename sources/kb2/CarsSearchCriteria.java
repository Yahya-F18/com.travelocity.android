package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsSearchCriteria.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, m122960d2 = {"Lkb2/d;", "", "Lkb2/c;", "dropOffDateTime", "Lkb2/u;", "dropOffLocation", "pickUpDateTime", "pickUpLocation", "<init>", "(Lkb2/c;Lkb2/u;Lkb2/c;Lkb2/u;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkb2/c;", "()Lkb2/c;", "b", "Lkb2/u;", "()Lkb2/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "getPickUpLocation", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class CarsSearchCriteria {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final CarsDate dropOffDateTime;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Location dropOffLocation;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final CarsDate pickUpDateTime;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Location pickUpLocation;

    public CarsSearchCriteria(@NotNull CarsDate dropOffDateTime, Location location, @NotNull CarsDate pickUpDateTime, Location location2) {
        Intrinsics.checkNotNullParameter(dropOffDateTime, "dropOffDateTime");
        Intrinsics.checkNotNullParameter(pickUpDateTime, "pickUpDateTime");
        this.dropOffDateTime = dropOffDateTime;
        this.dropOffLocation = location;
        this.pickUpDateTime = pickUpDateTime;
        this.pickUpLocation = location2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CarsDate getDropOffDateTime() {
        return this.dropOffDateTime;
    }

    /* renamed from: b, reason: from getter */
    public final Location getDropOffLocation() {
        return this.dropOffLocation;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final CarsDate getPickUpDateTime() {
        return this.pickUpDateTime;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarsSearchCriteria)) {
            return false;
        }
        CarsSearchCriteria carsSearchCriteria = (CarsSearchCriteria) other;
        return Intrinsics.m123810e(this.dropOffDateTime, carsSearchCriteria.dropOffDateTime) && Intrinsics.m123810e(this.dropOffLocation, carsSearchCriteria.dropOffLocation) && Intrinsics.m123810e(this.pickUpDateTime, carsSearchCriteria.pickUpDateTime) && Intrinsics.m123810e(this.pickUpLocation, carsSearchCriteria.pickUpLocation);
    }

    public int hashCode() {
        int iHashCode = this.dropOffDateTime.hashCode() * 31;
        Location location = this.dropOffLocation;
        int iHashCode2 = (((iHashCode + (location == null ? 0 : location.hashCode())) * 31) + this.pickUpDateTime.hashCode()) * 31;
        Location location2 = this.pickUpLocation;
        return iHashCode2 + (location2 != null ? location2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarsSearchCriteria(dropOffDateTime=" + this.dropOffDateTime + ", dropOffLocation=" + this.dropOffLocation + ", pickUpDateTime=" + this.pickUpDateTime + ", pickUpLocation=" + this.pickUpLocation + ")";
    }
}
