package com.expedia.flights.flightsInfoSite.presentation;

import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.flights.shared.dialogState.FlightsDialogStateProvider;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import e52.InterfaceC24057e1;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteFragment_MembersInjector implements InterfaceC53110b<FlightsInfoSiteFragment> {
    private final InterfaceC83974a<FlightsDialogStateProvider> dialogStateProvider;
    private final InterfaceC83974a<InterfaceC24057e1> flightsLinkLauncherProvider;
    private final InterfaceC83974a<FlightsNavigationSourceProviderFactory> flightsNavigationSourceProviderFactoryProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> flightsSharedViewModelProvider;
    private final InterfaceC83974a<NewGrowthViewModel> growthViewModelProvider;
    private final InterfaceC83974a<FlightViewModelFactory> viewModelFactoryProvider;

    public FlightsInfoSiteFragment_MembersInjector(InterfaceC83974a<FlightViewModelFactory> interfaceC83974a, InterfaceC83974a<InterfaceC24057e1> interfaceC83974a2, InterfaceC83974a<FlightsNavigationSourceProviderFactory> interfaceC83974a3, InterfaceC83974a<FlightsDialogStateProvider> interfaceC83974a4, InterfaceC83974a<NewGrowthViewModel> interfaceC83974a5, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a6) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.flightsLinkLauncherProvider = interfaceC83974a2;
        this.flightsNavigationSourceProviderFactoryProvider = interfaceC83974a3;
        this.dialogStateProvider = interfaceC83974a4;
        this.growthViewModelProvider = interfaceC83974a5;
        this.flightsSharedViewModelProvider = interfaceC83974a6;
    }

    public static InterfaceC53110b<FlightsInfoSiteFragment> create(InterfaceC83974a<FlightViewModelFactory> interfaceC83974a, InterfaceC83974a<InterfaceC24057e1> interfaceC83974a2, InterfaceC83974a<FlightsNavigationSourceProviderFactory> interfaceC83974a3, InterfaceC83974a<FlightsDialogStateProvider> interfaceC83974a4, InterfaceC83974a<NewGrowthViewModel> interfaceC83974a5, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a6) {
        return new FlightsInfoSiteFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static void injectDialogStateProvider(FlightsInfoSiteFragment flightsInfoSiteFragment, FlightsDialogStateProvider flightsDialogStateProvider) {
        flightsInfoSiteFragment.dialogStateProvider = flightsDialogStateProvider;
    }

    public static void injectFlightsLinkLauncher(FlightsInfoSiteFragment flightsInfoSiteFragment, InterfaceC24057e1 interfaceC24057e1) {
        flightsInfoSiteFragment.flightsLinkLauncher = interfaceC24057e1;
    }

    public static void injectFlightsNavigationSourceProviderFactory(FlightsInfoSiteFragment flightsInfoSiteFragment, FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory) {
        flightsInfoSiteFragment.flightsNavigationSourceProviderFactory = flightsNavigationSourceProviderFactory;
    }

    public static void injectFlightsSharedViewModel(FlightsInfoSiteFragment flightsInfoSiteFragment, FlightsSharedViewModel flightsSharedViewModel) {
        flightsInfoSiteFragment.flightsSharedViewModel = flightsSharedViewModel;
    }

    public static void injectGrowthViewModel(FlightsInfoSiteFragment flightsInfoSiteFragment, NewGrowthViewModel newGrowthViewModel) {
        flightsInfoSiteFragment.growthViewModel = newGrowthViewModel;
    }

    public static void injectViewModelFactory(FlightsInfoSiteFragment flightsInfoSiteFragment, FlightViewModelFactory flightViewModelFactory) {
        flightsInfoSiteFragment.viewModelFactory = flightViewModelFactory;
    }

    public void injectMembers(FlightsInfoSiteFragment flightsInfoSiteFragment) {
        injectViewModelFactory(flightsInfoSiteFragment, this.viewModelFactoryProvider.get());
        injectFlightsLinkLauncher(flightsInfoSiteFragment, this.flightsLinkLauncherProvider.get());
        injectFlightsNavigationSourceProviderFactory(flightsInfoSiteFragment, this.flightsNavigationSourceProviderFactoryProvider.get());
        injectDialogStateProvider(flightsInfoSiteFragment, this.dialogStateProvider.get());
        injectGrowthViewModel(flightsInfoSiteFragment, this.growthViewModelProvider.get());
        injectFlightsSharedViewModel(flightsInfoSiteFragment, this.flightsSharedViewModelProvider.get());
    }
}
