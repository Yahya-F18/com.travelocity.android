package com.expedia.account.onetap;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class GMSIdentityHelperImpl_Factory implements InterfaceC86007c<GMSIdentityHelperImpl> {

    public static final class InstanceHolder {
        private static final GMSIdentityHelperImpl_Factory INSTANCE = new GMSIdentityHelperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static GMSIdentityHelperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GMSIdentityHelperImpl newInstance() {
        return new GMSIdentityHelperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public GMSIdentityHelperImpl get() {
        return newInstance();
    }
}
