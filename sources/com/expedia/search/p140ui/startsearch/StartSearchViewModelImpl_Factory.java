package com.expedia.search.p140ui.startsearch;

import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.services.trips.RecentSearchRepo;
import com.expedia.search.lobselector.LobSelectorBlockFactory;
import com.expedia.search.p140ui.searchhub.SearchFormBlockFactory;
import com.expedia.search.performance.SearchKeyComponents;
import kotlin.Unit;
import me.DealsEntryPointQuery;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class StartSearchViewModelImpl_Factory implements InterfaceC86007c<StartSearchViewModelImpl> {
    private final InterfaceC83974a<RefreshableEGResultRepo<Unit, DealsEntryPointQuery.Data>> dealsEntryPointRepoProvider;
    private final InterfaceC83974a<LobSelectorBlockFactory> lobSelectorBlockFactoryProvider;
    private final InterfaceC83974a<StartSearchPresenter> presenterProvider;
    private final InterfaceC83974a<RecentSearchRepo> recentSearchRepoProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<SearchFormBlockFactory> searchFormBlockFactoryProvider;
    private final InterfaceC83974a<SearchKeyComponents> searchKeyComponentsProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public StartSearchViewModelImpl_Factory(InterfaceC83974a<LobSelectorBlockFactory> interfaceC83974a, InterfaceC83974a<SearchFormBlockFactory> interfaceC83974a2, InterfaceC83974a<RecentSearchRepo> interfaceC83974a3, InterfaceC83974a<StartSearchPresenter> interfaceC83974a4, InterfaceC83974a<UserState> interfaceC83974a5, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a6, InterfaceC83974a<SearchKeyComponents> interfaceC83974a7, InterfaceC83974a<RefreshableEGResultRepo<Unit, DealsEntryPointQuery.Data>> interfaceC83974a8) {
        this.lobSelectorBlockFactoryProvider = interfaceC83974a;
        this.searchFormBlockFactoryProvider = interfaceC83974a2;
        this.recentSearchRepoProvider = interfaceC83974a3;
        this.presenterProvider = interfaceC83974a4;
        this.userStateProvider = interfaceC83974a5;
        this.rumTrackerProvider = interfaceC83974a6;
        this.searchKeyComponentsProvider = interfaceC83974a7;
        this.dealsEntryPointRepoProvider = interfaceC83974a8;
    }

    public static StartSearchViewModelImpl_Factory create(InterfaceC83974a<LobSelectorBlockFactory> interfaceC83974a, InterfaceC83974a<SearchFormBlockFactory> interfaceC83974a2, InterfaceC83974a<RecentSearchRepo> interfaceC83974a3, InterfaceC83974a<StartSearchPresenter> interfaceC83974a4, InterfaceC83974a<UserState> interfaceC83974a5, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a6, InterfaceC83974a<SearchKeyComponents> interfaceC83974a7, InterfaceC83974a<RefreshableEGResultRepo<Unit, DealsEntryPointQuery.Data>> interfaceC83974a8) {
        return new StartSearchViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static StartSearchViewModelImpl newInstance(LobSelectorBlockFactory lobSelectorBlockFactory, SearchFormBlockFactory searchFormBlockFactory, RecentSearchRepo recentSearchRepo, StartSearchPresenter startSearchPresenter, UserState userState, InterfaceC72640c0 interfaceC72640c0, SearchKeyComponents searchKeyComponents, RefreshableEGResultRepo<Unit, DealsEntryPointQuery.Data> refreshableEGResultRepo) {
        return new StartSearchViewModelImpl(lobSelectorBlockFactory, searchFormBlockFactory, recentSearchRepo, startSearchPresenter, userState, interfaceC72640c0, searchKeyComponents, refreshableEGResultRepo);
    }

    @Override // xt3.InterfaceC83974a
    public StartSearchViewModelImpl get() {
        return newInstance(this.lobSelectorBlockFactoryProvider.get(), this.searchFormBlockFactoryProvider.get(), this.recentSearchRepoProvider.get(), this.presenterProvider.get(), this.userStateProvider.get(), this.rumTrackerProvider.get(), this.searchKeyComponentsProvider.get(), this.dealsEntryPointRepoProvider.get());
    }
}
