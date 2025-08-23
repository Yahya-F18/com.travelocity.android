package com.expedia.flights.results.dagger;

import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.flights.results.trackPricesWidget.TrackPricesManager;
import com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideTrackPricesViewModelFactory implements InterfaceC86007c<TrackPricesManager> {
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final FlightsResultModule module;
    private final InterfaceC83974a<FlightsPriceAlertTracking> priceAlertTrackingProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> sharedViewModelProvider;

    public FlightsResultModule_ProvideTrackPricesViewModelFactory(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<FlightsPriceAlertTracking> interfaceC83974a2, InterfaceC83974a<ExtensionProvider> interfaceC83974a3) {
        this.module = flightsResultModule;
        this.sharedViewModelProvider = interfaceC83974a;
        this.priceAlertTrackingProvider = interfaceC83974a2;
        this.extensionProvider = interfaceC83974a3;
    }

    public static FlightsResultModule_ProvideTrackPricesViewModelFactory create(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<FlightsPriceAlertTracking> interfaceC83974a2, InterfaceC83974a<ExtensionProvider> interfaceC83974a3) {
        return new FlightsResultModule_ProvideTrackPricesViewModelFactory(flightsResultModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TrackPricesManager provideTrackPricesViewModel(FlightsResultModule flightsResultModule, FlightsSharedViewModel flightsSharedViewModel, FlightsPriceAlertTracking flightsPriceAlertTracking, ExtensionProvider extensionProvider) {
        return (TrackPricesManager) C86010f.m270122e(flightsResultModule.provideTrackPricesViewModel(flightsSharedViewModel, flightsPriceAlertTracking, extensionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public TrackPricesManager get() {
        return provideTrackPricesViewModel(this.module, this.sharedViewModelProvider.get(), this.priceAlertTrackingProvider.get(), this.extensionProvider.get());
    }
}
