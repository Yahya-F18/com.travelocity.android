package com.expedia.bookings.launch.signin;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SignInCardTracking_Factory implements InterfaceC86007c<SignInCardTracking> {

    public static final class InstanceHolder {
        private static final SignInCardTracking_Factory INSTANCE = new SignInCardTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static SignInCardTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SignInCardTracking newInstance() {
        return new SignInCardTracking();
    }

    @Override // xt3.InterfaceC83974a
    public SignInCardTracking get() {
        return newInstance();
    }
}
