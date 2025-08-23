package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.p125lx.searchresults.sortfilter.viewmodel.LXFilterViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LXFilterModule_ProvideLXFilterActivityViewModelFactory implements InterfaceC86007c<FilterViewModel> {
    private final InterfaceC83974a<LXFilterViewModel> lxFilterViewModelProvider;

    public LXFilterModule_ProvideLXFilterActivityViewModelFactory(InterfaceC83974a<LXFilterViewModel> interfaceC83974a) {
        this.lxFilterViewModelProvider = interfaceC83974a;
    }

    public static LXFilterModule_ProvideLXFilterActivityViewModelFactory create(InterfaceC83974a<LXFilterViewModel> interfaceC83974a) {
        return new LXFilterModule_ProvideLXFilterActivityViewModelFactory(interfaceC83974a);
    }

    public static FilterViewModel provideLXFilterActivityViewModel(LXFilterViewModel lXFilterViewModel) {
        return (FilterViewModel) C86010f.m270122e(LXFilterModule.INSTANCE.provideLXFilterActivityViewModel(lXFilterViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public FilterViewModel get() {
        return provideLXFilterActivityViewModel(this.lxFilterViewModelProvider.get());
    }
}
