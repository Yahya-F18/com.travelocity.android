package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.shared.styling.FlightsBadgeStyleSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvideFlightsBadgeStyleSourceFactory implements InterfaceC86007c<FlightsBadgeStyleSource> {
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvideFlightsBadgeStyleSourceFactory(FlightsRateDetailsModule flightsRateDetailsModule) {
        this.module = flightsRateDetailsModule;
    }

    public static FlightsRateDetailsModule_ProvideFlightsBadgeStyleSourceFactory create(FlightsRateDetailsModule flightsRateDetailsModule) {
        return new FlightsRateDetailsModule_ProvideFlightsBadgeStyleSourceFactory(flightsRateDetailsModule);
    }

    public static FlightsBadgeStyleSource provideFlightsBadgeStyleSource(FlightsRateDetailsModule flightsRateDetailsModule) {
        return (FlightsBadgeStyleSource) C86010f.m270122e(flightsRateDetailsModule.provideFlightsBadgeStyleSource());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsBadgeStyleSource get() {
        return provideFlightsBadgeStyleSource(this.module);
    }
}
