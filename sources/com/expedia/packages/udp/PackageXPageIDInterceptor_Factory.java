package com.expedia.packages.udp;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackageXPageIDInterceptor_Factory implements InterfaceC86007c<PackageXPageIDInterceptor> {

    public static final class InstanceHolder {
        private static final PackageXPageIDInterceptor_Factory INSTANCE = new PackageXPageIDInterceptor_Factory();

        private InstanceHolder() {
        }
    }

    public static PackageXPageIDInterceptor_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackageXPageIDInterceptor newInstance() {
        return new PackageXPageIDInterceptor();
    }

    @Override // xt3.InterfaceC83974a
    public PackageXPageIDInterceptor get() {
        return newInstance();
    }
}
