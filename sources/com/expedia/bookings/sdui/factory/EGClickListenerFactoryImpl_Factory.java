package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EGClickListenerFactoryImpl_Factory implements InterfaceC86007c<EGClickListenerFactoryImpl> {
    private final InterfaceC83974a<TripsActionHandler> actionHandlerProvider;
    private final InterfaceC83974a<TripsActionFactory> tripsActionFactoryProvider;

    public EGClickListenerFactoryImpl_Factory(InterfaceC83974a<TripsActionHandler> interfaceC83974a, InterfaceC83974a<TripsActionFactory> interfaceC83974a2) {
        this.actionHandlerProvider = interfaceC83974a;
        this.tripsActionFactoryProvider = interfaceC83974a2;
    }

    public static EGClickListenerFactoryImpl_Factory create(InterfaceC83974a<TripsActionHandler> interfaceC83974a, InterfaceC83974a<TripsActionFactory> interfaceC83974a2) {
        return new EGClickListenerFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static EGClickListenerFactoryImpl newInstance(TripsActionHandler tripsActionHandler, TripsActionFactory tripsActionFactory) {
        return new EGClickListenerFactoryImpl(tripsActionHandler, tripsActionFactory);
    }

    @Override // xt3.InterfaceC83974a
    public EGClickListenerFactoryImpl get() {
        return newInstance(this.actionHandlerProvider.get(), this.tripsActionFactoryProvider.get());
    }
}
