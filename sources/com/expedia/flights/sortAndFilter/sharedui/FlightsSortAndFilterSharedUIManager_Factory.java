package com.expedia.flights.sortAndFilter.sharedui;

import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.sortAndFilter.tracking.FlightsSortAndFilterTrackingProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsSortAndFilterSharedUIManager_Factory implements InterfaceC86007c<FlightsSortAndFilterSharedUIManager> {
    private final InterfaceC83974a<FlightsSearchHandler> searchHandlerProvider;
    private final InterfaceC83974a<FlightsSortAndFilterTrackingProvider> trackingProvider;

    public FlightsSortAndFilterSharedUIManager_Factory(InterfaceC83974a<FlightsSearchHandler> interfaceC83974a, InterfaceC83974a<FlightsSortAndFilterTrackingProvider> interfaceC83974a2) {
        this.searchHandlerProvider = interfaceC83974a;
        this.trackingProvider = interfaceC83974a2;
    }

    public static FlightsSortAndFilterSharedUIManager_Factory create(InterfaceC83974a<FlightsSearchHandler> interfaceC83974a, InterfaceC83974a<FlightsSortAndFilterTrackingProvider> interfaceC83974a2) {
        return new FlightsSortAndFilterSharedUIManager_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightsSortAndFilterSharedUIManager newInstance(FlightsSearchHandler flightsSearchHandler, FlightsSortAndFilterTrackingProvider flightsSortAndFilterTrackingProvider) {
        return new FlightsSortAndFilterSharedUIManager(flightsSearchHandler, flightsSortAndFilterTrackingProvider);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsSortAndFilterSharedUIManager get() {
        return newInstance(this.searchHandlerProvider.get(), this.trackingProvider.get());
    }
}
