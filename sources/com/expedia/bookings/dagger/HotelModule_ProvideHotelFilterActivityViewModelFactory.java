package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.filters.adapter.ShoppingCompositeFilterAdapter;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.hotels.search.sortAndFilter.HotelSearchHandler;
import com.expedia.hotels.search.suggestion.HotelNameSuggestionAdapterViewModel;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.hotels.utils.HotelSearchManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelFilterActivityViewModelFactory implements InterfaceC86007c<FilterViewModel> {
    private final InterfaceC83974a<HotelSearchHandler> hotelSearchHandlerProvider;
    private final InterfaceC83974a<HotelSearchManager> hotelSearchManagerProvider;
    private final HotelModule module;
    private final InterfaceC83974a<ShoppingCompositeFilterAdapter> shoppingCompositeFilterAdapterProvider;
    private final InterfaceC83974a<HotelTracking> trackingProvider;
    private final InterfaceC83974a<HotelNameSuggestionAdapterViewModel> vmProvider;

    public HotelModule_ProvideHotelFilterActivityViewModelFactory(HotelModule hotelModule, InterfaceC83974a<ShoppingCompositeFilterAdapter> interfaceC83974a, InterfaceC83974a<HotelSearchManager> interfaceC83974a2, InterfaceC83974a<HotelNameSuggestionAdapterViewModel> interfaceC83974a3, InterfaceC83974a<HotelTracking> interfaceC83974a4, InterfaceC83974a<HotelSearchHandler> interfaceC83974a5) {
        this.module = hotelModule;
        this.shoppingCompositeFilterAdapterProvider = interfaceC83974a;
        this.hotelSearchManagerProvider = interfaceC83974a2;
        this.vmProvider = interfaceC83974a3;
        this.trackingProvider = interfaceC83974a4;
        this.hotelSearchHandlerProvider = interfaceC83974a5;
    }

    public static HotelModule_ProvideHotelFilterActivityViewModelFactory create(HotelModule hotelModule, InterfaceC83974a<ShoppingCompositeFilterAdapter> interfaceC83974a, InterfaceC83974a<HotelSearchManager> interfaceC83974a2, InterfaceC83974a<HotelNameSuggestionAdapterViewModel> interfaceC83974a3, InterfaceC83974a<HotelTracking> interfaceC83974a4, InterfaceC83974a<HotelSearchHandler> interfaceC83974a5) {
        return new HotelModule_ProvideHotelFilterActivityViewModelFactory(hotelModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static FilterViewModel provideHotelFilterActivityViewModel(HotelModule hotelModule, ShoppingCompositeFilterAdapter shoppingCompositeFilterAdapter, HotelSearchManager hotelSearchManager, HotelNameSuggestionAdapterViewModel hotelNameSuggestionAdapterViewModel, HotelTracking hotelTracking, HotelSearchHandler hotelSearchHandler) {
        return (FilterViewModel) C86010f.m270122e(hotelModule.provideHotelFilterActivityViewModel(shoppingCompositeFilterAdapter, hotelSearchManager, hotelNameSuggestionAdapterViewModel, hotelTracking, hotelSearchHandler));
    }

    @Override // xt3.InterfaceC83974a
    public FilterViewModel get() {
        return provideHotelFilterActivityViewModel(this.module, this.shoppingCompositeFilterAdapterProvider.get(), this.hotelSearchManagerProvider.get(), this.vmProvider.get(), this.trackingProvider.get(), this.hotelSearchHandlerProvider.get());
    }
}
