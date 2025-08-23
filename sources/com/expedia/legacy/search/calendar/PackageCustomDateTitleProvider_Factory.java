package com.expedia.legacy.search.calendar;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PackageCustomDateTitleProvider_Factory implements InterfaceC86007c<PackageCustomDateTitleProvider> {

    public static final class InstanceHolder {
        private static final PackageCustomDateTitleProvider_Factory INSTANCE = new PackageCustomDateTitleProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static PackageCustomDateTitleProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackageCustomDateTitleProvider newInstance() {
        return new PackageCustomDateTitleProvider();
    }

    @Override // xt3.InterfaceC83974a
    public PackageCustomDateTitleProvider get() {
        return newInstance();
    }
}
