package com.expedia.hotels.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BitmapProvider_Factory implements InterfaceC86007c<BitmapProvider> {

    public static final class InstanceHolder {
        private static final BitmapProvider_Factory INSTANCE = new BitmapProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static BitmapProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BitmapProvider newInstance() {
        return new BitmapProvider();
    }

    @Override // xt3.InterfaceC83974a
    public BitmapProvider get() {
        return newInstance();
    }
}
