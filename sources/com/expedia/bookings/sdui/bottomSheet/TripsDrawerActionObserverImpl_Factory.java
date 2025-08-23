package com.expedia.bookings.sdui.bottomSheet;

import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsDrawerActionObserverImpl_Factory implements InterfaceC86007c<TripsDrawerActionObserverImpl> {
    private final InterfaceC83974a<InterfaceC84103o0> scopeProvider;

    public TripsDrawerActionObserverImpl_Factory(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a) {
        this.scopeProvider = interfaceC83974a;
    }

    public static TripsDrawerActionObserverImpl_Factory create(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a) {
        return new TripsDrawerActionObserverImpl_Factory(interfaceC83974a);
    }

    public static TripsDrawerActionObserverImpl newInstance(InterfaceC84103o0 interfaceC84103o0) {
        return new TripsDrawerActionObserverImpl(interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public TripsDrawerActionObserverImpl get() {
        return newInstance(this.scopeProvider.get());
    }
}
