package com.expedia.bookings.authrefresh;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AuthRefreshErrorEvent_Factory implements InterfaceC86007c<AuthRefreshErrorEvent> {

    public static final class InstanceHolder {
        private static final AuthRefreshErrorEvent_Factory INSTANCE = new AuthRefreshErrorEvent_Factory();

        private InstanceHolder() {
        }
    }

    public static AuthRefreshErrorEvent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AuthRefreshErrorEvent newInstance() {
        return new AuthRefreshErrorEvent();
    }

    @Override // xt3.InterfaceC83974a
    public AuthRefreshErrorEvent get() {
        return newInstance();
    }
}
