package com.expedia.bookings.work;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class OneTimeWorkRequestBuilderProvider_Factory implements InterfaceC86007c<OneTimeWorkRequestBuilderProvider> {

    public static final class InstanceHolder {
        private static final OneTimeWorkRequestBuilderProvider_Factory INSTANCE = new OneTimeWorkRequestBuilderProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static OneTimeWorkRequestBuilderProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OneTimeWorkRequestBuilderProvider newInstance() {
        return new OneTimeWorkRequestBuilderProvider();
    }

    @Override // xt3.InterfaceC83974a
    public OneTimeWorkRequestBuilderProvider get() {
        return newInstance();
    }
}
