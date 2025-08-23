package com.expedia.bookings.data.flights;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: RichContentFlightSearch.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContentFlightSearch;", "", "<init>", "()V", "tripType", "", "getTripType", "()Ljava/lang/String;", "setTripType", "(Ljava/lang/String;)V", "flightCriteria", "Lcom/expedia/bookings/data/flights/RichContentFlightCriteria;", "getFlightCriteria", "()Lcom/expedia/bookings/data/flights/RichContentFlightCriteria;", "setFlightCriteria", "(Lcom/expedia/bookings/data/flights/RichContentFlightCriteria;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RichContentFlightSearch {
    private RichContentFlightCriteria flightCriteria;

    @InterfaceC55851c("tripGeometry")
    @NotNull
    private String tripType = "";

    public final RichContentFlightCriteria getFlightCriteria() {
        return this.flightCriteria;
    }

    @NotNull
    public final String getTripType() {
        return this.tripType;
    }

    public final void setFlightCriteria(RichContentFlightCriteria richContentFlightCriteria) {
        this.flightCriteria = richContentFlightCriteria;
    }

    public final void setTripType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tripType = str;
    }
}
