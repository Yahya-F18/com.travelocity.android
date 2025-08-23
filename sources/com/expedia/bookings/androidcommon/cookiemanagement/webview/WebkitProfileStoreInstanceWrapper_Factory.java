package com.expedia.bookings.androidcommon.cookiemanagement.webview;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class WebkitProfileStoreInstanceWrapper_Factory implements InterfaceC86007c<WebkitProfileStoreInstanceWrapper> {

    public static final class InstanceHolder {
        private static final WebkitProfileStoreInstanceWrapper_Factory INSTANCE = new WebkitProfileStoreInstanceWrapper_Factory();

        private InstanceHolder() {
        }
    }

    public static WebkitProfileStoreInstanceWrapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static WebkitProfileStoreInstanceWrapper newInstance() {
        return new WebkitProfileStoreInstanceWrapper();
    }

    @Override // xt3.InterfaceC83974a
    public WebkitProfileStoreInstanceWrapper get() {
        return newInstance();
    }
}
