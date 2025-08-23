package com.expedia.bookings.server;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SignInResponseHandler_Factory implements InterfaceC86007c<SignInResponseHandler> {

    public static final class InstanceHolder {
        private static final SignInResponseHandler_Factory INSTANCE = new SignInResponseHandler_Factory();

        private InstanceHolder() {
        }
    }

    public static SignInResponseHandler_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SignInResponseHandler newInstance() {
        return new SignInResponseHandler();
    }

    @Override // xt3.InterfaceC83974a
    public SignInResponseHandler get() {
        return newInstance();
    }
}
