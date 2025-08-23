package com.expedia.flights.flightsInfoSite.utils;

import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSitePrefetchManager_Factory implements InterfaceC86007c<FlightsInfoSitePrefetchManager> {
    private final InterfaceC83974a<InterfaceC84103o0> coroutineScopeProvider;

    public FlightsInfoSitePrefetchManager_Factory(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a) {
        this.coroutineScopeProvider = interfaceC83974a;
    }

    public static FlightsInfoSitePrefetchManager_Factory create(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a) {
        return new FlightsInfoSitePrefetchManager_Factory(interfaceC83974a);
    }

    public static FlightsInfoSitePrefetchManager newInstance(InterfaceC84103o0 interfaceC84103o0) {
        return new FlightsInfoSitePrefetchManager(interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsInfoSitePrefetchManager get() {
        return newInstance(this.coroutineScopeProvider.get());
    }
}
