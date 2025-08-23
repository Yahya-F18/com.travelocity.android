package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.details.tracking.FlightsFareChoiceTracking;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvideFlightsFareChoiceTrackingFactory implements InterfaceC86007c<FlightsFareChoiceTracking> {
    private final InterfaceC83974a<FlightsRateDetailsTracking> flightRateDetailsTrackingProvider;
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvideFlightsFareChoiceTrackingFactory(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsRateDetailsTracking> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.flightRateDetailsTrackingProvider = interfaceC83974a;
    }

    public static FlightsRateDetailsModule_ProvideFlightsFareChoiceTrackingFactory create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsRateDetailsTracking> interfaceC83974a) {
        return new FlightsRateDetailsModule_ProvideFlightsFareChoiceTrackingFactory(flightsRateDetailsModule, interfaceC83974a);
    }

    public static FlightsFareChoiceTracking provideFlightsFareChoiceTracking(FlightsRateDetailsModule flightsRateDetailsModule, FlightsRateDetailsTracking flightsRateDetailsTracking) {
        return (FlightsFareChoiceTracking) C86010f.m270122e(flightsRateDetailsModule.provideFlightsFareChoiceTracking(flightsRateDetailsTracking));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsFareChoiceTracking get() {
        return provideFlightsFareChoiceTracking(this.module, this.flightRateDetailsTrackingProvider.get());
    }
}
