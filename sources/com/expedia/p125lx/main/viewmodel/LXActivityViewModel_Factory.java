package com.expedia.p125lx.main.viewmodel;

import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.search.utils.SearchFormHelper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXActivityViewModel_Factory implements InterfaceC86007c<LXActivityViewModel> {
    private final InterfaceC83974a<LXDependencySource> lxDependencySourceProvider;
    private final InterfaceC83974a<LXUtils> lxUtilsProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;

    public LXActivityViewModel_Factory(InterfaceC83974a<LXDependencySource> interfaceC83974a, InterfaceC83974a<SearchFormHelper> interfaceC83974a2, InterfaceC83974a<LXUtils> interfaceC83974a3) {
        this.lxDependencySourceProvider = interfaceC83974a;
        this.searchFormHelperProvider = interfaceC83974a2;
        this.lxUtilsProvider = interfaceC83974a3;
    }

    public static LXActivityViewModel_Factory create(InterfaceC83974a<LXDependencySource> interfaceC83974a, InterfaceC83974a<SearchFormHelper> interfaceC83974a2, InterfaceC83974a<LXUtils> interfaceC83974a3) {
        return new LXActivityViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static LXActivityViewModel newInstance(LXDependencySource lXDependencySource, SearchFormHelper searchFormHelper, LXUtils lXUtils) {
        return new LXActivityViewModel(lXDependencySource, searchFormHelper, lXUtils);
    }

    @Override // xt3.InterfaceC83974a
    public LXActivityViewModel get() {
        return newInstance(this.lxDependencySourceProvider.get(), this.searchFormHelperProvider.get(), this.lxUtilsProvider.get());
    }
}
