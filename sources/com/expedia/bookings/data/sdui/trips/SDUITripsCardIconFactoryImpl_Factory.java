package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsCardIconFactoryImpl_Factory implements InterfaceC86007c<SDUITripsCardIconFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionOrActionContainerFactory> actionFactoryProvider;
    private final InterfaceC83974a<SDUITripsToggleActionFactory> toggleActionFactoryProvider;

    public SDUITripsCardIconFactoryImpl_Factory(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a, InterfaceC83974a<SDUITripsToggleActionFactory> interfaceC83974a2) {
        this.actionFactoryProvider = interfaceC83974a;
        this.toggleActionFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsCardIconFactoryImpl_Factory create(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a, InterfaceC83974a<SDUITripsToggleActionFactory> interfaceC83974a2) {
        return new SDUITripsCardIconFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsCardIconFactoryImpl newInstance(SDUITripsActionOrActionContainerFactory sDUITripsActionOrActionContainerFactory, SDUITripsToggleActionFactory sDUITripsToggleActionFactory) {
        return new SDUITripsCardIconFactoryImpl(sDUITripsActionOrActionContainerFactory, sDUITripsToggleActionFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsCardIconFactoryImpl get() {
        return newInstance(this.actionFactoryProvider.get(), this.toggleActionFactoryProvider.get());
    }
}
