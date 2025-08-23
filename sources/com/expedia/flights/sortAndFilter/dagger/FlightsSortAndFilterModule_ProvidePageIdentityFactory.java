package com.expedia.flights.sortAndFilter.dagger;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.flights.shared.navigation.LegProvider;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsSortAndFilterModule_ProvidePageIdentityFactory implements InterfaceC86007c<UISPrimeData.PageIdentity> {
    private final InterfaceC83974a<LegProvider> legProvider;
    private final FlightsSortAndFilterModule module;
    private final InterfaceC83974a<FlightsPageIdentityProvider> pageIdentityProvider;

    public FlightsSortAndFilterModule_ProvidePageIdentityFactory(FlightsSortAndFilterModule flightsSortAndFilterModule, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a, InterfaceC83974a<LegProvider> interfaceC83974a2) {
        this.module = flightsSortAndFilterModule;
        this.pageIdentityProvider = interfaceC83974a;
        this.legProvider = interfaceC83974a2;
    }

    public static FlightsSortAndFilterModule_ProvidePageIdentityFactory create(FlightsSortAndFilterModule flightsSortAndFilterModule, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a, InterfaceC83974a<LegProvider> interfaceC83974a2) {
        return new FlightsSortAndFilterModule_ProvidePageIdentityFactory(flightsSortAndFilterModule, interfaceC83974a, interfaceC83974a2);
    }

    public static UISPrimeData.PageIdentity providePageIdentity(FlightsSortAndFilterModule flightsSortAndFilterModule, FlightsPageIdentityProvider flightsPageIdentityProvider, LegProvider legProvider) {
        return (UISPrimeData.PageIdentity) C86010f.m270122e(flightsSortAndFilterModule.providePageIdentity(flightsPageIdentityProvider, legProvider));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeData.PageIdentity get() {
        return providePageIdentity(this.module, this.pageIdentityProvider.get(), this.legProvider.get());
    }
}
