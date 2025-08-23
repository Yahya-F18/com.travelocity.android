package com.expedia.search.p140ui.searchhub;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchFormBlockFactoryImpl_Factory implements InterfaceC86007c<SearchFormBlockFactoryImpl> {

    public static final class InstanceHolder {
        private static final SearchFormBlockFactoryImpl_Factory INSTANCE = new SearchFormBlockFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SearchFormBlockFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SearchFormBlockFactoryImpl newInstance() {
        return new SearchFormBlockFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SearchFormBlockFactoryImpl get() {
        return newInstance();
    }
}
