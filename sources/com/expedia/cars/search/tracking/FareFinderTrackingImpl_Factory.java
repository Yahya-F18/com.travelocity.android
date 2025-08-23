package com.expedia.cars.search.tracking;

import com.expedia.cars.analytics.CarsTracking;
import com.expedia.util.SystemTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FareFinderTrackingImpl_Factory implements InterfaceC86007c<FareFinderTrackingImpl> {
    private final InterfaceC83974a<CarsTracking> carsTrackingProvider;
    private final InterfaceC83974a<SystemTimeSource> systemTimeProvider;

    public FareFinderTrackingImpl_Factory(InterfaceC83974a<CarsTracking> interfaceC83974a, InterfaceC83974a<SystemTimeSource> interfaceC83974a2) {
        this.carsTrackingProvider = interfaceC83974a;
        this.systemTimeProvider = interfaceC83974a2;
    }

    public static FareFinderTrackingImpl_Factory create(InterfaceC83974a<CarsTracking> interfaceC83974a, InterfaceC83974a<SystemTimeSource> interfaceC83974a2) {
        return new FareFinderTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FareFinderTrackingImpl newInstance(CarsTracking carsTracking, SystemTimeSource systemTimeSource) {
        return new FareFinderTrackingImpl(carsTracking, systemTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public FareFinderTrackingImpl get() {
        return newInstance(this.carsTrackingProvider.get(), this.systemTimeProvider.get());
    }
}
