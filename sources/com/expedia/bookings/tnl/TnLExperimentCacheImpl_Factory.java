package com.expedia.bookings.tnl;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TnLExperimentCacheImpl_Factory implements InterfaceC86007c<TnLExperimentCacheImpl> {

    public static final class InstanceHolder {
        private static final TnLExperimentCacheImpl_Factory INSTANCE = new TnLExperimentCacheImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TnLExperimentCacheImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TnLExperimentCacheImpl newInstance() {
        return new TnLExperimentCacheImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TnLExperimentCacheImpl get() {
        return newInstance();
    }
}
