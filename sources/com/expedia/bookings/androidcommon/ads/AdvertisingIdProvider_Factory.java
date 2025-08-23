package com.expedia.bookings.androidcommon.ads;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AdvertisingIdProvider_Factory implements InterfaceC86007c<AdvertisingIdProvider> {

    public static final class InstanceHolder {
        private static final AdvertisingIdProvider_Factory INSTANCE = new AdvertisingIdProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static AdvertisingIdProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AdvertisingIdProvider newInstance() {
        return new AdvertisingIdProvider();
    }

    @Override // xt3.InterfaceC83974a
    public AdvertisingIdProvider get() {
        return newInstance();
    }
}
