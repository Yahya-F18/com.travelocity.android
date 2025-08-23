package com.expedia.packages.psr.sortAndFilter.p133vm;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.hotels.search.suggestion.HotelNameSuggestionAdapterViewModel;
import com.expedia.packages.shared.PackagesSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PSRFilterSuggestionViewModel_Factory implements InterfaceC86007c<PSRFilterSuggestionViewModel> {
    private final InterfaceC83974a<HotelNameSuggestionAdapterViewModel> hotelNameSuggestionAdapterViewModelProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> pkgSharedViewModelProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public PSRFilterSuggestionViewModel_Factory(InterfaceC83974a<HotelNameSuggestionAdapterViewModel> interfaceC83974a, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        this.hotelNameSuggestionAdapterViewModelProvider = interfaceC83974a;
        this.pkgSharedViewModelProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
    }

    public static PSRFilterSuggestionViewModel_Factory create(InterfaceC83974a<HotelNameSuggestionAdapterViewModel> interfaceC83974a, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        return new PSRFilterSuggestionViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PSRFilterSuggestionViewModel newInstance(HotelNameSuggestionAdapterViewModel hotelNameSuggestionAdapterViewModel, PackagesSharedViewModel packagesSharedViewModel, StringSource stringSource) {
        return new PSRFilterSuggestionViewModel(hotelNameSuggestionAdapterViewModel, packagesSharedViewModel, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public PSRFilterSuggestionViewModel get() {
        return newInstance(this.hotelNameSuggestionAdapterViewModelProvider.get(), this.pkgSharedViewModelProvider.get(), this.stringSourceProvider.get());
    }
}
