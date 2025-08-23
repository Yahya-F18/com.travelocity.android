package com.expedia.flights.results.dagger;

import com.expedia.flights.results.tracking.FlightsResultsTrackingProvider;
import com.expedia.flights.results.tracking.FlightsResultsTrackingProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideFlightsResultsTrackingFactory implements InterfaceC86007c<FlightsResultsTrackingProvider> {
    private final InterfaceC83974a<FlightsResultsTrackingProviderImpl> implProvider;
    private final FlightsResultModule module;

    public FlightsResultModule_ProvideFlightsResultsTrackingFactory(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsResultsTrackingProviderImpl> interfaceC83974a) {
        this.module = flightsResultModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightsResultModule_ProvideFlightsResultsTrackingFactory create(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsResultsTrackingProviderImpl> interfaceC83974a) {
        return new FlightsResultModule_ProvideFlightsResultsTrackingFactory(flightsResultModule, interfaceC83974a);
    }

    public static FlightsResultsTrackingProvider provideFlightsResultsTracking(FlightsResultModule flightsResultModule, FlightsResultsTrackingProviderImpl flightsResultsTrackingProviderImpl) {
        return (FlightsResultsTrackingProvider) C86010f.m270122e(flightsResultModule.provideFlightsResultsTracking(flightsResultsTrackingProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsResultsTrackingProvider get() {
        return provideFlightsResultsTracking(this.module, this.implProvider.get());
    }
}
