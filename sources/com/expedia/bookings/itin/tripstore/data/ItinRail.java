package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinRail.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/ItinRail;", "Lcom/expedia/bookings/itin/tripstore/data/ItinProduct;", "uniqueID", "", "bookingStatus", "Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;", "startTime", "Lcom/expedia/bookings/itin/tripstore/data/ItinTime;", "endTime", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;Lcom/expedia/bookings/itin/tripstore/data/ItinTime;Lcom/expedia/bookings/itin/tripstore/data/ItinTime;)V", "getUniqueID", "()Ljava/lang/String;", "getBookingStatus", "()Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;", "getStartTime", "()Lcom/expedia/bookings/itin/tripstore/data/ItinTime;", "getEndTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ItinRail implements ItinProduct {

    @NotNull
    private final BookingStatus bookingStatus;
    private final ItinTime endTime;
    private final ItinTime startTime;
    private final String uniqueID;

    public ItinRail(String str, @NotNull BookingStatus bookingStatus, ItinTime itinTime, ItinTime itinTime2) {
        Intrinsics.checkNotNullParameter(bookingStatus, "bookingStatus");
        this.uniqueID = str;
        this.bookingStatus = bookingStatus;
        this.startTime = itinTime;
        this.endTime = itinTime2;
    }

    public static /* synthetic */ ItinRail copy$default(ItinRail itinRail, String str, BookingStatus bookingStatus, ItinTime itinTime, ItinTime itinTime2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = itinRail.uniqueID;
        }
        if ((i14 & 2) != 0) {
            bookingStatus = itinRail.bookingStatus;
        }
        if ((i14 & 4) != 0) {
            itinTime = itinRail.startTime;
        }
        if ((i14 & 8) != 0) {
            itinTime2 = itinRail.endTime;
        }
        return itinRail.copy(str, bookingStatus, itinTime, itinTime2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUniqueID() {
        return this.uniqueID;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final BookingStatus getBookingStatus() {
        return this.bookingStatus;
    }

    /* renamed from: component3, reason: from getter */
    public final ItinTime getStartTime() {
        return this.startTime;
    }

    /* renamed from: component4, reason: from getter */
    public final ItinTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final ItinRail copy(String uniqueID, @NotNull BookingStatus bookingStatus, ItinTime startTime, ItinTime endTime) {
        Intrinsics.checkNotNullParameter(bookingStatus, "bookingStatus");
        return new ItinRail(uniqueID, bookingStatus, startTime, endTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItinRail)) {
            return false;
        }
        ItinRail itinRail = (ItinRail) other;
        return Intrinsics.m123810e(this.uniqueID, itinRail.uniqueID) && this.bookingStatus == itinRail.bookingStatus && Intrinsics.m123810e(this.startTime, itinRail.startTime) && Intrinsics.m123810e(this.endTime, itinRail.endTime);
    }

    @NotNull
    public final BookingStatus getBookingStatus() {
        return this.bookingStatus;
    }

    @Override // com.expedia.bookings.itin.tripstore.data.ItinProduct
    public ItinTime getEndTime() {
        return this.endTime;
    }

    @Override // com.expedia.bookings.itin.tripstore.data.ItinProduct
    public ItinTime getStartTime() {
        return this.startTime;
    }

    @Override // com.expedia.bookings.itin.tripstore.data.ItinProduct
    public String getUniqueID() {
        return this.uniqueID;
    }

    public int hashCode() {
        String str = this.uniqueID;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.bookingStatus.hashCode()) * 31;
        ItinTime itinTime = this.startTime;
        int iHashCode2 = (iHashCode + (itinTime == null ? 0 : itinTime.hashCode())) * 31;
        ItinTime itinTime2 = this.endTime;
        return iHashCode2 + (itinTime2 != null ? itinTime2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ItinRail(uniqueID=" + this.uniqueID + ", bookingStatus=" + this.bookingStatus + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
    }
}
