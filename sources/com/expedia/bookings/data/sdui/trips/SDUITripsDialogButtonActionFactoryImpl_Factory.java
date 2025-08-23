package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsDialogButtonActionFactoryImpl_Factory implements InterfaceC86007c<SDUITripsDialogButtonActionFactoryImpl> {
    private final InterfaceC83974a<SDUITripsEmitSignalFactory> emitSignalFactoryProvider;

    public SDUITripsDialogButtonActionFactoryImpl_Factory(InterfaceC83974a<SDUITripsEmitSignalFactory> interfaceC83974a) {
        this.emitSignalFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsDialogButtonActionFactoryImpl_Factory create(InterfaceC83974a<SDUITripsEmitSignalFactory> interfaceC83974a) {
        return new SDUITripsDialogButtonActionFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsDialogButtonActionFactoryImpl newInstance(SDUITripsEmitSignalFactory sDUITripsEmitSignalFactory) {
        return new SDUITripsDialogButtonActionFactoryImpl(sDUITripsEmitSignalFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsDialogButtonActionFactoryImpl get() {
        return newInstance(this.emitSignalFactoryProvider.get());
    }
}
