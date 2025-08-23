package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.p125lx.searchresults.sortfilter.sharedui.LXSortAndFilterSharedUIViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LXFilterModule_ProvideLXSortAndFilterSharedUIViewModelFactory implements InterfaceC86007c<SortAndFilterSharedUIViewModel> {
    private final InterfaceC83974a<LXSortAndFilterSharedUIViewModel> viewModelProvider;

    public LXFilterModule_ProvideLXSortAndFilterSharedUIViewModelFactory(InterfaceC83974a<LXSortAndFilterSharedUIViewModel> interfaceC83974a) {
        this.viewModelProvider = interfaceC83974a;
    }

    public static LXFilterModule_ProvideLXSortAndFilterSharedUIViewModelFactory create(InterfaceC83974a<LXSortAndFilterSharedUIViewModel> interfaceC83974a) {
        return new LXFilterModule_ProvideLXSortAndFilterSharedUIViewModelFactory(interfaceC83974a);
    }

    public static SortAndFilterSharedUIViewModel provideLXSortAndFilterSharedUIViewModel(LXSortAndFilterSharedUIViewModel lXSortAndFilterSharedUIViewModel) {
        return (SortAndFilterSharedUIViewModel) C86010f.m270122e(LXFilterModule.INSTANCE.provideLXSortAndFilterSharedUIViewModel(lXSortAndFilterSharedUIViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public SortAndFilterSharedUIViewModel get() {
        return provideLXSortAndFilterSharedUIViewModel(this.viewModelProvider.get());
    }
}
