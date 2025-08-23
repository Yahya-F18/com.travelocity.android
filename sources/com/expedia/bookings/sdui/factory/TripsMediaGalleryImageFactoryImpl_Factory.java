package com.expedia.bookings.sdui.factory;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsMediaGalleryImageFactoryImpl_Factory implements InterfaceC86007c<TripsMediaGalleryImageFactoryImpl> {

    public static final class InstanceHolder {
        private static final TripsMediaGalleryImageFactoryImpl_Factory INSTANCE = new TripsMediaGalleryImageFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsMediaGalleryImageFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsMediaGalleryImageFactoryImpl newInstance() {
        return new TripsMediaGalleryImageFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsMediaGalleryImageFactoryImpl get() {
        return newInstance();
    }
}
