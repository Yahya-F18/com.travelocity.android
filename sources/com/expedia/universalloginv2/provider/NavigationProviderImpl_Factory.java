package com.expedia.universalloginv2.provider;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class NavigationProviderImpl_Factory implements InterfaceC86007c<NavigationProviderImpl> {

    public static final class InstanceHolder {
        private static final NavigationProviderImpl_Factory INSTANCE = new NavigationProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static NavigationProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NavigationProviderImpl newInstance() {
        return new NavigationProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public NavigationProviderImpl get() {
        return newInstance();
    }
}
