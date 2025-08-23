package com.expedia.bookingservicing.common.action;

import com.expedia.bookingservicing.cancelBooking.flight.data.BookingServicingTripData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.BookingChangeFlightInputType;

/* compiled from: BookingServicingAction.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u000f¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookingservicing/common/action/BookingServicingInputs;", "", "Lre/y;", "bookingChangeFlightInputType", "Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;", "flightSearchInputs", "Lcom/expedia/bookingservicing/cancelBooking/flight/data/BookingServicingTripData;", "tripData", "<init>", "(Lre/y;Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;Lcom/expedia/bookingservicing/cancelBooking/flight/data/BookingServicingTripData;)V", "component1", "()Lre/y;", "component2", "()Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;", "component3", "()Lcom/expedia/bookingservicing/cancelBooking/flight/data/BookingServicingTripData;", "copy", "(Lre/y;Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;Lcom/expedia/bookingservicing/cancelBooking/flight/data/BookingServicingTripData;)Lcom/expedia/bookingservicing/common/action/BookingServicingInputs;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lre/y;", "getBookingChangeFlightInputType", "Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;", "getFlightSearchInputs", "Lcom/expedia/bookingservicing/cancelBooking/flight/data/BookingServicingTripData;", "getTripData", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BookingServicingInputs {
    public static final int $stable = 8;
    private final BookingChangeFlightInputType bookingChangeFlightInputType;
    private final BookingServicingSearchInputs flightSearchInputs;
    private final BookingServicingTripData tripData;

    public BookingServicingInputs() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ BookingServicingInputs copy$default(BookingServicingInputs bookingServicingInputs, BookingChangeFlightInputType bookingChangeFlightInputType, BookingServicingSearchInputs bookingServicingSearchInputs, BookingServicingTripData bookingServicingTripData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bookingChangeFlightInputType = bookingServicingInputs.bookingChangeFlightInputType;
        }
        if ((i14 & 2) != 0) {
            bookingServicingSearchInputs = bookingServicingInputs.flightSearchInputs;
        }
        if ((i14 & 4) != 0) {
            bookingServicingTripData = bookingServicingInputs.tripData;
        }
        return bookingServicingInputs.copy(bookingChangeFlightInputType, bookingServicingSearchInputs, bookingServicingTripData);
    }

    /* renamed from: component1, reason: from getter */
    public final BookingChangeFlightInputType getBookingChangeFlightInputType() {
        return this.bookingChangeFlightInputType;
    }

    /* renamed from: component2, reason: from getter */
    public final BookingServicingSearchInputs getFlightSearchInputs() {
        return this.flightSearchInputs;
    }

    /* renamed from: component3, reason: from getter */
    public final BookingServicingTripData getTripData() {
        return this.tripData;
    }

    @NotNull
    public final BookingServicingInputs copy(BookingChangeFlightInputType bookingChangeFlightInputType, BookingServicingSearchInputs flightSearchInputs, BookingServicingTripData tripData) {
        return new BookingServicingInputs(bookingChangeFlightInputType, flightSearchInputs, tripData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingInputs)) {
            return false;
        }
        BookingServicingInputs bookingServicingInputs = (BookingServicingInputs) other;
        return Intrinsics.m123810e(this.bookingChangeFlightInputType, bookingServicingInputs.bookingChangeFlightInputType) && Intrinsics.m123810e(this.flightSearchInputs, bookingServicingInputs.flightSearchInputs) && Intrinsics.m123810e(this.tripData, bookingServicingInputs.tripData);
    }

    public final BookingChangeFlightInputType getBookingChangeFlightInputType() {
        return this.bookingChangeFlightInputType;
    }

    public final BookingServicingSearchInputs getFlightSearchInputs() {
        return this.flightSearchInputs;
    }

    public final BookingServicingTripData getTripData() {
        return this.tripData;
    }

    public int hashCode() {
        BookingChangeFlightInputType bookingChangeFlightInputType = this.bookingChangeFlightInputType;
        int iHashCode = (bookingChangeFlightInputType == null ? 0 : bookingChangeFlightInputType.hashCode()) * 31;
        BookingServicingSearchInputs bookingServicingSearchInputs = this.flightSearchInputs;
        int iHashCode2 = (iHashCode + (bookingServicingSearchInputs == null ? 0 : bookingServicingSearchInputs.hashCode())) * 31;
        BookingServicingTripData bookingServicingTripData = this.tripData;
        return iHashCode2 + (bookingServicingTripData != null ? bookingServicingTripData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingInputs(bookingChangeFlightInputType=" + this.bookingChangeFlightInputType + ", flightSearchInputs=" + this.flightSearchInputs + ", tripData=" + this.tripData + ")";
    }

    public BookingServicingInputs(BookingChangeFlightInputType bookingChangeFlightInputType, BookingServicingSearchInputs bookingServicingSearchInputs, BookingServicingTripData bookingServicingTripData) {
        this.bookingChangeFlightInputType = bookingChangeFlightInputType;
        this.flightSearchInputs = bookingServicingSearchInputs;
        this.tripData = bookingServicingTripData;
    }

    public /* synthetic */ BookingServicingInputs(BookingChangeFlightInputType bookingChangeFlightInputType, BookingServicingSearchInputs bookingServicingSearchInputs, BookingServicingTripData bookingServicingTripData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : bookingChangeFlightInputType, (i14 & 2) != 0 ? null : bookingServicingSearchInputs, (i14 & 4) != 0 ? null : bookingServicingTripData);
    }
}
