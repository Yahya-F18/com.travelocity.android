package com.expedia.hotels.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelErrorTrackingImpl_Factory implements InterfaceC86007c<HotelErrorTrackingImpl> {

    public static final class InstanceHolder {
        private static final HotelErrorTrackingImpl_Factory INSTANCE = new HotelErrorTrackingImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static HotelErrorTrackingImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HotelErrorTrackingImpl newInstance() {
        return new HotelErrorTrackingImpl();
    }

    @Override // xt3.InterfaceC83974a
    public HotelErrorTrackingImpl get() {
        return newInstance();
    }
}
