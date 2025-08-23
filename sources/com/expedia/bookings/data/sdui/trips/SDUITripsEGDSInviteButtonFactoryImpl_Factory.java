package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsEGDSInviteButtonFactoryImpl_Factory implements InterfaceC86007c<SDUITripsEGDSInviteButtonFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionOrActionContainerFactory> actionFactoryProvider;

    public SDUITripsEGDSInviteButtonFactoryImpl_Factory(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a) {
        this.actionFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsEGDSInviteButtonFactoryImpl_Factory create(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a) {
        return new SDUITripsEGDSInviteButtonFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsEGDSInviteButtonFactoryImpl newInstance(SDUITripsActionOrActionContainerFactory sDUITripsActionOrActionContainerFactory) {
        return new SDUITripsEGDSInviteButtonFactoryImpl(sDUITripsActionOrActionContainerFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsEGDSInviteButtonFactoryImpl get() {
        return newInstance(this.actionFactoryProvider.get());
    }
}
