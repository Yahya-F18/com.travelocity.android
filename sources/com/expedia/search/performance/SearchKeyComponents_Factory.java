package com.expedia.search.performance;

import com.expedia.search.utils.SearchFormHelper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchKeyComponents_Factory implements InterfaceC86007c<SearchKeyComponents> {
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;

    public SearchKeyComponents_Factory(InterfaceC83974a<SearchFormHelper> interfaceC83974a) {
        this.searchFormHelperProvider = interfaceC83974a;
    }

    public static SearchKeyComponents_Factory create(InterfaceC83974a<SearchFormHelper> interfaceC83974a) {
        return new SearchKeyComponents_Factory(interfaceC83974a);
    }

    public static SearchKeyComponents newInstance(SearchFormHelper searchFormHelper) {
        return new SearchKeyComponents(searchFormHelper);
    }

    @Override // xt3.InterfaceC83974a
    public SearchKeyComponents get() {
        return newInstance(this.searchFormHelperProvider.get());
    }
}
