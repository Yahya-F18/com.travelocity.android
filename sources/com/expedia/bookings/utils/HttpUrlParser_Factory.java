package com.expedia.bookings.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HttpUrlParser_Factory implements InterfaceC86007c<HttpUrlParser> {

    public static final class InstanceHolder {
        private static final HttpUrlParser_Factory INSTANCE = new HttpUrlParser_Factory();

        private InstanceHolder() {
        }
    }

    public static HttpUrlParser_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HttpUrlParser newInstance() {
        return new HttpUrlParser();
    }

    @Override // xt3.InterfaceC83974a
    public HttpUrlParser get() {
        return newInstance();
    }
}
