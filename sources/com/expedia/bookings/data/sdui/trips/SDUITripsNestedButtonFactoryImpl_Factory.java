package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsNestedButtonFactoryImpl_Factory implements InterfaceC86007c<SDUITripsNestedButtonFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionFactory> actionFactoryProvider;

    public SDUITripsNestedButtonFactoryImpl_Factory(InterfaceC83974a<SDUITripsActionFactory> interfaceC83974a) {
        this.actionFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsNestedButtonFactoryImpl_Factory create(InterfaceC83974a<SDUITripsActionFactory> interfaceC83974a) {
        return new SDUITripsNestedButtonFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsNestedButtonFactoryImpl newInstance(SDUITripsActionFactory sDUITripsActionFactory) {
        return new SDUITripsNestedButtonFactoryImpl(sDUITripsActionFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsNestedButtonFactoryImpl get() {
        return newInstance(this.actionFactoryProvider.get());
    }
}
