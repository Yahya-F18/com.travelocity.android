package com.expedia.hotels.search.sortAndFilter;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.hotels.search.suggestion.HotelNameSuggestionAdapterViewModel;
import com.expedia.hotels.utils.HotelSortAndFilterManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelSearchSuggestionViewModel_Factory implements InterfaceC86007c<HotelSearchSuggestionViewModel> {
    private final InterfaceC83974a<HotelNameSuggestionAdapterViewModel> hotelNameSuggestionAdapterViewModelProvider;
    private final InterfaceC83974a<HotelSortAndFilterManager> sortAndFilterManagerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public HotelSearchSuggestionViewModel_Factory(InterfaceC83974a<HotelNameSuggestionAdapterViewModel> interfaceC83974a, InterfaceC83974a<HotelSortAndFilterManager> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        this.hotelNameSuggestionAdapterViewModelProvider = interfaceC83974a;
        this.sortAndFilterManagerProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
    }

    public static HotelSearchSuggestionViewModel_Factory create(InterfaceC83974a<HotelNameSuggestionAdapterViewModel> interfaceC83974a, InterfaceC83974a<HotelSortAndFilterManager> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        return new HotelSearchSuggestionViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HotelSearchSuggestionViewModel newInstance(HotelNameSuggestionAdapterViewModel hotelNameSuggestionAdapterViewModel, HotelSortAndFilterManager hotelSortAndFilterManager, StringSource stringSource) {
        return new HotelSearchSuggestionViewModel(hotelNameSuggestionAdapterViewModel, hotelSortAndFilterManager, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public HotelSearchSuggestionViewModel get() {
        return newInstance(this.hotelNameSuggestionAdapterViewModelProvider.get(), this.sortAndFilterManagerProvider.get(), this.stringSourceProvider.get());
    }
}
