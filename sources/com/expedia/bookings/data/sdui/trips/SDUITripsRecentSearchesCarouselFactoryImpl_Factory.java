package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsRecentSearchesCarouselFactoryImpl_Factory implements InterfaceC86007c<SDUITripsRecentSearchesCarouselFactoryImpl> {
    private final InterfaceC83974a<SDUITripsSlimCardFactory> sduiTripsSlimCardFactoryProvider;

    public SDUITripsRecentSearchesCarouselFactoryImpl_Factory(InterfaceC83974a<SDUITripsSlimCardFactory> interfaceC83974a) {
        this.sduiTripsSlimCardFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsRecentSearchesCarouselFactoryImpl_Factory create(InterfaceC83974a<SDUITripsSlimCardFactory> interfaceC83974a) {
        return new SDUITripsRecentSearchesCarouselFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsRecentSearchesCarouselFactoryImpl newInstance(SDUITripsSlimCardFactory sDUITripsSlimCardFactory) {
        return new SDUITripsRecentSearchesCarouselFactoryImpl(sDUITripsSlimCardFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsRecentSearchesCarouselFactoryImpl get() {
        return newInstance(this.sduiTripsSlimCardFactoryProvider.get());
    }
}
