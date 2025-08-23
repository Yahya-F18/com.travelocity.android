package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsOpenDialogActionFactoryImpl_Factory implements InterfaceC86007c<SDUITripsOpenDialogActionFactoryImpl> {
    private final InterfaceC83974a<SDUITripsModalDialogFactory> modalDialogFactoryProvider;

    public SDUITripsOpenDialogActionFactoryImpl_Factory(InterfaceC83974a<SDUITripsModalDialogFactory> interfaceC83974a) {
        this.modalDialogFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsOpenDialogActionFactoryImpl_Factory create(InterfaceC83974a<SDUITripsModalDialogFactory> interfaceC83974a) {
        return new SDUITripsOpenDialogActionFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsOpenDialogActionFactoryImpl newInstance(SDUITripsModalDialogFactory sDUITripsModalDialogFactory) {
        return new SDUITripsOpenDialogActionFactoryImpl(sDUITripsModalDialogFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsOpenDialogActionFactoryImpl get() {
        return newInstance(this.modalDialogFactoryProvider.get());
    }
}
