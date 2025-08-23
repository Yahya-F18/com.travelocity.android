package com.expedia.flights.error.dagger;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.flights.error.tracking.FlightsErrorTracking;
import com.expedia.flights.shared.statemanagers.ErrorFetcher;
import com.expedia.flights.shared.tracking.ExtensionUtil;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsErrorModule_ProvideFlightsErrorTrackingFactory implements InterfaceC86007c<FlightsErrorTracking> {
    private final InterfaceC83974a<ErrorFetcher> errorFetcherProvider;
    private final InterfaceC83974a<ExtensionUtil> extensionUtilProvider;
    private final InterfaceC83974a<FlightsPageIdentityProvider> flightsPageIdentityProvider;
    private final FlightsErrorModule module;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public FlightsErrorModule_ProvideFlightsErrorTrackingFactory(FlightsErrorModule flightsErrorModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<ErrorFetcher> interfaceC83974a2, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a3, InterfaceC83974a<ParentViewProvider> interfaceC83974a4, InterfaceC83974a<ExtensionUtil> interfaceC83974a5) {
        this.module = flightsErrorModule;
        this.uisPrimeTrackingProvider = interfaceC83974a;
        this.errorFetcherProvider = interfaceC83974a2;
        this.flightsPageIdentityProvider = interfaceC83974a3;
        this.parentViewProvider = interfaceC83974a4;
        this.extensionUtilProvider = interfaceC83974a5;
    }

    public static FlightsErrorModule_ProvideFlightsErrorTrackingFactory create(FlightsErrorModule flightsErrorModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<ErrorFetcher> interfaceC83974a2, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a3, InterfaceC83974a<ParentViewProvider> interfaceC83974a4, InterfaceC83974a<ExtensionUtil> interfaceC83974a5) {
        return new FlightsErrorModule_ProvideFlightsErrorTrackingFactory(flightsErrorModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static FlightsErrorTracking provideFlightsErrorTracking(FlightsErrorModule flightsErrorModule, UISPrimeTracking uISPrimeTracking, ErrorFetcher errorFetcher, FlightsPageIdentityProvider flightsPageIdentityProvider, ParentViewProvider parentViewProvider, ExtensionUtil extensionUtil) {
        return (FlightsErrorTracking) C86010f.m270122e(flightsErrorModule.provideFlightsErrorTracking(uISPrimeTracking, errorFetcher, flightsPageIdentityProvider, parentViewProvider, extensionUtil));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsErrorTracking get() {
        return provideFlightsErrorTracking(this.module, this.uisPrimeTrackingProvider.get(), this.errorFetcherProvider.get(), this.flightsPageIdentityProvider.get(), this.parentViewProvider.get(), this.extensionUtilProvider.get());
    }
}
