package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.pricepresentation.PricePresentationFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsPricePresentationFactoryImpl_Factory implements InterfaceC86007c<SDUITripsPricePresentationFactoryImpl> {
    private final InterfaceC83974a<PricePresentationFactory> pricePresentationFactoryProvider;

    public SDUITripsPricePresentationFactoryImpl_Factory(InterfaceC83974a<PricePresentationFactory> interfaceC83974a) {
        this.pricePresentationFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsPricePresentationFactoryImpl_Factory create(InterfaceC83974a<PricePresentationFactory> interfaceC83974a) {
        return new SDUITripsPricePresentationFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsPricePresentationFactoryImpl newInstance(PricePresentationFactory pricePresentationFactory) {
        return new SDUITripsPricePresentationFactoryImpl(pricePresentationFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsPricePresentationFactoryImpl get() {
        return newInstance(this.pricePresentationFactoryProvider.get());
    }
}
