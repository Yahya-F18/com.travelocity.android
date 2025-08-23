package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsOpenMenuActionFactoryImpl_Factory implements InterfaceC86007c<SDUITripsOpenMenuActionFactoryImpl> {
    private final InterfaceC83974a<SDUITripsMenuItemFactory> menuItemFactoryProvider;

    public SDUITripsOpenMenuActionFactoryImpl_Factory(InterfaceC83974a<SDUITripsMenuItemFactory> interfaceC83974a) {
        this.menuItemFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsOpenMenuActionFactoryImpl_Factory create(InterfaceC83974a<SDUITripsMenuItemFactory> interfaceC83974a) {
        return new SDUITripsOpenMenuActionFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsOpenMenuActionFactoryImpl newInstance(SDUITripsMenuItemFactory sDUITripsMenuItemFactory) {
        return new SDUITripsOpenMenuActionFactoryImpl(sDUITripsMenuItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsOpenMenuActionFactoryImpl get() {
        return newInstance(this.menuItemFactoryProvider.get());
    }
}
