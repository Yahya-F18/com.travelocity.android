package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.services.repo.GraphDataParser;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p703wg.RecentSearchesQuery;

/* compiled from: RecentSearchesQueryParser.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/RecentSearchesQueryParser;", "Lcom/expedia/bookings/services/repo/GraphDataParser;", "Lwg/w$b;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesFactory;", "recentSearchesFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesFactory;)V", "data", "parse", "(Lwg/w$b;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RecentSearchesQueryParser implements GraphDataParser<RecentSearchesQuery.Data, SDUITripsRecentSearches> {

    @NotNull
    private final SDUITripsRecentSearchesFactory recentSearchesFactory;

    public RecentSearchesQueryParser(@NotNull SDUITripsRecentSearchesFactory recentSearchesFactory) {
        Intrinsics.checkNotNullParameter(recentSearchesFactory, "recentSearchesFactory");
        this.recentSearchesFactory = recentSearchesFactory;
    }

    @Override // com.expedia.bookings.services.repo.GraphDataParser
    @NotNull
    public SDUITripsRecentSearches parse(@NotNull RecentSearchesQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return this.recentSearchesFactory.createRecentSearches(data.getTrips().getRecentSearches().getTripsRecentSearchesResponse());
    }
}
