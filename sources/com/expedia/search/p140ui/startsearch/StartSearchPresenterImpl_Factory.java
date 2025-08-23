package com.expedia.search.p140ui.startsearch;

import com.expedia.search.recentsearches.RecentSearchViewStateFactory;
import com.expedia.search.utils.SearchFormHelper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class StartSearchPresenterImpl_Factory implements InterfaceC86007c<StartSearchPresenterImpl> {
    private final InterfaceC83974a<RecentSearchViewStateFactory> recentSearchViewStateFactoryProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;

    public StartSearchPresenterImpl_Factory(InterfaceC83974a<RecentSearchViewStateFactory> interfaceC83974a, InterfaceC83974a<SearchFormHelper> interfaceC83974a2) {
        this.recentSearchViewStateFactoryProvider = interfaceC83974a;
        this.searchFormHelperProvider = interfaceC83974a2;
    }

    public static StartSearchPresenterImpl_Factory create(InterfaceC83974a<RecentSearchViewStateFactory> interfaceC83974a, InterfaceC83974a<SearchFormHelper> interfaceC83974a2) {
        return new StartSearchPresenterImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static StartSearchPresenterImpl newInstance(RecentSearchViewStateFactory recentSearchViewStateFactory, SearchFormHelper searchFormHelper) {
        return new StartSearchPresenterImpl(recentSearchViewStateFactory, searchFormHelper);
    }

    @Override // xt3.InterfaceC83974a
    public StartSearchPresenterImpl get() {
        return newInstance(this.recentSearchViewStateFactoryProvider.get(), this.searchFormHelperProvider.get());
    }
}
