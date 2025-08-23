package com.expedia.flights.results.priceInsights.presentation.view;

import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class PriceInsightsSummaryFragment_MembersInjector implements InterfaceC53110b<PriceInsightsSummaryFragment> {
    private final InterfaceC83974a<FlightsSharedViewModel> flightsSharedViewModelProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<FlightViewModelFactory> viewModelFactoryProvider;

    public PriceInsightsSummaryFragment_MembersInjector(InterfaceC83974a<FlightViewModelFactory> interfaceC83974a, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a2, InterfaceC83974a<SignInLauncher> interfaceC83974a3) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.flightsSharedViewModelProvider = interfaceC83974a2;
        this.signInLauncherProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<PriceInsightsSummaryFragment> create(InterfaceC83974a<FlightViewModelFactory> interfaceC83974a, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a2, InterfaceC83974a<SignInLauncher> interfaceC83974a3) {
        return new PriceInsightsSummaryFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectFlightsSharedViewModel(PriceInsightsSummaryFragment priceInsightsSummaryFragment, FlightsSharedViewModel flightsSharedViewModel) {
        priceInsightsSummaryFragment.flightsSharedViewModel = flightsSharedViewModel;
    }

    public static void injectSignInLauncher(PriceInsightsSummaryFragment priceInsightsSummaryFragment, SignInLauncher signInLauncher) {
        priceInsightsSummaryFragment.signInLauncher = signInLauncher;
    }

    public static void injectViewModelFactory(PriceInsightsSummaryFragment priceInsightsSummaryFragment, FlightViewModelFactory flightViewModelFactory) {
        priceInsightsSummaryFragment.viewModelFactory = flightViewModelFactory;
    }

    public void injectMembers(PriceInsightsSummaryFragment priceInsightsSummaryFragment) {
        injectViewModelFactory(priceInsightsSummaryFragment, this.viewModelFactoryProvider.get());
        injectFlightsSharedViewModel(priceInsightsSummaryFragment, this.flightsSharedViewModelProvider.get());
        injectSignInLauncher(priceInsightsSummaryFragment, this.signInLauncherProvider.get());
    }
}
