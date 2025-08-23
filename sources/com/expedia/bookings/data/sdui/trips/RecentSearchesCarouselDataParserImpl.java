package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p703wg.RecentCarouselSearchesQuery;

/* compiled from: RecentSearchesCarouselDataParser.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/RecentSearchesCarouselDataParserImpl;", "Lcom/expedia/bookings/data/sdui/trips/RecentSearchesCarouselDataParser;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesCarouselFactory;", "recentSearchesCarouselFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesCarouselFactory;)V", "Lwg/v$b;", "data", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "parse", "(Lwg/v$b;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesCarouselFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RecentSearchesCarouselDataParserImpl implements RecentSearchesCarouselDataParser {

    @NotNull
    private final SDUITripsRecentSearchesCarouselFactory recentSearchesCarouselFactory;

    public RecentSearchesCarouselDataParserImpl(@NotNull SDUITripsRecentSearchesCarouselFactory recentSearchesCarouselFactory) {
        Intrinsics.checkNotNullParameter(recentSearchesCarouselFactory, "recentSearchesCarouselFactory");
        this.recentSearchesCarouselFactory = recentSearchesCarouselFactory;
    }

    @Override // com.expedia.bookings.services.repo.GraphDataParser
    @NotNull
    public SDUITripsRecentSearches parse(@NotNull RecentCarouselSearchesQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return this.recentSearchesCarouselFactory.createRecentSearchesCarousel(data.getTrips().getRecentSearches());
    }
}
