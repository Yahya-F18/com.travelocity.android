package com.expedia.flights.results.trackPricesWidget;

import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TrackPricesManager_Factory implements InterfaceC86007c<TrackPricesManager> {
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final InterfaceC83974a<FlightsPriceAlertTracking> priceAlertTrackingProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> sharedViewModelProvider;

    public TrackPricesManager_Factory(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<FlightsPriceAlertTracking> interfaceC83974a2, InterfaceC83974a<ExtensionProvider> interfaceC83974a3) {
        this.sharedViewModelProvider = interfaceC83974a;
        this.priceAlertTrackingProvider = interfaceC83974a2;
        this.extensionProvider = interfaceC83974a3;
    }

    public static TrackPricesManager_Factory create(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<FlightsPriceAlertTracking> interfaceC83974a2, InterfaceC83974a<ExtensionProvider> interfaceC83974a3) {
        return new TrackPricesManager_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TrackPricesManager newInstance(FlightsSharedViewModel flightsSharedViewModel, FlightsPriceAlertTracking flightsPriceAlertTracking, ExtensionProvider extensionProvider) {
        return new TrackPricesManager(flightsSharedViewModel, flightsPriceAlertTracking, extensionProvider);
    }

    @Override // xt3.InterfaceC83974a
    public TrackPricesManager get() {
        return newInstance(this.sharedViewModelProvider.get(), this.priceAlertTrackingProvider.get(), this.extensionProvider.get());
    }
}
