package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinFlight.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/FlightAmenityInfo;", "", "passengerMask", "", "Lcom/expedia/bookings/itin/tripstore/data/FlightAmenity;", "passengerTemperatureCheck", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getPassengerMask", "()Ljava/util/List;", "getPassengerTemperatureCheck", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FlightAmenityInfo {
    private final List<FlightAmenity> passengerMask;
    private final List<FlightAmenity> passengerTemperatureCheck;

    public FlightAmenityInfo(List<FlightAmenity> list, List<FlightAmenity> list2) {
        this.passengerMask = list;
        this.passengerTemperatureCheck = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlightAmenityInfo copy$default(FlightAmenityInfo flightAmenityInfo, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = flightAmenityInfo.passengerMask;
        }
        if ((i14 & 2) != 0) {
            list2 = flightAmenityInfo.passengerTemperatureCheck;
        }
        return flightAmenityInfo.copy(list, list2);
    }

    public final List<FlightAmenity> component1() {
        return this.passengerMask;
    }

    public final List<FlightAmenity> component2() {
        return this.passengerTemperatureCheck;
    }

    @NotNull
    public final FlightAmenityInfo copy(List<FlightAmenity> passengerMask, List<FlightAmenity> passengerTemperatureCheck) {
        return new FlightAmenityInfo(passengerMask, passengerTemperatureCheck);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightAmenityInfo)) {
            return false;
        }
        FlightAmenityInfo flightAmenityInfo = (FlightAmenityInfo) other;
        return Intrinsics.m123810e(this.passengerMask, flightAmenityInfo.passengerMask) && Intrinsics.m123810e(this.passengerTemperatureCheck, flightAmenityInfo.passengerTemperatureCheck);
    }

    public final List<FlightAmenity> getPassengerMask() {
        return this.passengerMask;
    }

    public final List<FlightAmenity> getPassengerTemperatureCheck() {
        return this.passengerTemperatureCheck;
    }

    public int hashCode() {
        List<FlightAmenity> list = this.passengerMask;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<FlightAmenity> list2 = this.passengerTemperatureCheck;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightAmenityInfo(passengerMask=" + this.passengerMask + ", passengerTemperatureCheck=" + this.passengerTemperatureCheck + ")";
    }
}
