package com.expedia.packages.psr.common.interceptors;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesXPageIDInterceptor_Factory implements InterfaceC86007c<PackagesXPageIDInterceptor> {

    public static final class InstanceHolder {
        private static final PackagesXPageIDInterceptor_Factory INSTANCE = new PackagesXPageIDInterceptor_Factory();

        private InstanceHolder() {
        }
    }

    public static PackagesXPageIDInterceptor_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackagesXPageIDInterceptor newInstance() {
        return new PackagesXPageIDInterceptor();
    }

    @Override // xt3.InterfaceC83974a
    public PackagesXPageIDInterceptor get() {
        return newInstance();
    }
}
