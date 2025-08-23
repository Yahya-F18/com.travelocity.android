package com.expedia.flights.results.dagger;

import com.expedia.flights.shared.styling.FlightsBadgeStyleSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideFlightsBadgeStyleSourceFactory implements InterfaceC86007c<FlightsBadgeStyleSource> {
    private final FlightsResultModule module;

    public FlightsResultModule_ProvideFlightsBadgeStyleSourceFactory(FlightsResultModule flightsResultModule) {
        this.module = flightsResultModule;
    }

    public static FlightsResultModule_ProvideFlightsBadgeStyleSourceFactory create(FlightsResultModule flightsResultModule) {
        return new FlightsResultModule_ProvideFlightsBadgeStyleSourceFactory(flightsResultModule);
    }

    public static FlightsBadgeStyleSource provideFlightsBadgeStyleSource(FlightsResultModule flightsResultModule) {
        return (FlightsBadgeStyleSource) C86010f.m270122e(flightsResultModule.provideFlightsBadgeStyleSource());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsBadgeStyleSource get() {
        return provideFlightsBadgeStyleSource(this.module);
    }
}
