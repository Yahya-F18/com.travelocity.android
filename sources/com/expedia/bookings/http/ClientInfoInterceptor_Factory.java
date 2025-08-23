package com.expedia.bookings.http;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ClientInfoInterceptor_Factory implements InterfaceC86007c<ClientInfoInterceptor> {

    public static final class InstanceHolder {
        private static final ClientInfoInterceptor_Factory INSTANCE = new ClientInfoInterceptor_Factory();

        private InstanceHolder() {
        }
    }

    public static ClientInfoInterceptor_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ClientInfoInterceptor newInstance() {
        return new ClientInfoInterceptor();
    }

    @Override // xt3.InterfaceC83974a
    public ClientInfoInterceptor get() {
        return newInstance();
    }
}
