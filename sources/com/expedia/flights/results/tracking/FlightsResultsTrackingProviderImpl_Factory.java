package com.expedia.flights.results.tracking;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.flights.results.trackPricesWidget.TrackPricesUtil;
import com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expedia.flights.shared.tracking.FlightsPageLoadOmnitureTracking;
import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultsTrackingProviderImpl_Factory implements InterfaceC86007c<FlightsResultsTrackingProviderImpl> {
    private final InterfaceC83974a<Tracker> clickstreamTrackerProvider;
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final InterfaceC83974a<MesoEventCollectorDataSource> mesoEventCollectorDataSourceProvider;
    private final InterfaceC83974a<FlightsPageIdentityProvider> pageIdentityProvider;
    private final InterfaceC83974a<FlightsPageLoadOmnitureTracking> pageLoadOmnitureTrackingProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<FlightsPriceAlertTracking> priceAlertTrackingProvider;
    private final InterfaceC83974a<TrackPricesUtil> trackPricesUtilProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public FlightsResultsTrackingProviderImpl_Factory(InterfaceC83974a<FlightsPageLoadOmnitureTracking> interfaceC83974a, InterfaceC83974a<ParentViewProvider> interfaceC83974a2, InterfaceC83974a<TrackPricesUtil> interfaceC83974a3, InterfaceC83974a<FlightsPriceAlertTracking> interfaceC83974a4, InterfaceC83974a<UISPrimeTracking> interfaceC83974a5, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a6, InterfaceC83974a<ExtensionProvider> interfaceC83974a7, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a8, InterfaceC83974a<Tracker> interfaceC83974a9) {
        this.pageLoadOmnitureTrackingProvider = interfaceC83974a;
        this.parentViewProvider = interfaceC83974a2;
        this.trackPricesUtilProvider = interfaceC83974a3;
        this.priceAlertTrackingProvider = interfaceC83974a4;
        this.uisPrimeTrackingProvider = interfaceC83974a5;
        this.pageIdentityProvider = interfaceC83974a6;
        this.extensionProvider = interfaceC83974a7;
        this.mesoEventCollectorDataSourceProvider = interfaceC83974a8;
        this.clickstreamTrackerProvider = interfaceC83974a9;
    }

    public static FlightsResultsTrackingProviderImpl_Factory create(InterfaceC83974a<FlightsPageLoadOmnitureTracking> interfaceC83974a, InterfaceC83974a<ParentViewProvider> interfaceC83974a2, InterfaceC83974a<TrackPricesUtil> interfaceC83974a3, InterfaceC83974a<FlightsPriceAlertTracking> interfaceC83974a4, InterfaceC83974a<UISPrimeTracking> interfaceC83974a5, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a6, InterfaceC83974a<ExtensionProvider> interfaceC83974a7, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a8, InterfaceC83974a<Tracker> interfaceC83974a9) {
        return new FlightsResultsTrackingProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static FlightsResultsTrackingProviderImpl newInstance(FlightsPageLoadOmnitureTracking flightsPageLoadOmnitureTracking, ParentViewProvider parentViewProvider, TrackPricesUtil trackPricesUtil, FlightsPriceAlertTracking flightsPriceAlertTracking, UISPrimeTracking uISPrimeTracking, FlightsPageIdentityProvider flightsPageIdentityProvider, ExtensionProvider extensionProvider, MesoEventCollectorDataSource mesoEventCollectorDataSource, Tracker tracker) {
        return new FlightsResultsTrackingProviderImpl(flightsPageLoadOmnitureTracking, parentViewProvider, trackPricesUtil, flightsPriceAlertTracking, uISPrimeTracking, flightsPageIdentityProvider, extensionProvider, mesoEventCollectorDataSource, tracker);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsResultsTrackingProviderImpl get() {
        return newInstance(this.pageLoadOmnitureTrackingProvider.get(), this.parentViewProvider.get(), this.trackPricesUtilProvider.get(), this.priceAlertTrackingProvider.get(), this.uisPrimeTrackingProvider.get(), this.pageIdentityProvider.get(), this.extensionProvider.get(), this.mesoEventCollectorDataSourceProvider.get(), this.clickstreamTrackerProvider.get());
    }
}
