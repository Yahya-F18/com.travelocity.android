package com.expedia.bookings.dagger;

import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FlightsNavModule_ProvideFlightNavSourceProviderHelperFactory implements InterfaceC86007c<FlightsNavigationSourceProviderFactory> {
    private final FlightsNavModule module;

    public FlightsNavModule_ProvideFlightNavSourceProviderHelperFactory(FlightsNavModule flightsNavModule) {
        this.module = flightsNavModule;
    }

    public static FlightsNavModule_ProvideFlightNavSourceProviderHelperFactory create(FlightsNavModule flightsNavModule) {
        return new FlightsNavModule_ProvideFlightNavSourceProviderHelperFactory(flightsNavModule);
    }

    public static FlightsNavigationSourceProviderFactory provideFlightNavSourceProviderHelper(FlightsNavModule flightsNavModule) {
        return (FlightsNavigationSourceProviderFactory) C86010f.m270122e(flightsNavModule.provideFlightNavSourceProviderHelper());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsNavigationSourceProviderFactory get() {
        return provideFlightNavSourceProviderHelper(this.module);
    }
}
