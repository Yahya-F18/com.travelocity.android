package com.expedia.bookings.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CookieParser_Factory implements InterfaceC86007c<CookieParser> {

    public static final class InstanceHolder {
        private static final CookieParser_Factory INSTANCE = new CookieParser_Factory();

        private InstanceHolder() {
        }
    }

    public static CookieParser_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CookieParser newInstance() {
        return new CookieParser();
    }

    @Override // xt3.InterfaceC83974a
    public CookieParser get() {
        return newInstance();
    }
}
