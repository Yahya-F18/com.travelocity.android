package com.expedia.bookings.androidcommon.signin;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SignInCardBlockComposer_Factory implements InterfaceC86007c<SignInCardBlockComposer> {

    public static final class InstanceHolder {
        private static final SignInCardBlockComposer_Factory INSTANCE = new SignInCardBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static SignInCardBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SignInCardBlockComposer newInstance() {
        return new SignInCardBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public SignInCardBlockComposer get() {
        return newInstance();
    }
}
