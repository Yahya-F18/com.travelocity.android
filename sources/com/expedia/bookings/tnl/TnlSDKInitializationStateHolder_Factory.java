package com.expedia.bookings.tnl;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TnlSDKInitializationStateHolder_Factory implements InterfaceC86007c<TnlSDKInitializationStateHolder> {

    public static final class InstanceHolder {
        private static final TnlSDKInitializationStateHolder_Factory INSTANCE = new TnlSDKInitializationStateHolder_Factory();

        private InstanceHolder() {
        }
    }

    public static TnlSDKInitializationStateHolder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TnlSDKInitializationStateHolder newInstance() {
        return new TnlSDKInitializationStateHolder();
    }

    @Override // xt3.InterfaceC83974a
    public TnlSDKInitializationStateHolder get() {
        return newInstance();
    }
}
