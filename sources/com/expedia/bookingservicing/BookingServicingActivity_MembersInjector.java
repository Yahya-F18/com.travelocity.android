package com.expedia.bookingservicing;

import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class BookingServicingActivity_MembersInjector implements InterfaceC53110b<BookingServicingActivity> {
    private final InterfaceC83974a<FlightViewModelFactory> flightViewModelFactoryProvider;

    public BookingServicingActivity_MembersInjector(InterfaceC83974a<FlightViewModelFactory> interfaceC83974a) {
        this.flightViewModelFactoryProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<BookingServicingActivity> create(InterfaceC83974a<FlightViewModelFactory> interfaceC83974a) {
        return new BookingServicingActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectFlightViewModelFactory(BookingServicingActivity bookingServicingActivity, FlightViewModelFactory flightViewModelFactory) {
        bookingServicingActivity.flightViewModelFactory = flightViewModelFactory;
    }

    public void injectMembers(BookingServicingActivity bookingServicingActivity) {
        injectFlightViewModelFactory(bookingServicingActivity, this.flightViewModelFactoryProvider.get());
    }
}
