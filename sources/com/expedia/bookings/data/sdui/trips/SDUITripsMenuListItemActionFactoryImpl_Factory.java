package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsMenuListItemActionFactoryImpl_Factory implements InterfaceC86007c<SDUITripsMenuListItemActionFactoryImpl> {
    private final InterfaceC83974a<SDUITripsLinkActionFactory> linkActionFactoryProvider;
    private final InterfaceC83974a<SDUITripsOpenDialogActionFactory> openDialogActionFactoryProvider;

    public SDUITripsMenuListItemActionFactoryImpl_Factory(InterfaceC83974a<SDUITripsLinkActionFactory> interfaceC83974a, InterfaceC83974a<SDUITripsOpenDialogActionFactory> interfaceC83974a2) {
        this.linkActionFactoryProvider = interfaceC83974a;
        this.openDialogActionFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsMenuListItemActionFactoryImpl_Factory create(InterfaceC83974a<SDUITripsLinkActionFactory> interfaceC83974a, InterfaceC83974a<SDUITripsOpenDialogActionFactory> interfaceC83974a2) {
        return new SDUITripsMenuListItemActionFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsMenuListItemActionFactoryImpl newInstance(SDUITripsLinkActionFactory sDUITripsLinkActionFactory, SDUITripsOpenDialogActionFactory sDUITripsOpenDialogActionFactory) {
        return new SDUITripsMenuListItemActionFactoryImpl(sDUITripsLinkActionFactory, sDUITripsOpenDialogActionFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsMenuListItemActionFactoryImpl get() {
        return newInstance(this.linkActionFactoryProvider.get(), this.openDialogActionFactoryProvider.get());
    }
}
