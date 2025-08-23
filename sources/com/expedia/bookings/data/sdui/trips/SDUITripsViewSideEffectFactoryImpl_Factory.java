package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsViewSideEffectFactoryImpl_Factory implements InterfaceC86007c<SDUITripsViewSideEffectFactoryImpl> {
    private final InterfaceC83974a<SDUITripsSideEffectActionFactory> sduiTripsActionFactoryProvider;

    public SDUITripsViewSideEffectFactoryImpl_Factory(InterfaceC83974a<SDUITripsSideEffectActionFactory> interfaceC83974a) {
        this.sduiTripsActionFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsViewSideEffectFactoryImpl_Factory create(InterfaceC83974a<SDUITripsSideEffectActionFactory> interfaceC83974a) {
        return new SDUITripsViewSideEffectFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsViewSideEffectFactoryImpl newInstance(SDUITripsSideEffectActionFactory sDUITripsSideEffectActionFactory) {
        return new SDUITripsViewSideEffectFactoryImpl(sDUITripsSideEffectActionFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsViewSideEffectFactoryImpl get() {
        return newInstance(this.sduiTripsActionFactoryProvider.get());
    }
}
