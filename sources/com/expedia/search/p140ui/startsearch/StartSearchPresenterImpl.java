package com.expedia.search.p140ui.startsearch;

import com.expedia.bookings.androidcommon.extensions.CollectionsExtKt;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearches;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearchesSuccess;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.search.p141vo.DealsEntryPointItem;
import com.expedia.search.p141vo.LobSelectorBlock;
import com.expedia.search.p141vo.SearchFormBlock;
import com.expedia.search.p141vo.StartSearchState;
import com.expedia.search.recentsearches.RecentSearchViewStateFactory;
import com.expedia.search.utils.SearchFormHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import me.DealsEntryPointQuery;
import org.jetbrains.annotations.NotNull;
import p474oe.DealsMessagingActionCard;
import vw1.C78477h;
import vw1.DealsEntryCardData;

/* compiled from: StartSearchPresenter.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JI\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/search/ui/startsearch/StartSearchPresenterImpl;", "Lcom/expedia/search/ui/startsearch/StartSearchPresenter;", "Lcom/expedia/search/recentsearches/RecentSearchViewStateFactory;", "recentSearchViewStateFactory", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "<init>", "(Lcom/expedia/search/recentsearches/RecentSearchViewStateFactory;Lcom/expedia/search/utils/SearchFormHelper;)V", "Lcom/expedia/search/vo/LobSelectorBlock;", "lobSelectorBlock", "Lcom/expedia/search/vo/SearchFormBlock;", "searchFormBlock", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesSuccess;", "recentSearches", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "recentSearchLoadStatus", "", "pullRefreshing", "Lme/a$b;", "dealsEntry", "Lcom/expedia/search/vo/StartSearchState;", "viewState", "(Lcom/expedia/search/vo/LobSelectorBlock;Lcom/expedia/search/vo/SearchFormBlock;Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesSuccess;Lcom/expedia/bookings/platformfeatures/result/EGResult;ZLme/a$b;)Lcom/expedia/search/vo/StartSearchState;", "Lcom/expedia/search/recentsearches/RecentSearchViewStateFactory;", "Lcom/expedia/search/utils/SearchFormHelper;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class StartSearchPresenterImpl implements StartSearchPresenter {
    public static final int $stable = 8;

    @NotNull
    private final RecentSearchViewStateFactory recentSearchViewStateFactory;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    public StartSearchPresenterImpl(@NotNull RecentSearchViewStateFactory recentSearchViewStateFactory, @NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(recentSearchViewStateFactory, "recentSearchViewStateFactory");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        this.recentSearchViewStateFactory = recentSearchViewStateFactory;
        this.searchFormHelper = searchFormHelper;
    }

    @Override // com.expedia.search.p140ui.startsearch.StartSearchPresenter
    @NotNull
    public StartSearchState viewState(@NotNull LobSelectorBlock lobSelectorBlock, @NotNull SearchFormBlock searchFormBlock, SDUITripsRecentSearchesSuccess recentSearches, @NotNull EGResult<? extends SDUITripsRecentSearches> recentSearchLoadStatus, boolean pullRefreshing, DealsEntryPointQuery.Data dealsEntry) {
        DealsEntryPointQuery.DealsMessagingCard dealsMessagingCard;
        DealsMessagingActionCard dealsMessagingActionCard;
        DealsEntryCardData dealsEntryCardDataM246370b;
        Intrinsics.checkNotNullParameter(lobSelectorBlock, "lobSelectorBlock");
        Intrinsics.checkNotNullParameter(searchFormBlock, "searchFormBlock");
        Intrinsics.checkNotNullParameter(recentSearchLoadStatus, "recentSearchLoadStatus");
        boolean z14 = this.searchFormHelper.isRecentSearchOnLobSelectorEnabled() || this.searchFormHelper.isHcom();
        List listM123516c = C41062e.m123516c();
        if (this.searchFormHelper.isRecentSearchOnLobSelectorEnabled()) {
            listM123516c.add(lobSelectorBlock);
        } else if (this.searchFormHelper.isHcom()) {
            listM123516c.add(searchFormBlock);
        }
        if (dealsEntry != null && (dealsMessagingCard = dealsEntry.getDealsMessagingCard()) != null && (dealsMessagingActionCard = dealsMessagingCard.getDealsMessagingActionCard()) != null && (dealsEntryCardDataM246370b = C78477h.m246370b(dealsMessagingActionCard)) != null) {
            CollectionsExtKt.addIfNonNull(listM123516c, new DealsEntryPointItem(dealsEntryCardDataM246370b));
        }
        if (z14) {
            listM123516c.add(this.recentSearchViewStateFactory.createViewState(recentSearchLoadStatus, recentSearches));
        }
        return new StartSearchState(C41062e.m123514a(listM123516c), pullRefreshing, z14);
    }
}
