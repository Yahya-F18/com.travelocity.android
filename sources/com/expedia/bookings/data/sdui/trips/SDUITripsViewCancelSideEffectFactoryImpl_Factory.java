package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsViewCancelSideEffectFactoryImpl_Factory implements InterfaceC86007c<SDUITripsViewCancelSideEffectFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionFactory> sduiTripsActionFactoryProvider;
    private final InterfaceC83974a<SDUITripsToastFactory> sduiTripsToastFactoryProvider;

    public SDUITripsViewCancelSideEffectFactoryImpl_Factory(InterfaceC83974a<SDUITripsToastFactory> interfaceC83974a, InterfaceC83974a<SDUITripsActionFactory> interfaceC83974a2) {
        this.sduiTripsToastFactoryProvider = interfaceC83974a;
        this.sduiTripsActionFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsViewCancelSideEffectFactoryImpl_Factory create(InterfaceC83974a<SDUITripsToastFactory> interfaceC83974a, InterfaceC83974a<SDUITripsActionFactory> interfaceC83974a2) {
        return new SDUITripsViewCancelSideEffectFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsViewCancelSideEffectFactoryImpl newInstance(SDUITripsToastFactory sDUITripsToastFactory, SDUITripsActionFactory sDUITripsActionFactory) {
        return new SDUITripsViewCancelSideEffectFactoryImpl(sDUITripsToastFactory, sDUITripsActionFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsViewCancelSideEffectFactoryImpl get() {
        return newInstance(this.sduiTripsToastFactoryProvider.get(), this.sduiTripsActionFactoryProvider.get());
    }
}
