package com.expedia.bookings.data.sdui;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIImpressionEventTrackingFactoryImpl_Factory implements InterfaceC86007c<SDUIImpressionEventTrackingFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUIImpressionEventTrackingFactoryImpl_Factory INSTANCE = new SDUIImpressionEventTrackingFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUIImpressionEventTrackingFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUIImpressionEventTrackingFactoryImpl newInstance() {
        return new SDUIImpressionEventTrackingFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUIImpressionEventTrackingFactoryImpl get() {
        return newInstance();
    }
}
