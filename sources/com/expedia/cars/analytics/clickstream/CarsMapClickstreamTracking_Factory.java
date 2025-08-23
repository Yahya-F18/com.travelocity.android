package com.expedia.cars.analytics.clickstream;

import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarsMapClickstreamTracking_Factory implements InterfaceC86007c<CarsMapClickstreamTracking> {
    private final InterfaceC83974a<InterfaceC74590v> trackingProvider;

    public CarsMapClickstreamTracking_Factory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.trackingProvider = interfaceC83974a;
    }

    public static CarsMapClickstreamTracking_Factory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new CarsMapClickstreamTracking_Factory(interfaceC83974a);
    }

    public static CarsMapClickstreamTracking newInstance(InterfaceC74590v interfaceC74590v) {
        return new CarsMapClickstreamTracking(interfaceC74590v);
    }

    @Override // xt3.InterfaceC83974a
    public CarsMapClickstreamTracking get() {
        return newInstance(this.trackingProvider.get());
    }
}
