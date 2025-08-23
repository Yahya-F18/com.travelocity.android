package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsAvatarGroupFactoryImpl_Factory implements InterfaceC86007c<SDUITripsAvatarGroupFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionFactory> actionFactoryProvider;

    public SDUITripsAvatarGroupFactoryImpl_Factory(InterfaceC83974a<SDUITripsActionFactory> interfaceC83974a) {
        this.actionFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsAvatarGroupFactoryImpl_Factory create(InterfaceC83974a<SDUITripsActionFactory> interfaceC83974a) {
        return new SDUITripsAvatarGroupFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsAvatarGroupFactoryImpl newInstance(SDUITripsActionFactory sDUITripsActionFactory) {
        return new SDUITripsAvatarGroupFactoryImpl(sDUITripsActionFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsAvatarGroupFactoryImpl get() {
        return newInstance(this.actionFactoryProvider.get());
    }
}
