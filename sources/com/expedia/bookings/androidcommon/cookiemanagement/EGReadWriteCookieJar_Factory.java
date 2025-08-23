package com.expedia.bookings.androidcommon.cookiemanagement;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EGReadWriteCookieJar_Factory implements InterfaceC86007c<EGReadWriteCookieJar> {
    private final InterfaceC83974a<OkHttpCookieHandler> cookieHandlerProvider;

    public EGReadWriteCookieJar_Factory(InterfaceC83974a<OkHttpCookieHandler> interfaceC83974a) {
        this.cookieHandlerProvider = interfaceC83974a;
    }

    public static EGReadWriteCookieJar_Factory create(InterfaceC83974a<OkHttpCookieHandler> interfaceC83974a) {
        return new EGReadWriteCookieJar_Factory(interfaceC83974a);
    }

    public static EGReadWriteCookieJar newInstance(OkHttpCookieHandler okHttpCookieHandler) {
        return new EGReadWriteCookieJar(okHttpCookieHandler);
    }

    @Override // xt3.InterfaceC83974a
    public EGReadWriteCookieJar get() {
        return newInstance(this.cookieHandlerProvider.get());
    }
}
