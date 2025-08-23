package com.expedia.flights.rateDetails.seatMap.viewmodel;

import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler;
import com.expedia.flights.rateDetails.ancillary.tracking.FlightsAncillaryTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsSeatMapViewModel_Factory implements InterfaceC86007c<FlightsSeatMapViewModel> {
    private final InterfaceC83974a<FlightsAncillaryDataHandler> flightsAncillaryDataHandlerProvider;
    private final InterfaceC83974a<FlightsAncillaryTracking> trackingProvider;

    public FlightsSeatMapViewModel_Factory(InterfaceC83974a<FlightsAncillaryTracking> interfaceC83974a, InterfaceC83974a<FlightsAncillaryDataHandler> interfaceC83974a2) {
        this.trackingProvider = interfaceC83974a;
        this.flightsAncillaryDataHandlerProvider = interfaceC83974a2;
    }

    public static FlightsSeatMapViewModel_Factory create(InterfaceC83974a<FlightsAncillaryTracking> interfaceC83974a, InterfaceC83974a<FlightsAncillaryDataHandler> interfaceC83974a2) {
        return new FlightsSeatMapViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightsSeatMapViewModel newInstance(FlightsAncillaryTracking flightsAncillaryTracking, FlightsAncillaryDataHandler flightsAncillaryDataHandler) {
        return new FlightsSeatMapViewModel(flightsAncillaryTracking, flightsAncillaryDataHandler);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsSeatMapViewModel get() {
        return newInstance(this.trackingProvider.get(), this.flightsAncillaryDataHandlerProvider.get());
    }
}
