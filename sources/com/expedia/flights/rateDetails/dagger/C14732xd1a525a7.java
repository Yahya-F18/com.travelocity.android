package com.expedia.flights.rateDetails.dagger;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expedia.flights.shared.tracking.FlightsPageLoadOmnitureTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsModule_ProvideFlightsRateDetailsTrackingFactory */
/* loaded from: classes5.dex */
public final class C14732xd1a525a7 implements InterfaceC86007c<FlightsRateDetailsTracking> {
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final InterfaceC83974a<FlightsPageIdentityProvider> flightsPageIdentityProvider;
    private final FlightsRateDetailsModule module;
    private final InterfaceC83974a<FlightsPageLoadOmnitureTracking> pageLoadOmnitureTrackingProvider;
    private final InterfaceC83974a<PageUsableData> pageUsableDataProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public C14732xd1a525a7(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<PageUsableData> interfaceC83974a2, InterfaceC83974a<FlightsPageLoadOmnitureTracking> interfaceC83974a3, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a4, InterfaceC83974a<ParentViewProvider> interfaceC83974a5, InterfaceC83974a<ExtensionProvider> interfaceC83974a6) {
        this.module = flightsRateDetailsModule;
        this.uisPrimeTrackingProvider = interfaceC83974a;
        this.pageUsableDataProvider = interfaceC83974a2;
        this.pageLoadOmnitureTrackingProvider = interfaceC83974a3;
        this.flightsPageIdentityProvider = interfaceC83974a4;
        this.parentViewProvider = interfaceC83974a5;
        this.extensionProvider = interfaceC83974a6;
    }

    public static C14732xd1a525a7 create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<PageUsableData> interfaceC83974a2, InterfaceC83974a<FlightsPageLoadOmnitureTracking> interfaceC83974a3, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a4, InterfaceC83974a<ParentViewProvider> interfaceC83974a5, InterfaceC83974a<ExtensionProvider> interfaceC83974a6) {
        return new C14732xd1a525a7(flightsRateDetailsModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static FlightsRateDetailsTracking provideFlightsRateDetailsTracking(FlightsRateDetailsModule flightsRateDetailsModule, UISPrimeTracking uISPrimeTracking, PageUsableData pageUsableData, FlightsPageLoadOmnitureTracking flightsPageLoadOmnitureTracking, FlightsPageIdentityProvider flightsPageIdentityProvider, ParentViewProvider parentViewProvider, ExtensionProvider extensionProvider) {
        return (FlightsRateDetailsTracking) C86010f.m270122e(flightsRateDetailsModule.provideFlightsRateDetailsTracking(uISPrimeTracking, pageUsableData, flightsPageLoadOmnitureTracking, flightsPageIdentityProvider, parentViewProvider, extensionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsRateDetailsTracking get() {
        return provideFlightsRateDetailsTracking(this.module, this.uisPrimeTrackingProvider.get(), this.pageUsableDataProvider.get(), this.pageLoadOmnitureTrackingProvider.get(), this.flightsPageIdentityProvider.get(), this.parentViewProvider.get(), this.extensionProvider.get());
    }
}
