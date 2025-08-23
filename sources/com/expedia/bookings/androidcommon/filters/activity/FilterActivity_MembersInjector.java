package com.expedia.bookings.androidcommon.filters.activity;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class FilterActivity_MembersInjector implements InterfaceC53110b<FilterActivity> {
    private final InterfaceC83974a<SortAndFilterSharedUIViewModel> sharedUIViewModelProvider;
    private final InterfaceC83974a<FilterViewModel> viewModelProvider;

    public FilterActivity_MembersInjector(InterfaceC83974a<FilterViewModel> interfaceC83974a, InterfaceC83974a<SortAndFilterSharedUIViewModel> interfaceC83974a2) {
        this.viewModelProvider = interfaceC83974a;
        this.sharedUIViewModelProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<FilterActivity> create(InterfaceC83974a<FilterViewModel> interfaceC83974a, InterfaceC83974a<SortAndFilterSharedUIViewModel> interfaceC83974a2) {
        return new FilterActivity_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectSharedUIViewModel(FilterActivity filterActivity, SortAndFilterSharedUIViewModel sortAndFilterSharedUIViewModel) {
        filterActivity.sharedUIViewModel = sortAndFilterSharedUIViewModel;
    }

    public static void injectViewModel(FilterActivity filterActivity, FilterViewModel filterViewModel) {
        filterActivity.viewModel = filterViewModel;
    }

    public void injectMembers(FilterActivity filterActivity) {
        injectViewModel(filterActivity, this.viewModelProvider.get());
        injectSharedUIViewModel(filterActivity, this.sharedUIViewModelProvider.get());
    }
}
