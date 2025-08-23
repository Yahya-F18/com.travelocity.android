package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import com.expedia.trips.common.navigation.TripsNavigator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsEducationCardFactoryImpl_Factory implements InterfaceC86007c<TripsEducationCardFactoryImpl> {
    private final InterfaceC83974a<TripsActionHandler> tripsActionHandlerProvider;
    private final InterfaceC83974a<TripsNavigator> tripsNavigatorProvider;

    public TripsEducationCardFactoryImpl_Factory(InterfaceC83974a<TripsActionHandler> interfaceC83974a, InterfaceC83974a<TripsNavigator> interfaceC83974a2) {
        this.tripsActionHandlerProvider = interfaceC83974a;
        this.tripsNavigatorProvider = interfaceC83974a2;
    }

    public static TripsEducationCardFactoryImpl_Factory create(InterfaceC83974a<TripsActionHandler> interfaceC83974a, InterfaceC83974a<TripsNavigator> interfaceC83974a2) {
        return new TripsEducationCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsEducationCardFactoryImpl newInstance(TripsActionHandler tripsActionHandler, TripsNavigator tripsNavigator) {
        return new TripsEducationCardFactoryImpl(tripsActionHandler, tripsNavigator);
    }

    @Override // xt3.InterfaceC83974a
    public TripsEducationCardFactoryImpl get() {
        return newInstance(this.tripsActionHandlerProvider.get(), this.tripsNavigatorProvider.get());
    }
}
