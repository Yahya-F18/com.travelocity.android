package com.expedia.bookings.androidcommon.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BundleProvider_Factory implements InterfaceC86007c<BundleProvider> {

    public static final class InstanceHolder {
        private static final BundleProvider_Factory INSTANCE = new BundleProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static BundleProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BundleProvider newInstance() {
        return new BundleProvider();
    }

    @Override // xt3.InterfaceC83974a
    public BundleProvider get() {
        return newInstance();
    }
}
