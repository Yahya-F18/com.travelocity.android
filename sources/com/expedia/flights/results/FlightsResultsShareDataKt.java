package com.expedia.flights.results;

import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsResultsShareData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m122960d2 = {"toShareData", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData$FlightSearch;", "Lcom/expedia/flights/results/FlightsResultsShareData;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsResultsShareDataKt {
    @NotNull
    public static final ShareData.FlightSearch toShareData(@NotNull FlightsResultsShareData flightsResultsShareData) {
        Intrinsics.checkNotNullParameter(flightsResultsShareData, "<this>");
        return new ShareData.FlightSearch(flightsResultsShareData.getTitle(), flightsResultsShareData.getMessage(), flightsResultsShareData.getParams(), null, 8, null);
    }
}
