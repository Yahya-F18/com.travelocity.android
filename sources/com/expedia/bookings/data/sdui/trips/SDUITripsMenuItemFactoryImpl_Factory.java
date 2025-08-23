package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsMenuItemFactoryImpl_Factory implements InterfaceC86007c<SDUITripsMenuItemFactoryImpl> {
    private final InterfaceC83974a<SDUITripsMenuListItemActionFactory> menuListItemActionFactoryProvider;
    private final InterfaceC83974a<SDUITripsSignalFactory> signalFactoryProvider;
    private final InterfaceC83974a<SDUITripsToggleActionFactory> toggleActionFactoryProvider;

    public SDUITripsMenuItemFactoryImpl_Factory(InterfaceC83974a<SDUITripsMenuListItemActionFactory> interfaceC83974a, InterfaceC83974a<SDUITripsToggleActionFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsSignalFactory> interfaceC83974a3) {
        this.menuListItemActionFactoryProvider = interfaceC83974a;
        this.toggleActionFactoryProvider = interfaceC83974a2;
        this.signalFactoryProvider = interfaceC83974a3;
    }

    public static SDUITripsMenuItemFactoryImpl_Factory create(InterfaceC83974a<SDUITripsMenuListItemActionFactory> interfaceC83974a, InterfaceC83974a<SDUITripsToggleActionFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsSignalFactory> interfaceC83974a3) {
        return new SDUITripsMenuItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SDUITripsMenuItemFactoryImpl newInstance(SDUITripsMenuListItemActionFactory sDUITripsMenuListItemActionFactory, SDUITripsToggleActionFactory sDUITripsToggleActionFactory, SDUITripsSignalFactory sDUITripsSignalFactory) {
        return new SDUITripsMenuItemFactoryImpl(sDUITripsMenuListItemActionFactory, sDUITripsToggleActionFactory, sDUITripsSignalFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsMenuItemFactoryImpl get() {
        return newInstance(this.menuListItemActionFactoryProvider.get(), this.toggleActionFactoryProvider.get(), this.signalFactoryProvider.get());
    }
}
