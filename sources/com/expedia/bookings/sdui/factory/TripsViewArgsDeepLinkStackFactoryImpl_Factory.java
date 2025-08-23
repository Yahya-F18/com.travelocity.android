package com.expedia.bookings.sdui.factory;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsViewArgsDeepLinkStackFactoryImpl_Factory implements InterfaceC86007c<TripsViewArgsDeepLinkStackFactoryImpl> {

    public static final class InstanceHolder {
        private static final TripsViewArgsDeepLinkStackFactoryImpl_Factory INSTANCE = new TripsViewArgsDeepLinkStackFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsViewArgsDeepLinkStackFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsViewArgsDeepLinkStackFactoryImpl newInstance() {
        return new TripsViewArgsDeepLinkStackFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsViewArgsDeepLinkStackFactoryImpl get() {
        return newInstance();
    }
}
