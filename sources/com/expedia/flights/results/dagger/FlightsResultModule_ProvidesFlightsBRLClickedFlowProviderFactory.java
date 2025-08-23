package com.expedia.flights.results.dagger;

import com.expedia.flights.results.sponsoredContent.FlightsSponsoredFlowProvider;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvidesFlightsBRLClickedFlowProviderFactory implements InterfaceC86007c<FlightsSponsoredFlowProvider> {
    private final FlightsResultModule module;

    public FlightsResultModule_ProvidesFlightsBRLClickedFlowProviderFactory(FlightsResultModule flightsResultModule) {
        this.module = flightsResultModule;
    }

    public static FlightsResultModule_ProvidesFlightsBRLClickedFlowProviderFactory create(FlightsResultModule flightsResultModule) {
        return new FlightsResultModule_ProvidesFlightsBRLClickedFlowProviderFactory(flightsResultModule);
    }

    public static FlightsSponsoredFlowProvider providesFlightsBRLClickedFlowProvider(FlightsResultModule flightsResultModule) {
        return (FlightsSponsoredFlowProvider) C86010f.m270122e(flightsResultModule.providesFlightsBRLClickedFlowProvider());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsSponsoredFlowProvider get() {
        return providesFlightsBRLClickedFlowProvider(this.module);
    }
}
