package com.expedia.destination.utils;

import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DestinationTrackingProviderFactory_Factory implements InterfaceC86007c<DestinationTrackingProviderFactory> {
    private final InterfaceC83974a<InterfaceC74590v> trackingProvider;

    public DestinationTrackingProviderFactory_Factory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.trackingProvider = interfaceC83974a;
    }

    public static DestinationTrackingProviderFactory_Factory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new DestinationTrackingProviderFactory_Factory(interfaceC83974a);
    }

    public static DestinationTrackingProviderFactory newInstance(InterfaceC74590v interfaceC74590v) {
        return new DestinationTrackingProviderFactory(interfaceC74590v);
    }

    @Override // xt3.InterfaceC83974a
    public DestinationTrackingProviderFactory get() {
        return newInstance(this.trackingProvider.get());
    }
}
