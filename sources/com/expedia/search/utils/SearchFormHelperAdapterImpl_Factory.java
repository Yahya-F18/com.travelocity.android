package com.expedia.search.utils;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchFormHelperAdapterImpl_Factory implements InterfaceC86007c<SearchFormHelperAdapterImpl> {
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;

    public SearchFormHelperAdapterImpl_Factory(InterfaceC83974a<SearchFormHelper> interfaceC83974a) {
        this.searchFormHelperProvider = interfaceC83974a;
    }

    public static SearchFormHelperAdapterImpl_Factory create(InterfaceC83974a<SearchFormHelper> interfaceC83974a) {
        return new SearchFormHelperAdapterImpl_Factory(interfaceC83974a);
    }

    public static SearchFormHelperAdapterImpl newInstance(SearchFormHelper searchFormHelper) {
        return new SearchFormHelperAdapterImpl(searchFormHelper);
    }

    @Override // xt3.InterfaceC83974a
    public SearchFormHelperAdapterImpl get() {
        return newInstance(this.searchFormHelperProvider.get());
    }
}
