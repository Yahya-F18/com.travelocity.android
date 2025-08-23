package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.rateDetails.banners.tracking.FlightsBannerCardTracking;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvideFlightsBannerCardTrackingFactory implements InterfaceC86007c<FlightsBannerCardTracking> {
    private final InterfaceC83974a<FlightsRateDetailsTracking> flightRateDetailsTrackingProvider;
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvideFlightsBannerCardTrackingFactory(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsRateDetailsTracking> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.flightRateDetailsTrackingProvider = interfaceC83974a;
    }

    public static FlightsRateDetailsModule_ProvideFlightsBannerCardTrackingFactory create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsRateDetailsTracking> interfaceC83974a) {
        return new FlightsRateDetailsModule_ProvideFlightsBannerCardTrackingFactory(flightsRateDetailsModule, interfaceC83974a);
    }

    public static FlightsBannerCardTracking provideFlightsBannerCardTracking(FlightsRateDetailsModule flightsRateDetailsModule, FlightsRateDetailsTracking flightsRateDetailsTracking) {
        return (FlightsBannerCardTracking) C86010f.m270122e(flightsRateDetailsModule.provideFlightsBannerCardTracking(flightsRateDetailsTracking));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsBannerCardTracking get() {
        return provideFlightsBannerCardTracking(this.module, this.flightRateDetailsTrackingProvider.get());
    }
}
