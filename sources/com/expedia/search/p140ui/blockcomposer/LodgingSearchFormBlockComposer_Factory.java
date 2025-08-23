package com.expedia.search.p140ui.blockcomposer;

import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormParamsManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LodgingSearchFormBlockComposer_Factory implements InterfaceC86007c<LodgingSearchFormBlockComposer> {
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;
    private final InterfaceC83974a<SearchFormParamsManager> searchFormParamsManagerProvider;

    public LodgingSearchFormBlockComposer_Factory(InterfaceC83974a<SearchFormHelper> interfaceC83974a, InterfaceC83974a<SearchFormParamsManager> interfaceC83974a2) {
        this.searchFormHelperProvider = interfaceC83974a;
        this.searchFormParamsManagerProvider = interfaceC83974a2;
    }

    public static LodgingSearchFormBlockComposer_Factory create(InterfaceC83974a<SearchFormHelper> interfaceC83974a, InterfaceC83974a<SearchFormParamsManager> interfaceC83974a2) {
        return new LodgingSearchFormBlockComposer_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static LodgingSearchFormBlockComposer newInstance(SearchFormHelper searchFormHelper, SearchFormParamsManager searchFormParamsManager) {
        return new LodgingSearchFormBlockComposer(searchFormHelper, searchFormParamsManager);
    }

    @Override // xt3.InterfaceC83974a
    public LodgingSearchFormBlockComposer get() {
        return newInstance(this.searchFormHelperProvider.get(), this.searchFormParamsManagerProvider.get());
    }
}
