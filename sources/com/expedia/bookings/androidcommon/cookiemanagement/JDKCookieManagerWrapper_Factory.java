package com.expedia.bookings.androidcommon.cookiemanagement;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class JDKCookieManagerWrapper_Factory implements InterfaceC86007c<JDKCookieManagerWrapper> {

    public static final class InstanceHolder {
        private static final JDKCookieManagerWrapper_Factory INSTANCE = new JDKCookieManagerWrapper_Factory();

        private InstanceHolder() {
        }
    }

    public static JDKCookieManagerWrapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static JDKCookieManagerWrapper newInstance() {
        return new JDKCookieManagerWrapper();
    }

    @Override // xt3.InterfaceC83974a
    public JDKCookieManagerWrapper get() {
        return newInstance();
    }
}
