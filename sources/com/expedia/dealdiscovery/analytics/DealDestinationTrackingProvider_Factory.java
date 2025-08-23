package com.expedia.dealdiscovery.analytics;

import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DealDestinationTrackingProvider_Factory implements InterfaceC86007c<DealDestinationTrackingProvider> {
    private final InterfaceC83974a<InterfaceC74590v> trackingProvider;

    public DealDestinationTrackingProvider_Factory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.trackingProvider = interfaceC83974a;
    }

    public static DealDestinationTrackingProvider_Factory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new DealDestinationTrackingProvider_Factory(interfaceC83974a);
    }

    public static DealDestinationTrackingProvider newInstance(InterfaceC74590v interfaceC74590v) {
        return new DealDestinationTrackingProvider(interfaceC74590v);
    }

    @Override // xt3.InterfaceC83974a
    public DealDestinationTrackingProvider get() {
        return newInstance(this.trackingProvider.get());
    }
}
