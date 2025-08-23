package com.expedia.bookings.tnl;

import com.expedia.analytics.tracking.trace.BexTrace;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TnlSDKInitializationCallback_Factory implements InterfaceC86007c<TnlSDKInitializationCallback> {
    private final InterfaceC83974a<BexTrace> cacheTraceProvider;
    private final InterfaceC83974a<BexTrace> networkTraceProvider;
    private final InterfaceC83974a<TnlSDKInitializationStateHolder> stateHolderProvider;

    public TnlSDKInitializationCallback_Factory(InterfaceC83974a<TnlSDKInitializationStateHolder> interfaceC83974a, InterfaceC83974a<BexTrace> interfaceC83974a2, InterfaceC83974a<BexTrace> interfaceC83974a3) {
        this.stateHolderProvider = interfaceC83974a;
        this.cacheTraceProvider = interfaceC83974a2;
        this.networkTraceProvider = interfaceC83974a3;
    }

    public static TnlSDKInitializationCallback_Factory create(InterfaceC83974a<TnlSDKInitializationStateHolder> interfaceC83974a, InterfaceC83974a<BexTrace> interfaceC83974a2, InterfaceC83974a<BexTrace> interfaceC83974a3) {
        return new TnlSDKInitializationCallback_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TnlSDKInitializationCallback newInstance(TnlSDKInitializationStateHolder tnlSDKInitializationStateHolder, InterfaceC83974a<BexTrace> interfaceC83974a, InterfaceC83974a<BexTrace> interfaceC83974a2) {
        return new TnlSDKInitializationCallback(tnlSDKInitializationStateHolder, interfaceC83974a, interfaceC83974a2);
    }

    @Override // xt3.InterfaceC83974a
    public TnlSDKInitializationCallback get() {
        return newInstance(this.stateHolderProvider.get(), this.cacheTraceProvider, this.networkTraceProvider);
    }
}
