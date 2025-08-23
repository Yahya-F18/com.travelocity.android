package com.expedia.bookings.androidcommon.cookiemanagement;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class CookieFactoryImpl_Factory implements InterfaceC86007c<CookieFactoryImpl> {
    private final InterfaceC83974a<EGCookieManagementLogger> loggerProvider;

    public CookieFactoryImpl_Factory(InterfaceC83974a<EGCookieManagementLogger> interfaceC83974a) {
        this.loggerProvider = interfaceC83974a;
    }

    public static CookieFactoryImpl_Factory create(InterfaceC83974a<EGCookieManagementLogger> interfaceC83974a) {
        return new CookieFactoryImpl_Factory(interfaceC83974a);
    }

    public static CookieFactoryImpl newInstance(EGCookieManagementLogger eGCookieManagementLogger) {
        return new CookieFactoryImpl(eGCookieManagementLogger);
    }

    @Override // xt3.InterfaceC83974a
    public CookieFactoryImpl get() {
        return newInstance(this.loggerProvider.get());
    }
}
