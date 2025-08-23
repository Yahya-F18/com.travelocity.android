package com.expedia.bookings.http;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class XPageIdInterceptor_Factory implements InterfaceC86007c<XPageIdInterceptor> {

    public static final class InstanceHolder {
        private static final XPageIdInterceptor_Factory INSTANCE = new XPageIdInterceptor_Factory();

        private InstanceHolder() {
        }
    }

    public static XPageIdInterceptor_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static XPageIdInterceptor newInstance() {
        return new XPageIdInterceptor();
    }

    @Override // xt3.InterfaceC83974a
    public XPageIdInterceptor get() {
        return newInstance();
    }
}
