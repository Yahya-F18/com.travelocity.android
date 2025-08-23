package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsToggleActionFactoryImpl_Factory implements InterfaceC86007c<SDUITripsToggleActionFactoryImpl> {
    private final InterfaceC83974a<SDUITripsEmitSignalFactory> emitSignalFactoryProvider;

    public SDUITripsToggleActionFactoryImpl_Factory(InterfaceC83974a<SDUITripsEmitSignalFactory> interfaceC83974a) {
        this.emitSignalFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsToggleActionFactoryImpl_Factory create(InterfaceC83974a<SDUITripsEmitSignalFactory> interfaceC83974a) {
        return new SDUITripsToggleActionFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsToggleActionFactoryImpl newInstance(SDUITripsEmitSignalFactory sDUITripsEmitSignalFactory) {
        return new SDUITripsToggleActionFactoryImpl(sDUITripsEmitSignalFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsToggleActionFactoryImpl get() {
        return newInstance(this.emitSignalFactoryProvider.get());
    }
}
