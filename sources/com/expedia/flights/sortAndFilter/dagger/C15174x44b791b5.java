package com.expedia.flights.sortAndFilter.dagger;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expedia.flights.sortAndFilter.tracking.FlightsSortAndFilterTrackingProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.sortAndFilter.dagger.FlightsSortAndFilterModule_ProvideFlightsSortAndFilterTracker$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C15174x44b791b5 implements InterfaceC86007c<FlightsSortAndFilterTrackingProvider> {
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final InterfaceC83974a<FlightsPageIdentityProvider> identityProviderImplProvider;
    private final FlightsSortAndFilterModule module;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public C15174x44b791b5(FlightsSortAndFilterModule flightsSortAndFilterModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a2, InterfaceC83974a<ParentViewProvider> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4) {
        this.module = flightsSortAndFilterModule;
        this.uisPrimeTrackingProvider = interfaceC83974a;
        this.identityProviderImplProvider = interfaceC83974a2;
        this.parentViewProvider = interfaceC83974a3;
        this.extensionProvider = interfaceC83974a4;
    }

    public static C15174x44b791b5 create(FlightsSortAndFilterModule flightsSortAndFilterModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a2, InterfaceC83974a<ParentViewProvider> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4) {
        return new C15174x44b791b5(flightsSortAndFilterModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static FlightsSortAndFilterTrackingProvider provideFlightsSortAndFilterTracker$flights_release(FlightsSortAndFilterModule flightsSortAndFilterModule, UISPrimeTracking uISPrimeTracking, FlightsPageIdentityProvider flightsPageIdentityProvider, ParentViewProvider parentViewProvider, ExtensionProvider extensionProvider) {
        return (FlightsSortAndFilterTrackingProvider) C86010f.m270122e(flightsSortAndFilterModule.provideFlightsSortAndFilterTracker$flights_release(uISPrimeTracking, flightsPageIdentityProvider, parentViewProvider, extensionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsSortAndFilterTrackingProvider get() {
        return provideFlightsSortAndFilterTracker$flights_release(this.module, this.uisPrimeTrackingProvider.get(), this.identityProviderImplProvider.get(), this.parentViewProvider.get(), this.extensionProvider.get());
    }
}
