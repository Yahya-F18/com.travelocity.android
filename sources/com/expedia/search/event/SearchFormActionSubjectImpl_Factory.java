package com.expedia.search.event;

import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchFormActionSubjectImpl_Factory implements InterfaceC86007c<SearchFormActionSubjectImpl> {
    private final InterfaceC83974a<InterfaceC84103o0> scopeProvider;

    public SearchFormActionSubjectImpl_Factory(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a) {
        this.scopeProvider = interfaceC83974a;
    }

    public static SearchFormActionSubjectImpl_Factory create(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a) {
        return new SearchFormActionSubjectImpl_Factory(interfaceC83974a);
    }

    public static SearchFormActionSubjectImpl newInstance(InterfaceC84103o0 interfaceC84103o0) {
        return new SearchFormActionSubjectImpl(interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public SearchFormActionSubjectImpl get() {
        return newInstance(this.scopeProvider.get());
    }
}
