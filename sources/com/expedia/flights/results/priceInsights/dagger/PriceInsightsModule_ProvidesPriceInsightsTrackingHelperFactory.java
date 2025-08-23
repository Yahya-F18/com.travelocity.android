package com.expedia.flights.results.priceInsights.dagger;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.flights.results.common.presentation.tracking.FlightsTrackingHelper;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PriceInsightsModule_ProvidesPriceInsightsTrackingHelperFactory implements InterfaceC86007c<FlightsTrackingHelper> {
    private final InterfaceC83974a<FlightsPageIdentityProvider> pageIdentityProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public PriceInsightsModule_ProvidesPriceInsightsTrackingHelperFactory(InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a, InterfaceC83974a<ParentViewProvider> interfaceC83974a2, InterfaceC83974a<UISPrimeTracking> interfaceC83974a3) {
        this.pageIdentityProvider = interfaceC83974a;
        this.parentViewProvider = interfaceC83974a2;
        this.uisPrimeTrackingProvider = interfaceC83974a3;
    }

    public static PriceInsightsModule_ProvidesPriceInsightsTrackingHelperFactory create(InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a, InterfaceC83974a<ParentViewProvider> interfaceC83974a2, InterfaceC83974a<UISPrimeTracking> interfaceC83974a3) {
        return new PriceInsightsModule_ProvidesPriceInsightsTrackingHelperFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FlightsTrackingHelper providesPriceInsightsTrackingHelper(FlightsPageIdentityProvider flightsPageIdentityProvider, ParentViewProvider parentViewProvider, UISPrimeTracking uISPrimeTracking) {
        return (FlightsTrackingHelper) C86010f.m270122e(PriceInsightsModule.INSTANCE.providesPriceInsightsTrackingHelper(flightsPageIdentityProvider, parentViewProvider, uISPrimeTracking));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsTrackingHelper get() {
        return providesPriceInsightsTrackingHelper(this.pageIdentityProvider.get(), this.parentViewProvider.get(), this.uisPrimeTrackingProvider.get());
    }
}
