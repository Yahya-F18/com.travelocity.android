package com.expedia.bookings.work;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PeriodicWorkRequestBuilderProvider_Factory implements InterfaceC86007c<PeriodicWorkRequestBuilderProvider> {

    public static final class InstanceHolder {
        private static final PeriodicWorkRequestBuilderProvider_Factory INSTANCE = new PeriodicWorkRequestBuilderProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static PeriodicWorkRequestBuilderProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PeriodicWorkRequestBuilderProvider newInstance() {
        return new PeriodicWorkRequestBuilderProvider();
    }

    @Override // xt3.InterfaceC83974a
    public PeriodicWorkRequestBuilderProvider get() {
        return newInstance();
    }
}
