package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIUriFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsActionFactoryImpl_Factory implements InterfaceC86007c<SDUITripsActionFactoryImpl> {
    private final InterfaceC83974a<SDUITripsEmitSignalFactory> emitSignalFactoryProvider;
    private final InterfaceC83974a<SDUITripsFullScreenDialogActionFactory> fullScreenDialogActionFactoryProvider;
    private final InterfaceC83974a<SDUIUriFactory> uriFactoryProvider;

    public SDUITripsActionFactoryImpl_Factory(InterfaceC83974a<SDUIUriFactory> interfaceC83974a, InterfaceC83974a<SDUITripsFullScreenDialogActionFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsEmitSignalFactory> interfaceC83974a3) {
        this.uriFactoryProvider = interfaceC83974a;
        this.fullScreenDialogActionFactoryProvider = interfaceC83974a2;
        this.emitSignalFactoryProvider = interfaceC83974a3;
    }

    public static SDUITripsActionFactoryImpl_Factory create(InterfaceC83974a<SDUIUriFactory> interfaceC83974a, InterfaceC83974a<SDUITripsFullScreenDialogActionFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsEmitSignalFactory> interfaceC83974a3) {
        return new SDUITripsActionFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SDUITripsActionFactoryImpl newInstance(SDUIUriFactory sDUIUriFactory, SDUITripsFullScreenDialogActionFactory sDUITripsFullScreenDialogActionFactory, SDUITripsEmitSignalFactory sDUITripsEmitSignalFactory) {
        return new SDUITripsActionFactoryImpl(sDUIUriFactory, sDUITripsFullScreenDialogActionFactory, sDUITripsEmitSignalFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsActionFactoryImpl get() {
        return newInstance(this.uriFactoryProvider.get(), this.fullScreenDialogActionFactoryProvider.get(), this.emitSignalFactoryProvider.get());
    }
}
