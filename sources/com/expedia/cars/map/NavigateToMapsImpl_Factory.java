package com.expedia.cars.map;

import com.expedia.cars.analytics.clickstream.CarsMapAnalyticsTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class NavigateToMapsImpl_Factory implements InterfaceC86007c<NavigateToMapsImpl> {
    private final InterfaceC83974a<CarsMapAnalyticsTracking> clickStreamTrackingProvider;

    public NavigateToMapsImpl_Factory(InterfaceC83974a<CarsMapAnalyticsTracking> interfaceC83974a) {
        this.clickStreamTrackingProvider = interfaceC83974a;
    }

    public static NavigateToMapsImpl_Factory create(InterfaceC83974a<CarsMapAnalyticsTracking> interfaceC83974a) {
        return new NavigateToMapsImpl_Factory(interfaceC83974a);
    }

    public static NavigateToMapsImpl newInstance(CarsMapAnalyticsTracking carsMapAnalyticsTracking) {
        return new NavigateToMapsImpl(carsMapAnalyticsTracking);
    }

    @Override // xt3.InterfaceC83974a
    public NavigateToMapsImpl get() {
        return newInstance(this.clickStreamTrackingProvider.get());
    }
}
