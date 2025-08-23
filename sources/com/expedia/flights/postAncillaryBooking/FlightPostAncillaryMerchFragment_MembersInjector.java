package com.expedia.flights.postAncillaryBooking;

import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.flights.rateDetails.ancillary.tracking.FlightsAncillaryTracking;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import e52.InterfaceC24057e1;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class FlightPostAncillaryMerchFragment_MembersInjector implements InterfaceC53110b<FlightPostAncillaryMerchFragment> {
    private final InterfaceC83974a<ViewModelFactory> factoryProvider;
    private final InterfaceC83974a<InterfaceC24057e1> flightsLinkLauncherImplProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> flightsSharedViewModelProvider;
    private final InterfaceC83974a<FlightsNavigationSourceProviderFactory> navigationSourceProviderFactoryProvider;
    private final InterfaceC83974a<FlightsAncillaryTracking> trackingProvider;
    private final InterfaceC83974a<FlightPostAncillaryViewModelImpl> viewModelProvider;

    public FlightPostAncillaryMerchFragment_MembersInjector(InterfaceC83974a<InterfaceC24057e1> interfaceC83974a, InterfaceC83974a<ViewModelFactory> interfaceC83974a2, InterfaceC83974a<FlightPostAncillaryViewModelImpl> interfaceC83974a3, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a4, InterfaceC83974a<FlightsAncillaryTracking> interfaceC83974a5, InterfaceC83974a<FlightsNavigationSourceProviderFactory> interfaceC83974a6) {
        this.flightsLinkLauncherImplProvider = interfaceC83974a;
        this.factoryProvider = interfaceC83974a2;
        this.viewModelProvider = interfaceC83974a3;
        this.flightsSharedViewModelProvider = interfaceC83974a4;
        this.trackingProvider = interfaceC83974a5;
        this.navigationSourceProviderFactoryProvider = interfaceC83974a6;
    }

    public static InterfaceC53110b<FlightPostAncillaryMerchFragment> create(InterfaceC83974a<InterfaceC24057e1> interfaceC83974a, InterfaceC83974a<ViewModelFactory> interfaceC83974a2, InterfaceC83974a<FlightPostAncillaryViewModelImpl> interfaceC83974a3, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a4, InterfaceC83974a<FlightsAncillaryTracking> interfaceC83974a5, InterfaceC83974a<FlightsNavigationSourceProviderFactory> interfaceC83974a6) {
        return new FlightPostAncillaryMerchFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static void injectFactory(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, ViewModelFactory viewModelFactory) {
        flightPostAncillaryMerchFragment.factory = viewModelFactory;
    }

    public static void injectFlightsLinkLauncherImpl(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, InterfaceC24057e1 interfaceC24057e1) {
        flightPostAncillaryMerchFragment.flightsLinkLauncherImpl = interfaceC24057e1;
    }

    public static void injectFlightsSharedViewModel(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, FlightsSharedViewModel flightsSharedViewModel) {
        flightPostAncillaryMerchFragment.flightsSharedViewModel = flightsSharedViewModel;
    }

    public static void injectNavigationSourceProviderFactory(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory) {
        flightPostAncillaryMerchFragment.navigationSourceProviderFactory = flightsNavigationSourceProviderFactory;
    }

    public static void injectTrackingProvider(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, FlightsAncillaryTracking flightsAncillaryTracking) {
        flightPostAncillaryMerchFragment.trackingProvider = flightsAncillaryTracking;
    }

    public static void injectViewModelProvider(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, InterfaceC83974a<FlightPostAncillaryViewModelImpl> interfaceC83974a) {
        flightPostAncillaryMerchFragment.viewModelProvider = interfaceC83974a;
    }

    public void injectMembers(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment) {
        injectFlightsLinkLauncherImpl(flightPostAncillaryMerchFragment, this.flightsLinkLauncherImplProvider.get());
        injectFactory(flightPostAncillaryMerchFragment, this.factoryProvider.get());
        injectViewModelProvider(flightPostAncillaryMerchFragment, this.viewModelProvider);
        injectFlightsSharedViewModel(flightPostAncillaryMerchFragment, this.flightsSharedViewModelProvider.get());
        injectTrackingProvider(flightPostAncillaryMerchFragment, this.trackingProvider.get());
        injectNavigationSourceProviderFactory(flightPostAncillaryMerchFragment, this.navigationSourceProviderFactoryProvider.get());
    }
}
