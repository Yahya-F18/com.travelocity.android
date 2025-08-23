package com.expedia.bookings.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SignInTrackingImpl_Factory implements InterfaceC86007c<SignInTrackingImpl> {

    public static final class InstanceHolder {
        private static final SignInTrackingImpl_Factory INSTANCE = new SignInTrackingImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SignInTrackingImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SignInTrackingImpl newInstance() {
        return new SignInTrackingImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SignInTrackingImpl get() {
        return newInstance();
    }
}
