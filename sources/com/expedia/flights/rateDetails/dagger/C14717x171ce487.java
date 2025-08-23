package com.expedia.flights.rateDetails.dagger;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.flights.rateDetails.ancillary.tracking.FlightsAncillaryTracking;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideFlightsSeatMapTrackingFactory */
/* loaded from: classes5.dex */
public final class C14717x171ce487 implements InterfaceC86007c<FlightsAncillaryTracking> {
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final InterfaceC83974a<FlightsPageIdentityProvider> flightsPageIdentityProvider;
    private final FlightsRateDetailsCommonModule module;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public C14717x171ce487(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a2, InterfaceC83974a<ParentViewProvider> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4) {
        this.module = flightsRateDetailsCommonModule;
        this.uisPrimeTrackingProvider = interfaceC83974a;
        this.flightsPageIdentityProvider = interfaceC83974a2;
        this.parentViewProvider = interfaceC83974a3;
        this.extensionProvider = interfaceC83974a4;
    }

    public static C14717x171ce487 create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a2, InterfaceC83974a<ParentViewProvider> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4) {
        return new C14717x171ce487(flightsRateDetailsCommonModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static FlightsAncillaryTracking provideFlightsSeatMapTracking(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, UISPrimeTracking uISPrimeTracking, FlightsPageIdentityProvider flightsPageIdentityProvider, ParentViewProvider parentViewProvider, ExtensionProvider extensionProvider) {
        return (FlightsAncillaryTracking) C86010f.m270122e(flightsRateDetailsCommonModule.provideFlightsSeatMapTracking(uISPrimeTracking, flightsPageIdentityProvider, parentViewProvider, extensionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsAncillaryTracking get() {
        return provideFlightsSeatMapTracking(this.module, this.uisPrimeTrackingProvider.get(), this.flightsPageIdentityProvider.get(), this.parentViewProvider.get(), this.extensionProvider.get());
    }
}
