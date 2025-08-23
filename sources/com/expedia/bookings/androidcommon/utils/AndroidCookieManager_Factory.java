package com.expedia.bookings.androidcommon.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AndroidCookieManager_Factory implements InterfaceC86007c<AndroidCookieManager> {

    public static final class InstanceHolder {
        private static final AndroidCookieManager_Factory INSTANCE = new AndroidCookieManager_Factory();

        private InstanceHolder() {
        }
    }

    public static AndroidCookieManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AndroidCookieManager newInstance() {
        return new AndroidCookieManager();
    }

    @Override // xt3.InterfaceC83974a
    public AndroidCookieManager get() {
        return newInstance();
    }
}
