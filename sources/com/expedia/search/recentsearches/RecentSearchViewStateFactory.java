package com.expedia.search.recentsearches;

import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearches;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearchesSuccess;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.search.p141vo.RecentSearchViewState;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchViewStateFactory.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/search/recentsearches/RecentSearchViewStateFactory;", "", "createViewState", "Lcom/expedia/search/vo/RecentSearchViewState;", "loadStatus", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "recentSearches", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesSuccess;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface RecentSearchViewStateFactory {
    @NotNull
    RecentSearchViewState createViewState(@NotNull EGResult<? extends SDUITripsRecentSearches> loadStatus, SDUITripsRecentSearchesSuccess recentSearches);
}
