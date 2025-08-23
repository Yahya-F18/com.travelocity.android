package com.expedia.flights.fdo;

import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class FlightDetailSideSheetFragment_MembersInjector implements InterfaceC53110b<FlightDetailSideSheetFragment> {
    private final InterfaceC83974a<FlightViewModelFactory> viewModelFactoryProvider;

    public FlightDetailSideSheetFragment_MembersInjector(InterfaceC83974a<FlightViewModelFactory> interfaceC83974a) {
        this.viewModelFactoryProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<FlightDetailSideSheetFragment> create(InterfaceC83974a<FlightViewModelFactory> interfaceC83974a) {
        return new FlightDetailSideSheetFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModelFactory(FlightDetailSideSheetFragment flightDetailSideSheetFragment, FlightViewModelFactory flightViewModelFactory) {
        flightDetailSideSheetFragment.viewModelFactory = flightViewModelFactory;
    }

    public void injectMembers(FlightDetailSideSheetFragment flightDetailSideSheetFragment) {
        injectViewModelFactory(flightDetailSideSheetFragment, this.viewModelFactoryProvider.get());
    }
}
