package com.expedia.bookingservicing;

import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class BookingServicingFragment_MembersInjector implements InterfaceC53110b<BookingServicingFragment> {
    private final InterfaceC83974a<DeepLinkActionHandler> deeeplinkActionHandlerProvider;
    private final InterfaceC83974a<FlightsNavigationSourceProviderFactory> flightsNavigationSourceProviderFactoryProvider;
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;
    private final InterfaceC83974a<FlightsSearchHandler> searchHandlerProvider;

    public BookingServicingFragment_MembersInjector(InterfaceC83974a<FlightsSearchHandler> interfaceC83974a, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a2, InterfaceC83974a<NonFatalLogger> interfaceC83974a3, InterfaceC83974a<FlightsNavigationSourceProviderFactory> interfaceC83974a4) {
        this.searchHandlerProvider = interfaceC83974a;
        this.deeeplinkActionHandlerProvider = interfaceC83974a2;
        this.nonFatalLoggerProvider = interfaceC83974a3;
        this.flightsNavigationSourceProviderFactoryProvider = interfaceC83974a4;
    }

    public static InterfaceC53110b<BookingServicingFragment> create(InterfaceC83974a<FlightsSearchHandler> interfaceC83974a, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a2, InterfaceC83974a<NonFatalLogger> interfaceC83974a3, InterfaceC83974a<FlightsNavigationSourceProviderFactory> interfaceC83974a4) {
        return new BookingServicingFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static void injectDeeeplinkActionHandler(BookingServicingFragment bookingServicingFragment, DeepLinkActionHandler deepLinkActionHandler) {
        bookingServicingFragment.deeeplinkActionHandler = deepLinkActionHandler;
    }

    public static void injectFlightsNavigationSourceProviderFactory(BookingServicingFragment bookingServicingFragment, FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory) {
        bookingServicingFragment.flightsNavigationSourceProviderFactory = flightsNavigationSourceProviderFactory;
    }

    public static void injectNonFatalLogger(BookingServicingFragment bookingServicingFragment, NonFatalLogger nonFatalLogger) {
        bookingServicingFragment.nonFatalLogger = nonFatalLogger;
    }

    public static void injectSearchHandler(BookingServicingFragment bookingServicingFragment, FlightsSearchHandler flightsSearchHandler) {
        bookingServicingFragment.searchHandler = flightsSearchHandler;
    }

    public void injectMembers(BookingServicingFragment bookingServicingFragment) {
        injectSearchHandler(bookingServicingFragment, this.searchHandlerProvider.get());
        injectDeeeplinkActionHandler(bookingServicingFragment, this.deeeplinkActionHandlerProvider.get());
        injectNonFatalLogger(bookingServicingFragment, this.nonFatalLoggerProvider.get());
        injectFlightsNavigationSourceProviderFactory(bookingServicingFragment, this.flightsNavigationSourceProviderFactoryProvider.get());
    }
}
