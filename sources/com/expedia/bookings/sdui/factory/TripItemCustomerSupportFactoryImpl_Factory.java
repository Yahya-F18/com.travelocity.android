package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripItemCustomerSupportFactoryImpl_Factory implements InterfaceC86007c<TripItemCustomerSupportFactoryImpl> {
    private final InterfaceC83974a<TripsActionHandler> tripsActionHandlerProvider;

    public TripItemCustomerSupportFactoryImpl_Factory(InterfaceC83974a<TripsActionHandler> interfaceC83974a) {
        this.tripsActionHandlerProvider = interfaceC83974a;
    }

    public static TripItemCustomerSupportFactoryImpl_Factory create(InterfaceC83974a<TripsActionHandler> interfaceC83974a) {
        return new TripItemCustomerSupportFactoryImpl_Factory(interfaceC83974a);
    }

    public static TripItemCustomerSupportFactoryImpl newInstance(TripsActionHandler tripsActionHandler) {
        return new TripItemCustomerSupportFactoryImpl(tripsActionHandler);
    }

    @Override // xt3.InterfaceC83974a
    public TripItemCustomerSupportFactoryImpl get() {
        return newInstance(this.tripsActionHandlerProvider.get());
    }
}
