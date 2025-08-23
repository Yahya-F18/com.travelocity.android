package com.expedia.flights.results.dagger;

import com.expedia.flights.results.tracking.FlightStepIndicatorTracking;
import com.expedia.flights.results.tracking.FlightStepIndicatorTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideFlightsStepIndicatorTrackingFactory implements InterfaceC86007c<FlightStepIndicatorTracking> {
    private final InterfaceC83974a<FlightStepIndicatorTrackingImpl> implProvider;
    private final FlightsResultModule module;

    public FlightsResultModule_ProvideFlightsStepIndicatorTrackingFactory(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightStepIndicatorTrackingImpl> interfaceC83974a) {
        this.module = flightsResultModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightsResultModule_ProvideFlightsStepIndicatorTrackingFactory create(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightStepIndicatorTrackingImpl> interfaceC83974a) {
        return new FlightsResultModule_ProvideFlightsStepIndicatorTrackingFactory(flightsResultModule, interfaceC83974a);
    }

    public static FlightStepIndicatorTracking provideFlightsStepIndicatorTracking(FlightsResultModule flightsResultModule, FlightStepIndicatorTrackingImpl flightStepIndicatorTrackingImpl) {
        return (FlightStepIndicatorTracking) C86010f.m270122e(flightsResultModule.provideFlightsStepIndicatorTracking(flightStepIndicatorTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightStepIndicatorTracking get() {
        return provideFlightsStepIndicatorTracking(this.module, this.implProvider.get());
    }
}
