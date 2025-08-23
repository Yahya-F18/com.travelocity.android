package com.expedia.bookings.dagger;

import com.expedia.hotels.search.suggestion.HotelMapSuggestionAdapterViewModel;
import com.expedia.hotels.searchresults.widget.HotelMapSuggestionAdapter;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideMapSuggestionAdapterViewModelFactory implements InterfaceC86007c<HotelMapSuggestionAdapter> {
    private final HotelModule module;
    private final InterfaceC83974a<HotelMapSuggestionAdapterViewModel> vmProvider;

    public HotelModule_ProvideMapSuggestionAdapterViewModelFactory(HotelModule hotelModule, InterfaceC83974a<HotelMapSuggestionAdapterViewModel> interfaceC83974a) {
        this.module = hotelModule;
        this.vmProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideMapSuggestionAdapterViewModelFactory create(HotelModule hotelModule, InterfaceC83974a<HotelMapSuggestionAdapterViewModel> interfaceC83974a) {
        return new HotelModule_ProvideMapSuggestionAdapterViewModelFactory(hotelModule, interfaceC83974a);
    }

    public static HotelMapSuggestionAdapter provideMapSuggestionAdapterViewModel(HotelModule hotelModule, HotelMapSuggestionAdapterViewModel hotelMapSuggestionAdapterViewModel) {
        return (HotelMapSuggestionAdapter) C86010f.m270122e(hotelModule.provideMapSuggestionAdapterViewModel(hotelMapSuggestionAdapterViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public HotelMapSuggestionAdapter get() {
        return provideMapSuggestionAdapterViewModel(this.module, this.vmProvider.get());
    }
}
