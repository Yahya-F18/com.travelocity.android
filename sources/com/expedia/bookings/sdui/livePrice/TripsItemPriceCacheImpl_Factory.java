package com.expedia.bookings.sdui.livePrice;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsItemPriceCacheImpl_Factory implements InterfaceC86007c<TripsItemPriceCacheImpl> {

    public static final class InstanceHolder {
        private static final TripsItemPriceCacheImpl_Factory INSTANCE = new TripsItemPriceCacheImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsItemPriceCacheImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsItemPriceCacheImpl newInstance() {
        return new TripsItemPriceCacheImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsItemPriceCacheImpl get() {
        return newInstance();
    }
}
