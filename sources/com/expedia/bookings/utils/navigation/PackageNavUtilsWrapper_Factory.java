package com.expedia.bookings.utils.navigation;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PackageNavUtilsWrapper_Factory implements InterfaceC86007c<PackageNavUtilsWrapper> {

    public static final class InstanceHolder {
        private static final PackageNavUtilsWrapper_Factory INSTANCE = new PackageNavUtilsWrapper_Factory();

        private InstanceHolder() {
        }
    }

    public static PackageNavUtilsWrapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackageNavUtilsWrapper newInstance() {
        return new PackageNavUtilsWrapper();
    }

    @Override // xt3.InterfaceC83974a
    public PackageNavUtilsWrapper get() {
        return newInstance();
    }
}
