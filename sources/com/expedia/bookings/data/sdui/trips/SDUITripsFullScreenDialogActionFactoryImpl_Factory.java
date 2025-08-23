package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsFullScreenDialogActionFactoryImpl_Factory implements InterfaceC86007c<SDUITripsFullScreenDialogActionFactoryImpl> {
    private final InterfaceC83974a<SDUITripsFullScreenDialogFactory> tripsFullScreenDialogFactoryProvider;

    public SDUITripsFullScreenDialogActionFactoryImpl_Factory(InterfaceC83974a<SDUITripsFullScreenDialogFactory> interfaceC83974a) {
        this.tripsFullScreenDialogFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsFullScreenDialogActionFactoryImpl_Factory create(InterfaceC83974a<SDUITripsFullScreenDialogFactory> interfaceC83974a) {
        return new SDUITripsFullScreenDialogActionFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsFullScreenDialogActionFactoryImpl newInstance(SDUITripsFullScreenDialogFactory sDUITripsFullScreenDialogFactory) {
        return new SDUITripsFullScreenDialogActionFactoryImpl(sDUITripsFullScreenDialogFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsFullScreenDialogActionFactoryImpl get() {
        return newInstance(this.tripsFullScreenDialogFactoryProvider.get());
    }
}
