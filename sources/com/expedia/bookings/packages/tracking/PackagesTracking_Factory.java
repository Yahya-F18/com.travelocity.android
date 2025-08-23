package com.expedia.bookings.packages.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackagesTracking_Factory implements InterfaceC86007c<PackagesTracking> {

    public static final class InstanceHolder {
        private static final PackagesTracking_Factory INSTANCE = new PackagesTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static PackagesTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackagesTracking newInstance() {
        return new PackagesTracking();
    }

    @Override // xt3.InterfaceC83974a
    public PackagesTracking get() {
        return newInstance();
    }
}
