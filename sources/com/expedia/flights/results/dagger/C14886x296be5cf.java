package com.expedia.flights.results.dagger;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.flights.results.sponsoredContent.tracking.InterstitialAdTracking;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.results.dagger.FlightsResultModule_ProvideInterstitialAdTracking$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C14886x296be5cf implements InterfaceC86007c<InterstitialAdTracking> {
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final InterfaceC83974a<FlightsPageIdentityProvider> flightsPageIdentityProvider;
    private final FlightsResultModule module;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public C14886x296be5cf(FlightsResultModule flightsResultModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a2, InterfaceC83974a<ParentViewProvider> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4) {
        this.module = flightsResultModule;
        this.uisPrimeTrackingProvider = interfaceC83974a;
        this.flightsPageIdentityProvider = interfaceC83974a2;
        this.parentViewProvider = interfaceC83974a3;
        this.extensionProvider = interfaceC83974a4;
    }

    public static C14886x296be5cf create(FlightsResultModule flightsResultModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a2, InterfaceC83974a<ParentViewProvider> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4) {
        return new C14886x296be5cf(flightsResultModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static InterstitialAdTracking provideInterstitialAdTracking$flights_release(FlightsResultModule flightsResultModule, UISPrimeTracking uISPrimeTracking, FlightsPageIdentityProvider flightsPageIdentityProvider, ParentViewProvider parentViewProvider, ExtensionProvider extensionProvider) {
        return (InterstitialAdTracking) C86010f.m270122e(flightsResultModule.provideInterstitialAdTracking$flights_release(uISPrimeTracking, flightsPageIdentityProvider, parentViewProvider, extensionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public InterstitialAdTracking get() {
        return provideInterstitialAdTracking$flights_release(this.module, this.uisPrimeTrackingProvider.get(), this.flightsPageIdentityProvider.get(), this.parentViewProvider.get(), this.extensionProvider.get());
    }
}
