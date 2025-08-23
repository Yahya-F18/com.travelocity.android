package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsContentListFactoryImpl_Factory implements InterfaceC86007c<SDUITripsContentListFactoryImpl> {
    private final InterfaceC83974a<SDUITripsViewContentLineItemFactory> tripsContentLineItemFactoryProvider;

    public SDUITripsContentListFactoryImpl_Factory(InterfaceC83974a<SDUITripsViewContentLineItemFactory> interfaceC83974a) {
        this.tripsContentLineItemFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsContentListFactoryImpl_Factory create(InterfaceC83974a<SDUITripsViewContentLineItemFactory> interfaceC83974a) {
        return new SDUITripsContentListFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsContentListFactoryImpl newInstance(SDUITripsViewContentLineItemFactory sDUITripsViewContentLineItemFactory) {
        return new SDUITripsContentListFactoryImpl(sDUITripsViewContentLineItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsContentListFactoryImpl get() {
        return newInstance(this.tripsContentLineItemFactoryProvider.get());
    }
}
