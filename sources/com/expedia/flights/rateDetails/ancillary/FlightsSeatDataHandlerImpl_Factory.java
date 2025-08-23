package com.expedia.flights.rateDetails.ancillary;

import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsSeatDataHandlerImpl_Factory implements InterfaceC86007c<FlightsSeatDataHandlerImpl> {
    private final InterfaceC83974a<FlightsSharedViewModel> flightsSharedViewModelProvider;

    public FlightsSeatDataHandlerImpl_Factory(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a) {
        this.flightsSharedViewModelProvider = interfaceC83974a;
    }

    public static FlightsSeatDataHandlerImpl_Factory create(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a) {
        return new FlightsSeatDataHandlerImpl_Factory(interfaceC83974a);
    }

    public static FlightsSeatDataHandlerImpl newInstance(FlightsSharedViewModel flightsSharedViewModel) {
        return new FlightsSeatDataHandlerImpl(flightsSharedViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsSeatDataHandlerImpl get() {
        return newInstance(this.flightsSharedViewModelProvider.get());
    }
}
