package com.expedia.util;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class EGResultToSharedUIEGResultMapper_Factory implements InterfaceC86007c<EGResultToSharedUIEGResultMapper> {

    public static final class InstanceHolder {
        private static final EGResultToSharedUIEGResultMapper_Factory INSTANCE = new EGResultToSharedUIEGResultMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static EGResultToSharedUIEGResultMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EGResultToSharedUIEGResultMapper newInstance() {
        return new EGResultToSharedUIEGResultMapper();
    }

    @Override // xt3.InterfaceC83974a
    public EGResultToSharedUIEGResultMapper get() {
        return newInstance();
    }
}
