package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsHeaderFactoryImpl_Factory implements InterfaceC86007c<SDUITripsHeaderFactoryImpl> {
    private final InterfaceC83974a<SDUITripsSignalFactory> signalFactoryProvider;
    private final InterfaceC83974a<SDUITripsToolbarFactory> toolbarFactoryProvider;

    public SDUITripsHeaderFactoryImpl_Factory(InterfaceC83974a<SDUITripsToolbarFactory> interfaceC83974a, InterfaceC83974a<SDUITripsSignalFactory> interfaceC83974a2) {
        this.toolbarFactoryProvider = interfaceC83974a;
        this.signalFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsHeaderFactoryImpl_Factory create(InterfaceC83974a<SDUITripsToolbarFactory> interfaceC83974a, InterfaceC83974a<SDUITripsSignalFactory> interfaceC83974a2) {
        return new SDUITripsHeaderFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsHeaderFactoryImpl newInstance(SDUITripsToolbarFactory sDUITripsToolbarFactory, SDUITripsSignalFactory sDUITripsSignalFactory) {
        return new SDUITripsHeaderFactoryImpl(sDUITripsToolbarFactory, sDUITripsSignalFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsHeaderFactoryImpl get() {
        return newInstance(this.toolbarFactoryProvider.get(), this.signalFactoryProvider.get());
    }
}
