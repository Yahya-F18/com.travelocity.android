package com.expedia.bookings.data.sdui;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIClickstreamAnalyticsFactoryImpl_Factory implements InterfaceC86007c<SDUIClickstreamAnalyticsFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUIClickstreamAnalyticsFactoryImpl_Factory INSTANCE = new SDUIClickstreamAnalyticsFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUIClickstreamAnalyticsFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUIClickstreamAnalyticsFactoryImpl newInstance() {
        return new SDUIClickstreamAnalyticsFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUIClickstreamAnalyticsFactoryImpl get() {
        return newInstance();
    }
}
