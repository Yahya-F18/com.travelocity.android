package com.expedia.packages.shared;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesPageNameProviderImpl_Factory implements InterfaceC86007c<PackagesPageNameProviderImpl> {

    public static final class InstanceHolder {
        private static final PackagesPageNameProviderImpl_Factory INSTANCE = new PackagesPageNameProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PackagesPageNameProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackagesPageNameProviderImpl newInstance() {
        return new PackagesPageNameProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public PackagesPageNameProviderImpl get() {
        return newInstance();
    }
}
