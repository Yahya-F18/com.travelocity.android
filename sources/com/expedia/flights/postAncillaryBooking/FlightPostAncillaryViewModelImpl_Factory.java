package com.expedia.flights.postAncillaryBooking;

import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightPostAncillaryViewModelImpl_Factory implements InterfaceC86007c<FlightPostAncillaryViewModelImpl> {
    private final InterfaceC83974a<FlightsAncillaryDataHandler> flightsBaggageDataHandlerProvider;
    private final InterfaceC83974a<FlightsAncillaryDataHandler> flightsSeatDataHandlerProvider;

    public FlightPostAncillaryViewModelImpl_Factory(InterfaceC83974a<FlightsAncillaryDataHandler> interfaceC83974a, InterfaceC83974a<FlightsAncillaryDataHandler> interfaceC83974a2) {
        this.flightsSeatDataHandlerProvider = interfaceC83974a;
        this.flightsBaggageDataHandlerProvider = interfaceC83974a2;
    }

    public static FlightPostAncillaryViewModelImpl_Factory create(InterfaceC83974a<FlightsAncillaryDataHandler> interfaceC83974a, InterfaceC83974a<FlightsAncillaryDataHandler> interfaceC83974a2) {
        return new FlightPostAncillaryViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightPostAncillaryViewModelImpl newInstance(FlightsAncillaryDataHandler flightsAncillaryDataHandler, FlightsAncillaryDataHandler flightsAncillaryDataHandler2) {
        return new FlightPostAncillaryViewModelImpl(flightsAncillaryDataHandler, flightsAncillaryDataHandler2);
    }

    @Override // xt3.InterfaceC83974a
    public FlightPostAncillaryViewModelImpl get() {
        return newInstance(this.flightsSeatDataHandlerProvider.get(), this.flightsBaggageDataHandlerProvider.get());
    }
}
