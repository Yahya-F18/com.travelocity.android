package com.expedia.flights.rateDetails.seatMap;

import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.flights.rateDetails.seatMap.viewmodel.FlightsSeatMapViewModel;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class FlightsSeatMapFragment_MembersInjector implements InterfaceC53110b<FlightsSeatMapFragment> {
    private final InterfaceC83974a<FlightsSeatMapViewModel> seatMapViewModelProvider;
    private final InterfaceC83974a<ViewModelFactory> viewModelFactoryProvider;

    public FlightsSeatMapFragment_MembersInjector(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<FlightsSeatMapViewModel> interfaceC83974a2) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.seatMapViewModelProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<FlightsSeatMapFragment> create(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<FlightsSeatMapViewModel> interfaceC83974a2) {
        return new FlightsSeatMapFragment_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectSeatMapViewModelProvider(FlightsSeatMapFragment flightsSeatMapFragment, InterfaceC83974a<FlightsSeatMapViewModel> interfaceC83974a) {
        flightsSeatMapFragment.seatMapViewModelProvider = interfaceC83974a;
    }

    public static void injectViewModelFactory(FlightsSeatMapFragment flightsSeatMapFragment, ViewModelFactory viewModelFactory) {
        flightsSeatMapFragment.viewModelFactory = viewModelFactory;
    }

    public void injectMembers(FlightsSeatMapFragment flightsSeatMapFragment) {
        injectViewModelFactory(flightsSeatMapFragment, this.viewModelFactoryProvider.get());
        injectSeatMapViewModelProvider(flightsSeatMapFragment, this.seatMapViewModelProvider);
    }
}
