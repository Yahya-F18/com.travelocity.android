package com.expedia.bookings.storefront.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripPlanningFullBleedImageItemFactoryImpl_Factory implements InterfaceC86007c<TripPlanningFullBleedImageItemFactoryImpl> {

    public static final class InstanceHolder {
        private static final TripPlanningFullBleedImageItemFactoryImpl_Factory INSTANCE = new TripPlanningFullBleedImageItemFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripPlanningFullBleedImageItemFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripPlanningFullBleedImageItemFactoryImpl newInstance() {
        return new TripPlanningFullBleedImageItemFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningFullBleedImageItemFactoryImpl get() {
        return newInstance();
    }
}
