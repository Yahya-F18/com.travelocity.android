package com.expedia.dealdiscovery.analytics;

import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DealDiscoveryTrackingProvider_Factory implements InterfaceC86007c<DealDiscoveryTrackingProvider> {
    private final InterfaceC83974a<InterfaceC74590v> trackingProvider;

    public DealDiscoveryTrackingProvider_Factory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.trackingProvider = interfaceC83974a;
    }

    public static DealDiscoveryTrackingProvider_Factory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new DealDiscoveryTrackingProvider_Factory(interfaceC83974a);
    }

    public static DealDiscoveryTrackingProvider newInstance(InterfaceC74590v interfaceC74590v) {
        return new DealDiscoveryTrackingProvider(interfaceC74590v);
    }

    @Override // xt3.InterfaceC83974a
    public DealDiscoveryTrackingProvider get() {
        return newInstance(this.trackingProvider.get());
    }
}
