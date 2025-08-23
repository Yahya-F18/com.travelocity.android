package com.expedia.bookings.sdui.factory;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsMenuItemFactoryImpl_Factory implements InterfaceC86007c<TripsMenuItemFactoryImpl> {
    private final InterfaceC83974a<TripsMenuItemToggleFactory> menuItemToggleFactoryProvider;
    private final InterfaceC83974a<TripsMenuListItemFactory> menuListItemFactoryProvider;
    private final InterfaceC83974a<TripsMenuListTitleFactory> menuListTitleFactoryProvider;
    private final InterfaceC83974a<TripsMenuTitleFactory> menuTitleFactoryProvider;

    public TripsMenuItemFactoryImpl_Factory(InterfaceC83974a<TripsMenuTitleFactory> interfaceC83974a, InterfaceC83974a<TripsMenuListTitleFactory> interfaceC83974a2, InterfaceC83974a<TripsMenuListItemFactory> interfaceC83974a3, InterfaceC83974a<TripsMenuItemToggleFactory> interfaceC83974a4) {
        this.menuTitleFactoryProvider = interfaceC83974a;
        this.menuListTitleFactoryProvider = interfaceC83974a2;
        this.menuListItemFactoryProvider = interfaceC83974a3;
        this.menuItemToggleFactoryProvider = interfaceC83974a4;
    }

    public static TripsMenuItemFactoryImpl_Factory create(InterfaceC83974a<TripsMenuTitleFactory> interfaceC83974a, InterfaceC83974a<TripsMenuListTitleFactory> interfaceC83974a2, InterfaceC83974a<TripsMenuListItemFactory> interfaceC83974a3, InterfaceC83974a<TripsMenuItemToggleFactory> interfaceC83974a4) {
        return new TripsMenuItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripsMenuItemFactoryImpl newInstance(TripsMenuTitleFactory tripsMenuTitleFactory, TripsMenuListTitleFactory tripsMenuListTitleFactory, TripsMenuListItemFactory tripsMenuListItemFactory, TripsMenuItemToggleFactory tripsMenuItemToggleFactory) {
        return new TripsMenuItemFactoryImpl(tripsMenuTitleFactory, tripsMenuListTitleFactory, tripsMenuListItemFactory, tripsMenuItemToggleFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsMenuItemFactoryImpl get() {
        return newInstance(this.menuTitleFactoryProvider.get(), this.menuListTitleFactoryProvider.get(), this.menuListItemFactoryProvider.get(), this.menuItemToggleFactoryProvider.get());
    }
}
