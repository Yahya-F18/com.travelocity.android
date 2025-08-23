package com.expedia.search.utils;

import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchFormParamsManager_Factory implements InterfaceC86007c<SearchFormParamsManager> {
    private final InterfaceC83974a<AbstractC84087k0> ioDispatcherProvider;

    public SearchFormParamsManager_Factory(InterfaceC83974a<AbstractC84087k0> interfaceC83974a) {
        this.ioDispatcherProvider = interfaceC83974a;
    }

    public static SearchFormParamsManager_Factory create(InterfaceC83974a<AbstractC84087k0> interfaceC83974a) {
        return new SearchFormParamsManager_Factory(interfaceC83974a);
    }

    public static SearchFormParamsManager newInstance(AbstractC84087k0 abstractC84087k0) {
        return new SearchFormParamsManager(abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public SearchFormParamsManager get() {
        return newInstance(this.ioDispatcherProvider.get());
    }
}
