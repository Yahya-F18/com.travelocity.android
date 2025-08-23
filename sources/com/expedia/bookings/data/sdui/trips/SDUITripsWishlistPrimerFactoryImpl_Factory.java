package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsWishlistPrimerFactoryImpl_Factory implements InterfaceC86007c<SDUITripsWishlistPrimerFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsWishlistPrimerFactoryImpl_Factory INSTANCE = new SDUITripsWishlistPrimerFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsWishlistPrimerFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsWishlistPrimerFactoryImpl newInstance() {
        return new SDUITripsWishlistPrimerFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsWishlistPrimerFactoryImpl get() {
        return newInstance();
    }
}
