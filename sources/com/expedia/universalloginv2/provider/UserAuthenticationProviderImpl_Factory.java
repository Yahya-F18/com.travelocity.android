package com.expedia.universalloginv2.provider;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class UserAuthenticationProviderImpl_Factory implements InterfaceC86007c<UserAuthenticationProviderImpl> {

    public static final class InstanceHolder {
        private static final UserAuthenticationProviderImpl_Factory INSTANCE = new UserAuthenticationProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static UserAuthenticationProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UserAuthenticationProviderImpl newInstance() {
        return new UserAuthenticationProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public UserAuthenticationProviderImpl get() {
        return newInstance();
    }
}
