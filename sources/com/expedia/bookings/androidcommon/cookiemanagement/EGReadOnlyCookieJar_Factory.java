package com.expedia.bookings.androidcommon.cookiemanagement;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EGReadOnlyCookieJar_Factory implements InterfaceC86007c<EGReadOnlyCookieJar> {
    private final InterfaceC83974a<EGReadWriteCookieJar> egReadWriteCookieJarProvider;

    public EGReadOnlyCookieJar_Factory(InterfaceC83974a<EGReadWriteCookieJar> interfaceC83974a) {
        this.egReadWriteCookieJarProvider = interfaceC83974a;
    }

    public static EGReadOnlyCookieJar_Factory create(InterfaceC83974a<EGReadWriteCookieJar> interfaceC83974a) {
        return new EGReadOnlyCookieJar_Factory(interfaceC83974a);
    }

    public static EGReadOnlyCookieJar newInstance(EGReadWriteCookieJar eGReadWriteCookieJar) {
        return new EGReadOnlyCookieJar(eGReadWriteCookieJar);
    }

    @Override // xt3.InterfaceC83974a
    public EGReadOnlyCookieJar get() {
        return newInstance(this.egReadWriteCookieJarProvider.get());
    }
}
