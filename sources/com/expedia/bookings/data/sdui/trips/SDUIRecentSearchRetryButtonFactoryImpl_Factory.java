package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIRecentSearchRetryButtonFactoryImpl_Factory implements InterfaceC86007c<SDUIRecentSearchRetryButtonFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUIRecentSearchRetryButtonFactoryImpl_Factory INSTANCE = new SDUIRecentSearchRetryButtonFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUIRecentSearchRetryButtonFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUIRecentSearchRetryButtonFactoryImpl newInstance() {
        return new SDUIRecentSearchRetryButtonFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUIRecentSearchRetryButtonFactoryImpl get() {
        return newInstance();
    }
}
