package com.expedia.bookings.data.flights;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightRecentSearch.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/FlightRecentSearch;", "Lcom/expedia/bookings/data/flights/RecentSearch;", "sourceAirportCode", "", "destinationAirportCode", "sourceSuggestion", "", "destinationSuggestion", "startDate", "endDate", "flightClass", "dateSearchedOn", "", "adultTravelerCount", "", "childTraveler", "isInfantInLap", "", "isRoundTrip", "<init>", "(Ljava/lang/String;Ljava/lang/String;[B[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;ZZ)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FlightRecentSearch extends RecentSearch {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightRecentSearch(@NotNull String sourceAirportCode, @NotNull String destinationAirportCode, @NotNull byte[] sourceSuggestion, @NotNull byte[] destinationSuggestion, @NotNull String startDate, @NotNull String endDate, @NotNull String flightClass, long j14, int i14, @NotNull String childTraveler, boolean z14, boolean z15) {
        super(sourceAirportCode, destinationAirportCode, sourceSuggestion, destinationSuggestion, startDate, endDate, flightClass, j14, i14, childTraveler, z14, z15);
        Intrinsics.checkNotNullParameter(sourceAirportCode, "sourceAirportCode");
        Intrinsics.checkNotNullParameter(destinationAirportCode, "destinationAirportCode");
        Intrinsics.checkNotNullParameter(sourceSuggestion, "sourceSuggestion");
        Intrinsics.checkNotNullParameter(destinationSuggestion, "destinationSuggestion");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(flightClass, "flightClass");
        Intrinsics.checkNotNullParameter(childTraveler, "childTraveler");
    }
}
