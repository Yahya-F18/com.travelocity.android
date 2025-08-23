package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsActionContainerActionFactoryImpl_Factory implements InterfaceC86007c<SDUITripsActionContainerActionFactoryImpl> {
    private final InterfaceC83974a<SDUITripsOpenDialogActionFactory> openDialogActionFactoryProvider;
    private final InterfaceC83974a<SDUITripsOpenMenuActionFactory> openMenuActionFactoryProvider;

    public SDUITripsActionContainerActionFactoryImpl_Factory(InterfaceC83974a<SDUITripsOpenDialogActionFactory> interfaceC83974a, InterfaceC83974a<SDUITripsOpenMenuActionFactory> interfaceC83974a2) {
        this.openDialogActionFactoryProvider = interfaceC83974a;
        this.openMenuActionFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsActionContainerActionFactoryImpl_Factory create(InterfaceC83974a<SDUITripsOpenDialogActionFactory> interfaceC83974a, InterfaceC83974a<SDUITripsOpenMenuActionFactory> interfaceC83974a2) {
        return new SDUITripsActionContainerActionFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsActionContainerActionFactoryImpl newInstance(SDUITripsOpenDialogActionFactory sDUITripsOpenDialogActionFactory, SDUITripsOpenMenuActionFactory sDUITripsOpenMenuActionFactory) {
        return new SDUITripsActionContainerActionFactoryImpl(sDUITripsOpenDialogActionFactory, sDUITripsOpenMenuActionFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsActionContainerActionFactoryImpl get() {
        return newInstance(this.openDialogActionFactoryProvider.get(), this.openMenuActionFactoryProvider.get());
    }
}
