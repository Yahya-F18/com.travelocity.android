package com.expedia.flights.rateDetails.ancillary;

import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsBaggageDataHandlerImpl_Factory implements InterfaceC86007c<FlightsBaggageDataHandlerImpl> {
    private final InterfaceC83974a<FlightsSharedViewModel> flightsSharedViewModelProvider;

    public FlightsBaggageDataHandlerImpl_Factory(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a) {
        this.flightsSharedViewModelProvider = interfaceC83974a;
    }

    public static FlightsBaggageDataHandlerImpl_Factory create(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a) {
        return new FlightsBaggageDataHandlerImpl_Factory(interfaceC83974a);
    }

    public static FlightsBaggageDataHandlerImpl newInstance(FlightsSharedViewModel flightsSharedViewModel) {
        return new FlightsBaggageDataHandlerImpl(flightsSharedViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsBaggageDataHandlerImpl get() {
        return newInstance(this.flightsSharedViewModelProvider.get());
    }
}
