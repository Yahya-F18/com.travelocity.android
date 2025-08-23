package com.expedia.bookings.data.hotels;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import org.joda.time.ReadablePartial;

/* compiled from: Hotel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/ReservationDates;", "Ljava/io/Serializable;", "checkIn", "Lorg/joda/time/LocalDate;", "checkOut", "<init>", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "getCheckIn", "()Lorg/joda/time/LocalDate;", "getCheckOut", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final /* data */ class ReservationDates implements Serializable {

    @NotNull
    private final LocalDate checkIn;

    @NotNull
    private final LocalDate checkOut;

    public ReservationDates(@NotNull LocalDate checkIn, @NotNull LocalDate checkOut) {
        Intrinsics.checkNotNullParameter(checkIn, "checkIn");
        Intrinsics.checkNotNullParameter(checkOut, "checkOut");
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        if (checkIn.compareTo((ReadablePartial) checkOut) > 0) {
            throw new IllegalArgumentException("Check-in date must be before or equal to check-out date");
        }
    }

    public static /* synthetic */ ReservationDates copy$default(ReservationDates reservationDates, LocalDate localDate, LocalDate localDate2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            localDate = reservationDates.checkIn;
        }
        if ((i14 & 2) != 0) {
            localDate2 = reservationDates.checkOut;
        }
        return reservationDates.copy(localDate, localDate2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final LocalDate getCheckIn() {
        return this.checkIn;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final LocalDate getCheckOut() {
        return this.checkOut;
    }

    @NotNull
    public final ReservationDates copy(@NotNull LocalDate checkIn, @NotNull LocalDate checkOut) {
        Intrinsics.checkNotNullParameter(checkIn, "checkIn");
        Intrinsics.checkNotNullParameter(checkOut, "checkOut");
        return new ReservationDates(checkIn, checkOut);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservationDates)) {
            return false;
        }
        ReservationDates reservationDates = (ReservationDates) other;
        return Intrinsics.m123810e(this.checkIn, reservationDates.checkIn) && Intrinsics.m123810e(this.checkOut, reservationDates.checkOut);
    }

    @NotNull
    public final LocalDate getCheckIn() {
        return this.checkIn;
    }

    @NotNull
    public final LocalDate getCheckOut() {
        return this.checkOut;
    }

    public int hashCode() {
        return (this.checkIn.hashCode() * 31) + this.checkOut.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReservationDates(checkIn=" + this.checkIn + ", checkOut=" + this.checkOut + ")";
    }
}
