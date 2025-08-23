package com.expedia.hotels.searchresults.widget;

import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelMapSuggestionAdapter_Factory implements InterfaceC86007c<HotelMapSuggestionAdapter> {
    private final InterfaceC83974a<BaseSuggestionAdapterViewModel> viewModelProvider;

    public HotelMapSuggestionAdapter_Factory(InterfaceC83974a<BaseSuggestionAdapterViewModel> interfaceC83974a) {
        this.viewModelProvider = interfaceC83974a;
    }

    public static HotelMapSuggestionAdapter_Factory create(InterfaceC83974a<BaseSuggestionAdapterViewModel> interfaceC83974a) {
        return new HotelMapSuggestionAdapter_Factory(interfaceC83974a);
    }

    public static HotelMapSuggestionAdapter newInstance(BaseSuggestionAdapterViewModel baseSuggestionAdapterViewModel) {
        return new HotelMapSuggestionAdapter(baseSuggestionAdapterViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public HotelMapSuggestionAdapter get() {
        return newInstance(this.viewModelProvider.get());
    }
}
