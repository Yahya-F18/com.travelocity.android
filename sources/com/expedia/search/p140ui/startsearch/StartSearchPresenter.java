package com.expedia.search.p140ui.startsearch;

import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearches;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearchesSuccess;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.search.p141vo.LobSelectorBlock;
import com.expedia.search.p141vo.SearchFormBlock;
import com.expedia.search.p141vo.StartSearchState;
import kotlin.Metadata;
import me.DealsEntryPointQuery;
import org.jetbrains.annotations.NotNull;

/* compiled from: StartSearchPresenter.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001JI\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/search/ui/startsearch/StartSearchPresenter;", "", "Lcom/expedia/search/vo/LobSelectorBlock;", "lobSelectorBlock", "Lcom/expedia/search/vo/SearchFormBlock;", "searchFormBlock", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesSuccess;", "recentSearches", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "recentSearchLoadStatus", "", "pullRefreshing", "Lme/a$b;", "dealsEntry", "Lcom/expedia/search/vo/StartSearchState;", "viewState", "(Lcom/expedia/search/vo/LobSelectorBlock;Lcom/expedia/search/vo/SearchFormBlock;Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesSuccess;Lcom/expedia/bookings/platformfeatures/result/EGResult;ZLme/a$b;)Lcom/expedia/search/vo/StartSearchState;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface StartSearchPresenter {
    @NotNull
    StartSearchState viewState(@NotNull LobSelectorBlock lobSelectorBlock, @NotNull SearchFormBlock searchFormBlock, SDUITripsRecentSearchesSuccess recentSearches, @NotNull EGResult<? extends SDUITripsRecentSearches> recentSearchLoadStatus, boolean pullRefreshing, DealsEntryPointQuery.Data dealsEntry);
}
