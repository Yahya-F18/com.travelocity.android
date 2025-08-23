package com.expedia.flights.rateDetails.tracking;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightRateDetailsStepIndicatorTrackingImpl_Factory implements InterfaceC86007c<FlightRateDetailsStepIndicatorTrackingImpl> {
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public FlightRateDetailsStepIndicatorTrackingImpl_Factory(InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<ParentViewProvider> interfaceC83974a2, InterfaceC83974a<ExtensionProvider> interfaceC83974a3) {
        this.uisPrimeTrackingProvider = interfaceC83974a;
        this.parentViewProvider = interfaceC83974a2;
        this.extensionProvider = interfaceC83974a3;
    }

    public static FlightRateDetailsStepIndicatorTrackingImpl_Factory create(InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<ParentViewProvider> interfaceC83974a2, InterfaceC83974a<ExtensionProvider> interfaceC83974a3) {
        return new FlightRateDetailsStepIndicatorTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FlightRateDetailsStepIndicatorTrackingImpl newInstance(UISPrimeTracking uISPrimeTracking, ParentViewProvider parentViewProvider, ExtensionProvider extensionProvider) {
        return new FlightRateDetailsStepIndicatorTrackingImpl(uISPrimeTracking, parentViewProvider, extensionProvider);
    }

    @Override // xt3.InterfaceC83974a
    public FlightRateDetailsStepIndicatorTrackingImpl get() {
        return newInstance(this.uisPrimeTrackingProvider.get(), this.parentViewProvider.get(), this.extensionProvider.get());
    }
}
