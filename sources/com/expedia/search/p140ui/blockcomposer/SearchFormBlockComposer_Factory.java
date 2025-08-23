package com.expedia.search.p140ui.blockcomposer;

import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import com.expedia.search.utils.SearchFormParamsManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchFormBlockComposer_Factory implements InterfaceC86007c<SearchFormBlockComposer> {
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;
    private final InterfaceC83974a<SearchFormLogHelper> searchFormLogHelperProvider;
    private final InterfaceC83974a<SearchFormParamsManager> searchFormParamsManagerProvider;

    public SearchFormBlockComposer_Factory(InterfaceC83974a<SearchFormHelper> interfaceC83974a, InterfaceC83974a<SearchFormLogHelper> interfaceC83974a2, InterfaceC83974a<SearchFormParamsManager> interfaceC83974a3) {
        this.searchFormHelperProvider = interfaceC83974a;
        this.searchFormLogHelperProvider = interfaceC83974a2;
        this.searchFormParamsManagerProvider = interfaceC83974a3;
    }

    public static SearchFormBlockComposer_Factory create(InterfaceC83974a<SearchFormHelper> interfaceC83974a, InterfaceC83974a<SearchFormLogHelper> interfaceC83974a2, InterfaceC83974a<SearchFormParamsManager> interfaceC83974a3) {
        return new SearchFormBlockComposer_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SearchFormBlockComposer newInstance(SearchFormHelper searchFormHelper, SearchFormLogHelper searchFormLogHelper, SearchFormParamsManager searchFormParamsManager) {
        return new SearchFormBlockComposer(searchFormHelper, searchFormLogHelper, searchFormParamsManager);
    }

    @Override // xt3.InterfaceC83974a
    public SearchFormBlockComposer get() {
        return newInstance(this.searchFormHelperProvider.get(), this.searchFormLogHelperProvider.get(), this.searchFormParamsManagerProvider.get());
    }
}
