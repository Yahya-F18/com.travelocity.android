package com.expedia.hotels.search.sortAndFilter.sharedui;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import com.expedia.hotels.search.sortAndFilter.HotelSearchHandler;
import com.expedia.hotels.utils.HotelSortAndFilterManager;
import tz2.InterfaceC74591w;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelSortAndFilterSharedUIViewModel_Factory implements InterfaceC86007c<HotelSortAndFilterSharedUIViewModel> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<HotelSearchHandler> hotelSearchHandlerProvider;
    private final InterfaceC83974a<IHotelTracking> hotelTrackingProvider;
    private final InterfaceC83974a<TnLEvaluator> p0Provider;
    private final InterfaceC83974a<HotelSortAndFilterManager> sortAndFilterManagerProvider;
    private final InterfaceC83974a<InterfaceC74591w> trackingProvider;

    public HotelSortAndFilterSharedUIViewModel_Factory(InterfaceC83974a<HotelSearchHandler> interfaceC83974a, InterfaceC83974a<IHotelTracking> interfaceC83974a2, InterfaceC83974a<HotelSortAndFilterManager> interfaceC83974a3, InterfaceC83974a<InterfaceC74591w> interfaceC83974a4, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        this.hotelSearchHandlerProvider = interfaceC83974a;
        this.hotelTrackingProvider = interfaceC83974a2;
        this.sortAndFilterManagerProvider = interfaceC83974a3;
        this.trackingProvider = interfaceC83974a4;
        this.contextInputProvider = interfaceC83974a5;
        this.p0Provider = interfaceC83974a6;
    }

    public static HotelSortAndFilterSharedUIViewModel_Factory create(InterfaceC83974a<HotelSearchHandler> interfaceC83974a, InterfaceC83974a<IHotelTracking> interfaceC83974a2, InterfaceC83974a<HotelSortAndFilterManager> interfaceC83974a3, InterfaceC83974a<InterfaceC74591w> interfaceC83974a4, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        return new HotelSortAndFilterSharedUIViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static HotelSortAndFilterSharedUIViewModel newInstance(HotelSearchHandler hotelSearchHandler, IHotelTracking iHotelTracking, HotelSortAndFilterManager hotelSortAndFilterManager, InterfaceC74591w interfaceC74591w, BexApiContextInputProvider bexApiContextInputProvider) {
        return new HotelSortAndFilterSharedUIViewModel(hotelSearchHandler, iHotelTracking, hotelSortAndFilterManager, interfaceC74591w, bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public HotelSortAndFilterSharedUIViewModel get() {
        HotelSortAndFilterSharedUIViewModel hotelSortAndFilterSharedUIViewModelNewInstance = newInstance(this.hotelSearchHandlerProvider.get(), this.hotelTrackingProvider.get(), this.sortAndFilterManagerProvider.get(), this.trackingProvider.get(), this.contextInputProvider.get());
        HotelSortAndFilterSharedUIViewModel_MembersInjector.injectSetTnlEvaluator(hotelSortAndFilterSharedUIViewModelNewInstance, this.p0Provider.get());
        return hotelSortAndFilterSharedUIViewModelNewInstance;
    }
}
