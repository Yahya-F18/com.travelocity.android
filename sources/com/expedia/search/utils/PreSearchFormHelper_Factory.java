package com.expedia.search.utils;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PreSearchFormHelper_Factory implements InterfaceC86007c<PreSearchFormHelper> {
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;

    public PreSearchFormHelper_Factory(InterfaceC83974a<SearchFormHelper> interfaceC83974a) {
        this.searchFormHelperProvider = interfaceC83974a;
    }

    public static PreSearchFormHelper_Factory create(InterfaceC83974a<SearchFormHelper> interfaceC83974a) {
        return new PreSearchFormHelper_Factory(interfaceC83974a);
    }

    public static PreSearchFormHelper newInstance(SearchFormHelper searchFormHelper) {
        return new PreSearchFormHelper(searchFormHelper);
    }

    @Override // xt3.InterfaceC83974a
    public PreSearchFormHelper get() {
        return newInstance(this.searchFormHelperProvider.get());
    }
}
