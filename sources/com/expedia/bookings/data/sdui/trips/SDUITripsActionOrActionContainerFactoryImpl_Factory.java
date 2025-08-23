package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsActionOrActionContainerFactoryImpl_Factory implements InterfaceC86007c<SDUITripsActionOrActionContainerFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionContainerActionFactory> actionContainerActionFactoryProvider;
    private final InterfaceC83974a<SDUITripsActionFactory> actionFactoryProvider;

    public SDUITripsActionOrActionContainerFactoryImpl_Factory(InterfaceC83974a<SDUITripsActionFactory> interfaceC83974a, InterfaceC83974a<SDUITripsActionContainerActionFactory> interfaceC83974a2) {
        this.actionFactoryProvider = interfaceC83974a;
        this.actionContainerActionFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsActionOrActionContainerFactoryImpl_Factory create(InterfaceC83974a<SDUITripsActionFactory> interfaceC83974a, InterfaceC83974a<SDUITripsActionContainerActionFactory> interfaceC83974a2) {
        return new SDUITripsActionOrActionContainerFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsActionOrActionContainerFactoryImpl newInstance(SDUITripsActionFactory sDUITripsActionFactory, SDUITripsActionContainerActionFactory sDUITripsActionContainerActionFactory) {
        return new SDUITripsActionOrActionContainerFactoryImpl(sDUITripsActionFactory, sDUITripsActionContainerActionFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsActionOrActionContainerFactoryImpl get() {
        return newInstance(this.actionFactoryProvider.get(), this.actionContainerActionFactoryProvider.get());
    }
}
