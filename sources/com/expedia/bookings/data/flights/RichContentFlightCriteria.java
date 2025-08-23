package com.expedia.bookings.data.flights;

import kotlin.Metadata;
import np3.InterfaceC55851c;

/* compiled from: RichContentFlightCriteria.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContentFlightCriteria;", "", "<init>", "()V", "travelerDetail", "Lcom/expedia/bookings/data/flights/RichContentFlightTravelerDetail;", "getTravelerDetail", "()Lcom/expedia/bookings/data/flights/RichContentFlightTravelerDetail;", "setTravelerDetail", "(Lcom/expedia/bookings/data/flights/RichContentFlightTravelerDetail;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RichContentFlightCriteria {

    @InterfaceC55851c("airTravelerCategoryList")
    private RichContentFlightTravelerDetail travelerDetail;

    public final RichContentFlightTravelerDetail getTravelerDetail() {
        return this.travelerDetail;
    }

    public final void setTravelerDetail(RichContentFlightTravelerDetail richContentFlightTravelerDetail) {
        this.travelerDetail = richContentFlightTravelerDetail;
    }
}
