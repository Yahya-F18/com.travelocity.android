package com.expedia.bookings.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarWebViewTracking_Factory implements InterfaceC86007c<CarWebViewTracking> {

    public static final class InstanceHolder {
        private static final CarWebViewTracking_Factory INSTANCE = new CarWebViewTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static CarWebViewTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CarWebViewTracking newInstance() {
        return new CarWebViewTracking();
    }

    @Override // xt3.InterfaceC83974a
    public CarWebViewTracking get() {
        return newInstance();
    }
}
