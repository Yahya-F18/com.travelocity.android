package com.expedia.flights.results.common.presentation.tracking;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsTrackingHelper_Factory implements InterfaceC86007c<FlightsTrackingHelper> {
    private final InterfaceC83974a<FlightsPageIdentityProvider> pageIdentityProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public FlightsTrackingHelper_Factory(InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<ParentViewProvider> interfaceC83974a2, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a3) {
        this.uisPrimeTrackingProvider = interfaceC83974a;
        this.parentViewProvider = interfaceC83974a2;
        this.pageIdentityProvider = interfaceC83974a3;
    }

    public static FlightsTrackingHelper_Factory create(InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<ParentViewProvider> interfaceC83974a2, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a3) {
        return new FlightsTrackingHelper_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FlightsTrackingHelper newInstance(UISPrimeTracking uISPrimeTracking, ParentViewProvider parentViewProvider, FlightsPageIdentityProvider flightsPageIdentityProvider) {
        return new FlightsTrackingHelper(uISPrimeTracking, parentViewProvider, flightsPageIdentityProvider);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsTrackingHelper get() {
        return newInstance(this.uisPrimeTrackingProvider.get(), this.parentViewProvider.get(), this.pageIdentityProvider.get());
    }
}
