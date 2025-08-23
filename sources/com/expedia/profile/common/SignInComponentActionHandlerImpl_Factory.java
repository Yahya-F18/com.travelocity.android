package com.expedia.profile.common;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SignInComponentActionHandlerImpl_Factory implements InterfaceC86007c<SignInComponentActionHandlerImpl> {

    public static final class InstanceHolder {
        private static final SignInComponentActionHandlerImpl_Factory INSTANCE = new SignInComponentActionHandlerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SignInComponentActionHandlerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SignInComponentActionHandlerImpl newInstance() {
        return new SignInComponentActionHandlerImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SignInComponentActionHandlerImpl get() {
        return newInstance();
    }
}
