package com.expedia.flights.rateDetails.bag;

import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsBaggageAncillaryDataProvider_Factory implements InterfaceC86007c<FlightsBaggageAncillaryDataProvider> {
    private final InterfaceC83974a<FlightsAncillaryDataHandler> flightsAncillaryDataHandlerProvider;

    public FlightsBaggageAncillaryDataProvider_Factory(InterfaceC83974a<FlightsAncillaryDataHandler> interfaceC83974a) {
        this.flightsAncillaryDataHandlerProvider = interfaceC83974a;
    }

    public static FlightsBaggageAncillaryDataProvider_Factory create(InterfaceC83974a<FlightsAncillaryDataHandler> interfaceC83974a) {
        return new FlightsBaggageAncillaryDataProvider_Factory(interfaceC83974a);
    }

    public static FlightsBaggageAncillaryDataProvider newInstance(FlightsAncillaryDataHandler flightsAncillaryDataHandler) {
        return new FlightsBaggageAncillaryDataProvider(flightsAncillaryDataHandler);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsBaggageAncillaryDataProvider get() {
        return newInstance(this.flightsAncillaryDataHandlerProvider.get());
    }
}
