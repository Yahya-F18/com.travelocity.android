package com.expedia.flights.fdo;

import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class JourneySummaryDetailsFragment_MembersInjector implements InterfaceC53110b<JourneySummaryDetailsFragment> {
    private final InterfaceC83974a<FlightViewModelFactory> viewModelFactoryProvider;

    public JourneySummaryDetailsFragment_MembersInjector(InterfaceC83974a<FlightViewModelFactory> interfaceC83974a) {
        this.viewModelFactoryProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<JourneySummaryDetailsFragment> create(InterfaceC83974a<FlightViewModelFactory> interfaceC83974a) {
        return new JourneySummaryDetailsFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModelFactory(JourneySummaryDetailsFragment journeySummaryDetailsFragment, FlightViewModelFactory flightViewModelFactory) {
        journeySummaryDetailsFragment.viewModelFactory = flightViewModelFactory;
    }

    public void injectMembers(JourneySummaryDetailsFragment journeySummaryDetailsFragment) {
        injectViewModelFactory(journeySummaryDetailsFragment, this.viewModelFactoryProvider.get());
    }
}
