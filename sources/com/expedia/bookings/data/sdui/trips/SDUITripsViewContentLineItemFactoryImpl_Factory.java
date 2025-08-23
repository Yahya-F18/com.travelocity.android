package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsViewContentLineItemFactoryImpl_Factory implements InterfaceC86007c<SDUITripsViewContentLineItemFactoryImpl> {
    private final InterfaceC83974a<SDUITripsViewContentItemFactory> tripsViewContentItemFactoryProvider;

    public SDUITripsViewContentLineItemFactoryImpl_Factory(InterfaceC83974a<SDUITripsViewContentItemFactory> interfaceC83974a) {
        this.tripsViewContentItemFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsViewContentLineItemFactoryImpl_Factory create(InterfaceC83974a<SDUITripsViewContentItemFactory> interfaceC83974a) {
        return new SDUITripsViewContentLineItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsViewContentLineItemFactoryImpl newInstance(SDUITripsViewContentItemFactory sDUITripsViewContentItemFactory) {
        return new SDUITripsViewContentLineItemFactoryImpl(sDUITripsViewContentItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsViewContentLineItemFactoryImpl get() {
        return newInstance(this.tripsViewContentItemFactoryProvider.get());
    }
}
