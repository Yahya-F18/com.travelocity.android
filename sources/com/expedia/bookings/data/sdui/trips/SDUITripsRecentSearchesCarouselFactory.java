package com.expedia.bookings.data.sdui.trips;

import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p703wg.RecentCarouselSearchesQuery;

/* compiled from: SDUITripsRecentSearchesCarouselFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesCarouselFactory;", "", "Lwg/v$c;", ReqResponseLog.KEY_RESPONSE, "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "createRecentSearchesCarousel", "(Lwg/v$c;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface SDUITripsRecentSearchesCarouselFactory {
    @NotNull
    SDUITripsRecentSearches createRecentSearchesCarousel(@NotNull RecentCarouselSearchesQuery.RecentSearches response);
}
