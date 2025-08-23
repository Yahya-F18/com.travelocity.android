package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsViewContentItemFactoryImpl_Factory implements InterfaceC86007c<SDUITripsViewContentItemFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionOrActionContainerFactory> actionFactoryProvider;

    public SDUITripsViewContentItemFactoryImpl_Factory(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a) {
        this.actionFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsViewContentItemFactoryImpl_Factory create(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a) {
        return new SDUITripsViewContentItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsViewContentItemFactoryImpl newInstance(SDUITripsActionOrActionContainerFactory sDUITripsActionOrActionContainerFactory) {
        return new SDUITripsViewContentItemFactoryImpl(sDUITripsActionOrActionContainerFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsViewContentItemFactoryImpl get() {
        return newInstance(this.actionFactoryProvider.get());
    }
}
