package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsMediaGalleryFactoryImpl_Factory implements InterfaceC86007c<SDUITripsMediaGalleryFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsMediaGalleryFactoryImpl_Factory INSTANCE = new SDUITripsMediaGalleryFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsMediaGalleryFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsMediaGalleryFactoryImpl newInstance() {
        return new SDUITripsMediaGalleryFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsMediaGalleryFactoryImpl get() {
        return newInstance();
    }
}
