package com.expedia.flights.rateDetails.dagger;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvidePageIdentityFactory implements InterfaceC86007c<UISPrimeData.PageIdentity> {
    private final InterfaceC83974a<FlightsPageIdentityProvider> implProvider;
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvidePageIdentityFactory(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightsRateDetailsModule_ProvidePageIdentityFactory create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a) {
        return new FlightsRateDetailsModule_ProvidePageIdentityFactory(flightsRateDetailsModule, interfaceC83974a);
    }

    public static UISPrimeData.PageIdentity providePageIdentity(FlightsRateDetailsModule flightsRateDetailsModule, FlightsPageIdentityProvider flightsPageIdentityProvider) {
        return (UISPrimeData.PageIdentity) C86010f.m270122e(flightsRateDetailsModule.providePageIdentity(flightsPageIdentityProvider));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeData.PageIdentity get() {
        return providePageIdentity(this.module, this.implProvider.get());
    }
}
