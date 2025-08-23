package com.expedia.hotels.infosite.performance;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PackagesPDPKeyComponents_Factory implements InterfaceC86007c<PackagesPDPKeyComponents> {

    public static final class InstanceHolder {
        private static final PackagesPDPKeyComponents_Factory INSTANCE = new PackagesPDPKeyComponents_Factory();

        private InstanceHolder() {
        }
    }

    public static PackagesPDPKeyComponents_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackagesPDPKeyComponents newInstance() {
        return new PackagesPDPKeyComponents();
    }

    @Override // xt3.InterfaceC83974a
    public PackagesPDPKeyComponents get() {
        return newInstance();
    }
}
