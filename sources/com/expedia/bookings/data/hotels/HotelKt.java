package com.expedia.bookings.data.hotels;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.PropertyTravelAdTrackingInfo;
import p497oy.TrackingInfo;

/* compiled from: Hotel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;", "Loy/tb;", "toPropertyTrackingInfo", "(Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;)Loy/tb;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HotelKt {
    @NotNull
    public static final TrackingInfo toPropertyTrackingInfo(@NotNull HotelTrackingInfo hotelTrackingInfo) {
        Intrinsics.checkNotNullParameter(hotelTrackingInfo, "<this>");
        return new TrackingInfo("", new PropertyTravelAdTrackingInfo(hotelTrackingInfo.getBeaconIssued(), hotelTrackingInfo.getCandidateHmGuid(), hotelTrackingInfo.getPosition(), hotelTrackingInfo.getRank(), hotelTrackingInfo.getSlots(), hotelTrackingInfo.getTestVersionOverride(), hotelTrackingInfo.getTrackingData()));
    }
}
