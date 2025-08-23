package com.expedia.bookings.data.packages;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66281s2;

/* compiled from: MultiItemSearchContext.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00020/B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ:\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b-\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b.\u0010\u001b¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PrimaryCarSearchCriteria;", "", "Lcom/expedia/bookings/data/packages/CarRentalDateTime;", "dropOffDateTime", "Lcom/expedia/bookings/data/packages/CarRentalLocation;", "dropOffLocation", "pickUpDateTime", "pickUpLocation", "<init>", "(Lcom/expedia/bookings/data/packages/CarRentalDateTime;Lcom/expedia/bookings/data/packages/CarRentalLocation;Lcom/expedia/bookings/data/packages/CarRentalDateTime;Lcom/expedia/bookings/data/packages/CarRentalLocation;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/packages/CarRentalDateTime;Lcom/expedia/bookings/data/packages/CarRentalLocation;Lcom/expedia/bookings/data/packages/CarRentalDateTime;Lcom/expedia/bookings/data/packages/CarRentalLocation;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/packages/PrimaryCarSearchCriteria;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/packages/CarRentalDateTime;", "component2", "()Lcom/expedia/bookings/data/packages/CarRentalLocation;", "component3", "component4", "copy", "(Lcom/expedia/bookings/data/packages/CarRentalDateTime;Lcom/expedia/bookings/data/packages/CarRentalLocation;Lcom/expedia/bookings/data/packages/CarRentalDateTime;Lcom/expedia/bookings/data/packages/CarRentalLocation;)Lcom/expedia/bookings/data/packages/PrimaryCarSearchCriteria;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/packages/CarRentalDateTime;", "getDropOffDateTime", "Lcom/expedia/bookings/data/packages/CarRentalLocation;", "getDropOffLocation", "getPickUpDateTime", "getPickUpLocation", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class PrimaryCarSearchCriteria {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final CarRentalDateTime dropOffDateTime;
    private final CarRentalLocation dropOffLocation;

    @NotNull
    private final CarRentalDateTime pickUpDateTime;

    @NotNull
    private final CarRentalLocation pickUpLocation;

    /* compiled from: MultiItemSearchContext.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PrimaryCarSearchCriteria$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/packages/PrimaryCarSearchCriteria;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<PrimaryCarSearchCriteria> serializer() {
            return PrimaryCarSearchCriteria$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ PrimaryCarSearchCriteria(int i14, CarRentalDateTime carRentalDateTime, CarRentalLocation carRentalLocation, CarRentalDateTime carRentalDateTime2, CarRentalLocation carRentalLocation2, C66281s2 c66281s2) {
        if (15 != (i14 & 15)) {
            C66206d2.m207664a(i14, 15, PrimaryCarSearchCriteria$$serializer.INSTANCE.getDescriptor());
        }
        this.dropOffDateTime = carRentalDateTime;
        this.dropOffLocation = carRentalLocation;
        this.pickUpDateTime = carRentalDateTime2;
        this.pickUpLocation = carRentalLocation2;
    }

    public static /* synthetic */ PrimaryCarSearchCriteria copy$default(PrimaryCarSearchCriteria primaryCarSearchCriteria, CarRentalDateTime carRentalDateTime, CarRentalLocation carRentalLocation, CarRentalDateTime carRentalDateTime2, CarRentalLocation carRentalLocation2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            carRentalDateTime = primaryCarSearchCriteria.dropOffDateTime;
        }
        if ((i14 & 2) != 0) {
            carRentalLocation = primaryCarSearchCriteria.dropOffLocation;
        }
        if ((i14 & 4) != 0) {
            carRentalDateTime2 = primaryCarSearchCriteria.pickUpDateTime;
        }
        if ((i14 & 8) != 0) {
            carRentalLocation2 = primaryCarSearchCriteria.pickUpLocation;
        }
        return primaryCarSearchCriteria.copy(carRentalDateTime, carRentalLocation, carRentalDateTime2, carRentalLocation2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(PrimaryCarSearchCriteria self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        CarRentalDateTime$$serializer carRentalDateTime$$serializer = CarRentalDateTime$$serializer.INSTANCE;
        output.mo196976o(serialDesc, 0, carRentalDateTime$$serializer, self.dropOffDateTime);
        CarRentalLocation$$serializer carRentalLocation$$serializer = CarRentalLocation$$serializer.INSTANCE;
        output.mo196987z(serialDesc, 1, carRentalLocation$$serializer, self.dropOffLocation);
        output.mo196976o(serialDesc, 2, carRentalDateTime$$serializer, self.pickUpDateTime);
        output.mo196976o(serialDesc, 3, carRentalLocation$$serializer, self.pickUpLocation);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CarRentalDateTime getDropOffDateTime() {
        return this.dropOffDateTime;
    }

    /* renamed from: component2, reason: from getter */
    public final CarRentalLocation getDropOffLocation() {
        return this.dropOffLocation;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final CarRentalDateTime getPickUpDateTime() {
        return this.pickUpDateTime;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final CarRentalLocation getPickUpLocation() {
        return this.pickUpLocation;
    }

    @NotNull
    public final PrimaryCarSearchCriteria copy(@NotNull CarRentalDateTime dropOffDateTime, CarRentalLocation dropOffLocation, @NotNull CarRentalDateTime pickUpDateTime, @NotNull CarRentalLocation pickUpLocation) {
        Intrinsics.checkNotNullParameter(dropOffDateTime, "dropOffDateTime");
        Intrinsics.checkNotNullParameter(pickUpDateTime, "pickUpDateTime");
        Intrinsics.checkNotNullParameter(pickUpLocation, "pickUpLocation");
        return new PrimaryCarSearchCriteria(dropOffDateTime, dropOffLocation, pickUpDateTime, pickUpLocation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryCarSearchCriteria)) {
            return false;
        }
        PrimaryCarSearchCriteria primaryCarSearchCriteria = (PrimaryCarSearchCriteria) other;
        return Intrinsics.m123810e(this.dropOffDateTime, primaryCarSearchCriteria.dropOffDateTime) && Intrinsics.m123810e(this.dropOffLocation, primaryCarSearchCriteria.dropOffLocation) && Intrinsics.m123810e(this.pickUpDateTime, primaryCarSearchCriteria.pickUpDateTime) && Intrinsics.m123810e(this.pickUpLocation, primaryCarSearchCriteria.pickUpLocation);
    }

    @NotNull
    public final CarRentalDateTime getDropOffDateTime() {
        return this.dropOffDateTime;
    }

    public final CarRentalLocation getDropOffLocation() {
        return this.dropOffLocation;
    }

    @NotNull
    public final CarRentalDateTime getPickUpDateTime() {
        return this.pickUpDateTime;
    }

    @NotNull
    public final CarRentalLocation getPickUpLocation() {
        return this.pickUpLocation;
    }

    public int hashCode() {
        int iHashCode = this.dropOffDateTime.hashCode() * 31;
        CarRentalLocation carRentalLocation = this.dropOffLocation;
        return ((((iHashCode + (carRentalLocation == null ? 0 : carRentalLocation.hashCode())) * 31) + this.pickUpDateTime.hashCode()) * 31) + this.pickUpLocation.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrimaryCarSearchCriteria(dropOffDateTime=" + this.dropOffDateTime + ", dropOffLocation=" + this.dropOffLocation + ", pickUpDateTime=" + this.pickUpDateTime + ", pickUpLocation=" + this.pickUpLocation + ")";
    }

    public PrimaryCarSearchCriteria(@NotNull CarRentalDateTime dropOffDateTime, CarRentalLocation carRentalLocation, @NotNull CarRentalDateTime pickUpDateTime, @NotNull CarRentalLocation pickUpLocation) {
        Intrinsics.checkNotNullParameter(dropOffDateTime, "dropOffDateTime");
        Intrinsics.checkNotNullParameter(pickUpDateTime, "pickUpDateTime");
        Intrinsics.checkNotNullParameter(pickUpLocation, "pickUpLocation");
        this.dropOffDateTime = dropOffDateTime;
        this.dropOffLocation = carRentalLocation;
        this.pickUpDateTime = pickUpDateTime;
        this.pickUpLocation = pickUpLocation;
    }
}
