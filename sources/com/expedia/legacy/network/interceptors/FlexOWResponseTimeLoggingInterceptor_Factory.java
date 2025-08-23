package com.expedia.legacy.network.interceptors;

import com.expedia.legacy.results.flexSearch.tracking.FlightsFlexTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlexOWResponseTimeLoggingInterceptor_Factory implements InterfaceC86007c<FlexOWResponseTimeLoggingInterceptor> {
    private final InterfaceC83974a<FlightsFlexTracking> flightsFlexTrackingProvider;

    public FlexOWResponseTimeLoggingInterceptor_Factory(InterfaceC83974a<FlightsFlexTracking> interfaceC83974a) {
        this.flightsFlexTrackingProvider = interfaceC83974a;
    }

    public static FlexOWResponseTimeLoggingInterceptor_Factory create(InterfaceC83974a<FlightsFlexTracking> interfaceC83974a) {
        return new FlexOWResponseTimeLoggingInterceptor_Factory(interfaceC83974a);
    }

    public static FlexOWResponseTimeLoggingInterceptor newInstance(FlightsFlexTracking flightsFlexTracking) {
        return new FlexOWResponseTimeLoggingInterceptor(flightsFlexTracking);
    }

    @Override // xt3.InterfaceC83974a
    public FlexOWResponseTimeLoggingInterceptor get() {
        return newInstance(this.flightsFlexTrackingProvider.get());
    }
}
