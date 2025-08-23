package com.expedia.bookings.data.sdui;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.xr3;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66234j0;
import rw3.C66281s2;

/* compiled from: SDUIJourneyCriteria.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000298B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBM\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\"\u0010#JL\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b3\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00104\u001a\u0004\b5\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b7\u0010#¨\u0006:"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteria;", "", "Lcom/expedia/bookings/data/sdui/SDUIDateRange;", "dateRange", "Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaLocation;", "origin", "destination", "Lmd0/xr3;", "scheduleChangeStatus", "Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaTripsData;", "tripsData", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIDateRange;Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaLocation;Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaLocation;Lmd0/xr3;Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaTripsData;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIDateRange;Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaLocation;Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaLocation;Lmd0/xr3;Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaTripsData;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteria;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIDateRange;", "component2", "()Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaLocation;", "component3", "component4", "()Lmd0/xr3;", "component5", "()Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaTripsData;", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIDateRange;Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaLocation;Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaLocation;Lmd0/xr3;Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaTripsData;)Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteria;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIDateRange;", "getDateRange", "Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaLocation;", "getOrigin", "getDestination", "Lmd0/xr3;", "getScheduleChangeStatus", "Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaTripsData;", "getTripsData", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIJourneyCriteria {
    private final SDUIDateRange dateRange;
    private final SDUIJourneyCriteriaLocation destination;
    private final SDUIJourneyCriteriaLocation origin;
    private final xr3 scheduleChangeStatus;
    private final SDUIJourneyCriteriaTripsData tripsData;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, null, C66234j0.m207739b("com.bex.graphqlmodels.type.TripScheduleChangeStatus", xr3.values()), null};

    /* compiled from: SDUIJourneyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteria$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteria;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIJourneyCriteria> serializer() {
            return SDUIJourneyCriteria$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIJourneyCriteria(int i14, SDUIDateRange sDUIDateRange, SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocation, SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocation2, xr3 xr3Var, SDUIJourneyCriteriaTripsData sDUIJourneyCriteriaTripsData, C66281s2 c66281s2) {
        if (31 != (i14 & 31)) {
            C66206d2.m207664a(i14, 31, SDUIJourneyCriteria$$serializer.INSTANCE.getDescriptor());
        }
        this.dateRange = sDUIDateRange;
        this.origin = sDUIJourneyCriteriaLocation;
        this.destination = sDUIJourneyCriteriaLocation2;
        this.scheduleChangeStatus = xr3Var;
        this.tripsData = sDUIJourneyCriteriaTripsData;
    }

    public static /* synthetic */ SDUIJourneyCriteria copy$default(SDUIJourneyCriteria sDUIJourneyCriteria, SDUIDateRange sDUIDateRange, SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocation, SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocation2, xr3 xr3Var, SDUIJourneyCriteriaTripsData sDUIJourneyCriteriaTripsData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIDateRange = sDUIJourneyCriteria.dateRange;
        }
        if ((i14 & 2) != 0) {
            sDUIJourneyCriteriaLocation = sDUIJourneyCriteria.origin;
        }
        if ((i14 & 4) != 0) {
            sDUIJourneyCriteriaLocation2 = sDUIJourneyCriteria.destination;
        }
        if ((i14 & 8) != 0) {
            xr3Var = sDUIJourneyCriteria.scheduleChangeStatus;
        }
        if ((i14 & 16) != 0) {
            sDUIJourneyCriteriaTripsData = sDUIJourneyCriteria.tripsData;
        }
        SDUIJourneyCriteriaTripsData sDUIJourneyCriteriaTripsData2 = sDUIJourneyCriteriaTripsData;
        SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocation3 = sDUIJourneyCriteriaLocation2;
        return sDUIJourneyCriteria.copy(sDUIDateRange, sDUIJourneyCriteriaLocation, sDUIJourneyCriteriaLocation3, xr3Var, sDUIJourneyCriteriaTripsData2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIJourneyCriteria self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, SDUIDateRange$$serializer.INSTANCE, self.dateRange);
        SDUIJourneyCriteriaLocation$$serializer sDUIJourneyCriteriaLocation$$serializer = SDUIJourneyCriteriaLocation$$serializer.INSTANCE;
        output.mo196987z(serialDesc, 1, sDUIJourneyCriteriaLocation$$serializer, self.origin);
        output.mo196987z(serialDesc, 2, sDUIJourneyCriteriaLocation$$serializer, self.destination);
        output.mo196987z(serialDesc, 3, interfaceC56343dArr[3], self.scheduleChangeStatus);
        output.mo196987z(serialDesc, 4, SDUIJourneyCriteriaTripsData$$serializer.INSTANCE, self.tripsData);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUIDateRange getDateRange() {
        return this.dateRange;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIJourneyCriteriaLocation getOrigin() {
        return this.origin;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUIJourneyCriteriaLocation getDestination() {
        return this.destination;
    }

    /* renamed from: component4, reason: from getter */
    public final xr3 getScheduleChangeStatus() {
        return this.scheduleChangeStatus;
    }

    /* renamed from: component5, reason: from getter */
    public final SDUIJourneyCriteriaTripsData getTripsData() {
        return this.tripsData;
    }

    @NotNull
    public final SDUIJourneyCriteria copy(SDUIDateRange dateRange, SDUIJourneyCriteriaLocation origin, SDUIJourneyCriteriaLocation destination, xr3 scheduleChangeStatus, SDUIJourneyCriteriaTripsData tripsData) {
        return new SDUIJourneyCriteria(dateRange, origin, destination, scheduleChangeStatus, tripsData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIJourneyCriteria)) {
            return false;
        }
        SDUIJourneyCriteria sDUIJourneyCriteria = (SDUIJourneyCriteria) other;
        return Intrinsics.m123810e(this.dateRange, sDUIJourneyCriteria.dateRange) && Intrinsics.m123810e(this.origin, sDUIJourneyCriteria.origin) && Intrinsics.m123810e(this.destination, sDUIJourneyCriteria.destination) && this.scheduleChangeStatus == sDUIJourneyCriteria.scheduleChangeStatus && Intrinsics.m123810e(this.tripsData, sDUIJourneyCriteria.tripsData);
    }

    public final SDUIDateRange getDateRange() {
        return this.dateRange;
    }

    public final SDUIJourneyCriteriaLocation getDestination() {
        return this.destination;
    }

    public final SDUIJourneyCriteriaLocation getOrigin() {
        return this.origin;
    }

    public final xr3 getScheduleChangeStatus() {
        return this.scheduleChangeStatus;
    }

    public final SDUIJourneyCriteriaTripsData getTripsData() {
        return this.tripsData;
    }

    public int hashCode() {
        SDUIDateRange sDUIDateRange = this.dateRange;
        int iHashCode = (sDUIDateRange == null ? 0 : sDUIDateRange.hashCode()) * 31;
        SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocation = this.origin;
        int iHashCode2 = (iHashCode + (sDUIJourneyCriteriaLocation == null ? 0 : sDUIJourneyCriteriaLocation.hashCode())) * 31;
        SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocation2 = this.destination;
        int iHashCode3 = (iHashCode2 + (sDUIJourneyCriteriaLocation2 == null ? 0 : sDUIJourneyCriteriaLocation2.hashCode())) * 31;
        xr3 xr3Var = this.scheduleChangeStatus;
        int iHashCode4 = (iHashCode3 + (xr3Var == null ? 0 : xr3Var.hashCode())) * 31;
        SDUIJourneyCriteriaTripsData sDUIJourneyCriteriaTripsData = this.tripsData;
        return iHashCode4 + (sDUIJourneyCriteriaTripsData != null ? sDUIJourneyCriteriaTripsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIJourneyCriteria(dateRange=" + this.dateRange + ", origin=" + this.origin + ", destination=" + this.destination + ", scheduleChangeStatus=" + this.scheduleChangeStatus + ", tripsData=" + this.tripsData + ")";
    }

    public SDUIJourneyCriteria(SDUIDateRange sDUIDateRange, SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocation, SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocation2, xr3 xr3Var, SDUIJourneyCriteriaTripsData sDUIJourneyCriteriaTripsData) {
        this.dateRange = sDUIDateRange;
        this.origin = sDUIJourneyCriteriaLocation;
        this.destination = sDUIJourneyCriteriaLocation2;
        this.scheduleChangeStatus = xr3Var;
        this.tripsData = sDUIJourneyCriteriaTripsData;
    }
}
