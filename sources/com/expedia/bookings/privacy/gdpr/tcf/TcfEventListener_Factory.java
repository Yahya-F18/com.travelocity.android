package com.expedia.bookings.privacy.gdpr.tcf;

import aw3.InterfaceC5595d0;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TcfEventListener_Factory implements InterfaceC86007c<TcfEventListener> {
    private final InterfaceC83974a<InterfaceC5595d0<TcfEvent>> collectorProvider;
    private final InterfaceC83974a<InterfaceC84103o0> coroutineScopeProvider;

    public TcfEventListener_Factory(InterfaceC83974a<InterfaceC5595d0<TcfEvent>> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2) {
        this.collectorProvider = interfaceC83974a;
        this.coroutineScopeProvider = interfaceC83974a2;
    }

    public static TcfEventListener_Factory create(InterfaceC83974a<InterfaceC5595d0<TcfEvent>> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2) {
        return new TcfEventListener_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TcfEventListener newInstance(InterfaceC5595d0<TcfEvent> interfaceC5595d0, InterfaceC84103o0 interfaceC84103o0) {
        return new TcfEventListener(interfaceC5595d0, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public TcfEventListener get() {
        return newInstance(this.collectorProvider.get(), this.coroutineScopeProvider.get());
    }
}
