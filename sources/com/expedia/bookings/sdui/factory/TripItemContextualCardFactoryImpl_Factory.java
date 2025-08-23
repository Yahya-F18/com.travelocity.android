package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripItemContextualCardFactoryImpl_Factory implements InterfaceC86007c<TripItemContextualCardFactoryImpl> {
    private final InterfaceC83974a<TripsActionHandler> tripsActionHandlerProvider;

    public TripItemContextualCardFactoryImpl_Factory(InterfaceC83974a<TripsActionHandler> interfaceC83974a) {
        this.tripsActionHandlerProvider = interfaceC83974a;
    }

    public static TripItemContextualCardFactoryImpl_Factory create(InterfaceC83974a<TripsActionHandler> interfaceC83974a) {
        return new TripItemContextualCardFactoryImpl_Factory(interfaceC83974a);
    }

    public static TripItemContextualCardFactoryImpl newInstance(TripsActionHandler tripsActionHandler) {
        return new TripItemContextualCardFactoryImpl(tripsActionHandler);
    }

    @Override // xt3.InterfaceC83974a
    public TripItemContextualCardFactoryImpl get() {
        return newInstance(this.tripsActionHandlerProvider.get());
    }
}
