package com.expedia.bookings.androidcommon.filters.activity;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterViewModel;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class SortAndFilterFragment_MembersInjector implements InterfaceC53110b<SortAndFilterFragment> {
    private final InterfaceC83974a<FilterSearchSuggestionViewModel> searchSuggestionViewModelProvider;
    private final InterfaceC83974a<SortAndFilterSharedUIViewModel> sharedUIViewModelProvider;
    private final InterfaceC83974a<SortAndFilterViewModel> sortAndFilterViewModelProvider;
    private final InterfaceC83974a<FilterViewModel> viewModelProvider;

    public SortAndFilterFragment_MembersInjector(InterfaceC83974a<FilterViewModel> interfaceC83974a, InterfaceC83974a<SortAndFilterViewModel> interfaceC83974a2, InterfaceC83974a<SortAndFilterSharedUIViewModel> interfaceC83974a3, InterfaceC83974a<FilterSearchSuggestionViewModel> interfaceC83974a4) {
        this.viewModelProvider = interfaceC83974a;
        this.sortAndFilterViewModelProvider = interfaceC83974a2;
        this.sharedUIViewModelProvider = interfaceC83974a3;
        this.searchSuggestionViewModelProvider = interfaceC83974a4;
    }

    public static InterfaceC53110b<SortAndFilterFragment> create(InterfaceC83974a<FilterViewModel> interfaceC83974a, InterfaceC83974a<SortAndFilterViewModel> interfaceC83974a2, InterfaceC83974a<SortAndFilterSharedUIViewModel> interfaceC83974a3, InterfaceC83974a<FilterSearchSuggestionViewModel> interfaceC83974a4) {
        return new SortAndFilterFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static void injectSearchSuggestionViewModel(SortAndFilterFragment sortAndFilterFragment, FilterSearchSuggestionViewModel filterSearchSuggestionViewModel) {
        sortAndFilterFragment.searchSuggestionViewModel = filterSearchSuggestionViewModel;
    }

    public static void injectSharedUIViewModel(SortAndFilterFragment sortAndFilterFragment, SortAndFilterSharedUIViewModel sortAndFilterSharedUIViewModel) {
        sortAndFilterFragment.sharedUIViewModel = sortAndFilterSharedUIViewModel;
    }

    public static void injectSortAndFilterViewModel(SortAndFilterFragment sortAndFilterFragment, SortAndFilterViewModel sortAndFilterViewModel) {
        sortAndFilterFragment.sortAndFilterViewModel = sortAndFilterViewModel;
    }

    public static void injectViewModel(SortAndFilterFragment sortAndFilterFragment, FilterViewModel filterViewModel) {
        sortAndFilterFragment.viewModel = filterViewModel;
    }

    public void injectMembers(SortAndFilterFragment sortAndFilterFragment) {
        injectViewModel(sortAndFilterFragment, this.viewModelProvider.get());
        injectSortAndFilterViewModel(sortAndFilterFragment, this.sortAndFilterViewModelProvider.get());
        injectSharedUIViewModel(sortAndFilterFragment, this.sharedUIViewModelProvider.get());
        injectSearchSuggestionViewModel(sortAndFilterFragment, this.searchSuggestionViewModelProvider.get());
    }
}
