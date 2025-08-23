package com.expedia.shopping.flights.activity;

import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class FlightActivity_MembersInjector implements InterfaceC53110b<FlightActivity> {
    private final InterfaceC83974a<FlightActivityViewModel> flightActivityViewModelProvider;
    private final InterfaceC83974a<FlightViewModelFactory> flightViewModelFactoryProvider;
    private final InterfaceC83974a<NonFatalLogger> loggingProvider;

    public FlightActivity_MembersInjector(InterfaceC83974a<FlightActivityViewModel> interfaceC83974a, InterfaceC83974a<FlightViewModelFactory> interfaceC83974a2, InterfaceC83974a<NonFatalLogger> interfaceC83974a3) {
        this.flightActivityViewModelProvider = interfaceC83974a;
        this.flightViewModelFactoryProvider = interfaceC83974a2;
        this.loggingProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<FlightActivity> create(InterfaceC83974a<FlightActivityViewModel> interfaceC83974a, InterfaceC83974a<FlightViewModelFactory> interfaceC83974a2, InterfaceC83974a<NonFatalLogger> interfaceC83974a3) {
        return new FlightActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectFlightActivityViewModel(FlightActivity flightActivity, FlightActivityViewModel flightActivityViewModel) {
        flightActivity.flightActivityViewModel = flightActivityViewModel;
    }

    public static void injectFlightViewModelFactory(FlightActivity flightActivity, FlightViewModelFactory flightViewModelFactory) {
        flightActivity.flightViewModelFactory = flightViewModelFactory;
    }

    public static void injectLoggingProvider(FlightActivity flightActivity, NonFatalLogger nonFatalLogger) {
        flightActivity.loggingProvider = nonFatalLogger;
    }

    public void injectMembers(FlightActivity flightActivity) {
        injectFlightActivityViewModel(flightActivity, this.flightActivityViewModelProvider.get());
        injectFlightViewModelFactory(flightActivity, this.flightViewModelFactoryProvider.get());
        injectLoggingProvider(flightActivity, this.loggingProvider.get());
    }
}
