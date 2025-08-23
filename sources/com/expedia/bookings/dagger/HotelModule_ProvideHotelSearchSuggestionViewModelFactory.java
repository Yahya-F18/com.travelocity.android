package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.hotels.search.suggestion.HotelNameSuggestionAdapterViewModel;
import com.expedia.hotels.utils.HotelSearchManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelSearchSuggestionViewModelFactory implements InterfaceC86007c<FilterSearchSuggestionViewModel> {
    private final InterfaceC83974a<HotelSearchManager> hotelSearchManagerProvider;
    private final HotelModule module;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<HotelNameSuggestionAdapterViewModel> vmProvider;

    public HotelModule_ProvideHotelSearchSuggestionViewModelFactory(HotelModule hotelModule, InterfaceC83974a<HotelNameSuggestionAdapterViewModel> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<HotelSearchManager> interfaceC83974a3) {
        this.module = hotelModule;
        this.vmProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.hotelSearchManagerProvider = interfaceC83974a3;
    }

    public static HotelModule_ProvideHotelSearchSuggestionViewModelFactory create(HotelModule hotelModule, InterfaceC83974a<HotelNameSuggestionAdapterViewModel> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<HotelSearchManager> interfaceC83974a3) {
        return new HotelModule_ProvideHotelSearchSuggestionViewModelFactory(hotelModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FilterSearchSuggestionViewModel provideHotelSearchSuggestionViewModel(HotelModule hotelModule, HotelNameSuggestionAdapterViewModel hotelNameSuggestionAdapterViewModel, StringSource stringSource, HotelSearchManager hotelSearchManager) {
        return (FilterSearchSuggestionViewModel) C86010f.m270122e(hotelModule.provideHotelSearchSuggestionViewModel(hotelNameSuggestionAdapterViewModel, stringSource, hotelSearchManager));
    }

    @Override // xt3.InterfaceC83974a
    public FilterSearchSuggestionViewModel get() {
        return provideHotelSearchSuggestionViewModel(this.module, this.vmProvider.get(), this.stringSourceProvider.get(), this.hotelSearchManagerProvider.get());
    }
}
