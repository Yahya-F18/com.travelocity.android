package com.expedia.shopping.flights.dagger;

import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightModule_Companion_ProvideFlightsPageIdentityProviderFactory implements InterfaceC86007c<FlightsPageIdentityProvider> {
    private final InterfaceC83974a<FlightsPageIdentityProviderImpl> implProvider;

    public FlightModule_Companion_ProvideFlightsPageIdentityProviderFactory(InterfaceC83974a<FlightsPageIdentityProviderImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static FlightModule_Companion_ProvideFlightsPageIdentityProviderFactory create(InterfaceC83974a<FlightsPageIdentityProviderImpl> interfaceC83974a) {
        return new FlightModule_Companion_ProvideFlightsPageIdentityProviderFactory(interfaceC83974a);
    }

    public static FlightsPageIdentityProvider provideFlightsPageIdentityProvider(FlightsPageIdentityProviderImpl flightsPageIdentityProviderImpl) {
        return (FlightsPageIdentityProvider) C86010f.m270122e(FlightModule.INSTANCE.provideFlightsPageIdentityProvider(flightsPageIdentityProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsPageIdentityProvider get() {
        return provideFlightsPageIdentityProvider(this.implProvider.get());
    }
}
