package com.expedia.hotels.search.sortAndFilter;

import com.expedia.bookings.androidcommon.filters.adapter.ShoppingCompositeFilterAdapter;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import com.expedia.hotels.search.suggestion.HotelNameSuggestionAdapterViewModel;
import com.expedia.hotels.utils.HotelSortAndFilterManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelUniversalSortAndFilterVM_Factory implements InterfaceC86007c<HotelUniversalSortAndFilterVM> {
    private final InterfaceC83974a<ShoppingCompositeFilterAdapter> adapterProvider;
    private final InterfaceC83974a<HotelNameSuggestionAdapterViewModel> hotelNameSuggestionAdapterViewModelProvider;
    private final InterfaceC83974a<HotelSearchHandler> hotelSearchHandlerProvider;
    private final InterfaceC83974a<IHotelTracking> hotelTrackingProvider;
    private final InterfaceC83974a<HotelSortAndFilterManager> sortAndFilterManagerProvider;

    public HotelUniversalSortAndFilterVM_Factory(InterfaceC83974a<ShoppingCompositeFilterAdapter> interfaceC83974a, InterfaceC83974a<HotelSortAndFilterManager> interfaceC83974a2, InterfaceC83974a<HotelNameSuggestionAdapterViewModel> interfaceC83974a3, InterfaceC83974a<IHotelTracking> interfaceC83974a4, InterfaceC83974a<HotelSearchHandler> interfaceC83974a5) {
        this.adapterProvider = interfaceC83974a;
        this.sortAndFilterManagerProvider = interfaceC83974a2;
        this.hotelNameSuggestionAdapterViewModelProvider = interfaceC83974a3;
        this.hotelTrackingProvider = interfaceC83974a4;
        this.hotelSearchHandlerProvider = interfaceC83974a5;
    }

    public static HotelUniversalSortAndFilterVM_Factory create(InterfaceC83974a<ShoppingCompositeFilterAdapter> interfaceC83974a, InterfaceC83974a<HotelSortAndFilterManager> interfaceC83974a2, InterfaceC83974a<HotelNameSuggestionAdapterViewModel> interfaceC83974a3, InterfaceC83974a<IHotelTracking> interfaceC83974a4, InterfaceC83974a<HotelSearchHandler> interfaceC83974a5) {
        return new HotelUniversalSortAndFilterVM_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static HotelUniversalSortAndFilterVM newInstance(ShoppingCompositeFilterAdapter shoppingCompositeFilterAdapter, HotelSortAndFilterManager hotelSortAndFilterManager, HotelNameSuggestionAdapterViewModel hotelNameSuggestionAdapterViewModel, IHotelTracking iHotelTracking, HotelSearchHandler hotelSearchHandler) {
        return new HotelUniversalSortAndFilterVM(shoppingCompositeFilterAdapter, hotelSortAndFilterManager, hotelNameSuggestionAdapterViewModel, iHotelTracking, hotelSearchHandler);
    }

    @Override // xt3.InterfaceC83974a
    public HotelUniversalSortAndFilterVM get() {
        return newInstance(this.adapterProvider.get(), this.sortAndFilterManagerProvider.get(), this.hotelNameSuggestionAdapterViewModelProvider.get(), this.hotelTrackingProvider.get(), this.hotelSearchHandlerProvider.get());
    }
}
