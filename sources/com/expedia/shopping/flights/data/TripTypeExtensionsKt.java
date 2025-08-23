package com.expedia.shopping.flights.data;

import com.expedia.bookings.data.flights.FlightSearchParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripTypeExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0005"}, m122960d2 = {"isRoundTrip", "", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "isOneWay", "isMultiDest", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripTypeExtensionsKt {
    public static final boolean isMultiDest(@NotNull FlightSearchParams.TripType tripType) {
        Intrinsics.checkNotNullParameter(tripType, "<this>");
        return tripType == FlightSearchParams.TripType.MULTI_DEST;
    }

    public static final boolean isOneWay(@NotNull FlightSearchParams.TripType tripType) {
        Intrinsics.checkNotNullParameter(tripType, "<this>");
        return tripType == FlightSearchParams.TripType.ONE_WAY;
    }

    public static final boolean isRoundTrip(@NotNull FlightSearchParams.TripType tripType) {
        Intrinsics.checkNotNullParameter(tripType, "<this>");
        return tripType == FlightSearchParams.TripType.RETURN;
    }
}
