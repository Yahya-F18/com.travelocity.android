package com.expedia.bookings.androidcommon.cookiemanagement.util;

import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ABOVCookieUtil_Factory implements InterfaceC86007c<ABOVCookieUtil> {
    private final InterfaceC83974a<EGCookieHandler> handlerProvider;

    public ABOVCookieUtil_Factory(InterfaceC83974a<EGCookieHandler> interfaceC83974a) {
        this.handlerProvider = interfaceC83974a;
    }

    public static ABOVCookieUtil_Factory create(InterfaceC83974a<EGCookieHandler> interfaceC83974a) {
        return new ABOVCookieUtil_Factory(interfaceC83974a);
    }

    public static ABOVCookieUtil newInstance(EGCookieHandler eGCookieHandler) {
        return new ABOVCookieUtil(eGCookieHandler);
    }

    @Override // xt3.InterfaceC83974a
    public ABOVCookieUtil get() {
        return newInstance(this.handlerProvider.get());
    }
}
