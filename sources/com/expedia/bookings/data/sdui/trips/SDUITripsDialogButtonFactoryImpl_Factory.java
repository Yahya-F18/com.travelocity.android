package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsDialogButtonFactoryImpl_Factory implements InterfaceC86007c<SDUITripsDialogButtonFactoryImpl> {
    private final InterfaceC83974a<SDUITripsDialogButtonActionFactory> actionFactoryProvider;

    public SDUITripsDialogButtonFactoryImpl_Factory(InterfaceC83974a<SDUITripsDialogButtonActionFactory> interfaceC83974a) {
        this.actionFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsDialogButtonFactoryImpl_Factory create(InterfaceC83974a<SDUITripsDialogButtonActionFactory> interfaceC83974a) {
        return new SDUITripsDialogButtonFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsDialogButtonFactoryImpl newInstance(SDUITripsDialogButtonActionFactory sDUITripsDialogButtonActionFactory) {
        return new SDUITripsDialogButtonFactoryImpl(sDUITripsDialogButtonActionFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsDialogButtonFactoryImpl get() {
        return newInstance(this.actionFactoryProvider.get());
    }
}
