package com.expedia.packages.psr.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.hotels.search.suggestion.HotelNameSuggestionAdapterViewModel;
import com.expedia.packages.shared.PackagesSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvideFilterSearchSuggestionViewModelFactory */
/* loaded from: classes6.dex */
public final class C16610x688abbe9 implements InterfaceC86007c<FilterSearchSuggestionViewModel> {
    private final PackagesSearchResultsFragmentModule module;
    private final InterfaceC83974a<PackagesSharedViewModel> pkgSharedViewModelProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<HotelNameSuggestionAdapterViewModel> vmProvider;

    public C16610x688abbe9(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<HotelNameSuggestionAdapterViewModel> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a3) {
        this.module = packagesSearchResultsFragmentModule;
        this.vmProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.pkgSharedViewModelProvider = interfaceC83974a3;
    }

    public static C16610x688abbe9 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<HotelNameSuggestionAdapterViewModel> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a3) {
        return new C16610x688abbe9(packagesSearchResultsFragmentModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FilterSearchSuggestionViewModel provideFilterSearchSuggestionViewModel(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, HotelNameSuggestionAdapterViewModel hotelNameSuggestionAdapterViewModel, StringSource stringSource, PackagesSharedViewModel packagesSharedViewModel) {
        return (FilterSearchSuggestionViewModel) C86010f.m270122e(packagesSearchResultsFragmentModule.provideFilterSearchSuggestionViewModel(hotelNameSuggestionAdapterViewModel, stringSource, packagesSharedViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public FilterSearchSuggestionViewModel get() {
        return provideFilterSearchSuggestionViewModel(this.module, this.vmProvider.get(), this.stringSourceProvider.get(), this.pkgSharedViewModelProvider.get());
    }
}
