package com.expedia.cars.analytics;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarsPageLoadOmnitureTrackingImpl_Factory implements InterfaceC86007c<CarsPageLoadOmnitureTrackingImpl> {
    private final InterfaceC83974a<CarsOmnitureTracking> carsOmnitureTrackingProvider;

    public CarsPageLoadOmnitureTrackingImpl_Factory(InterfaceC83974a<CarsOmnitureTracking> interfaceC83974a) {
        this.carsOmnitureTrackingProvider = interfaceC83974a;
    }

    public static CarsPageLoadOmnitureTrackingImpl_Factory create(InterfaceC83974a<CarsOmnitureTracking> interfaceC83974a) {
        return new CarsPageLoadOmnitureTrackingImpl_Factory(interfaceC83974a);
    }

    public static CarsPageLoadOmnitureTrackingImpl newInstance(CarsOmnitureTracking carsOmnitureTracking) {
        return new CarsPageLoadOmnitureTrackingImpl(carsOmnitureTracking);
    }

    @Override // xt3.InterfaceC83974a
    public CarsPageLoadOmnitureTrackingImpl get() {
        return newInstance(this.carsOmnitureTrackingProvider.get());
    }
}
