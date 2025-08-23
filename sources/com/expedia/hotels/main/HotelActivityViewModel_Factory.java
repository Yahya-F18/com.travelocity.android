package com.expedia.hotels.main;

import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelActivityViewModel_Factory implements InterfaceC86007c<HotelActivityViewModel> {
    private final InterfaceC83974a<ItinCheckoutUtil> itinCheckoutUtilProvider;
    private final InterfaceC83974a<TripsNavigationEventProducer> tripsNavigationEventProducerProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;

    public HotelActivityViewModel_Factory(InterfaceC83974a<ItinCheckoutUtil> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a3) {
        this.itinCheckoutUtilProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.tripsNavigationEventProducerProvider = interfaceC83974a3;
    }

    public static HotelActivityViewModel_Factory create(InterfaceC83974a<ItinCheckoutUtil> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a3) {
        return new HotelActivityViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HotelActivityViewModel newInstance(ItinCheckoutUtil itinCheckoutUtil, IBaseUserStateManager iBaseUserStateManager, TripsNavigationEventProducer tripsNavigationEventProducer) {
        return new HotelActivityViewModel(itinCheckoutUtil, iBaseUserStateManager, tripsNavigationEventProducer);
    }

    @Override // xt3.InterfaceC83974a
    public HotelActivityViewModel get() {
        return newInstance(this.itinCheckoutUtilProvider.get(), this.userStateManagerProvider.get(), this.tripsNavigationEventProducerProvider.get());
    }
}
