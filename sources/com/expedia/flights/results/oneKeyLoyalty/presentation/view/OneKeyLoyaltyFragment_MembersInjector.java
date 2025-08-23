package com.expedia.flights.results.oneKeyLoyalty.presentation.view;

import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class OneKeyLoyaltyFragment_MembersInjector implements InterfaceC53110b<OneKeyLoyaltyFragment> {
    private final InterfaceC83974a<FlightsNavigationSourceProviderFactory> flightsNavigationSourceProviderFactoryProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<FlightViewModelFactory> viewModelFactoryProvider;

    public OneKeyLoyaltyFragment_MembersInjector(InterfaceC83974a<FlightViewModelFactory> interfaceC83974a, InterfaceC83974a<SignInLauncher> interfaceC83974a2, InterfaceC83974a<FlightsNavigationSourceProviderFactory> interfaceC83974a3) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.signInLauncherProvider = interfaceC83974a2;
        this.flightsNavigationSourceProviderFactoryProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<OneKeyLoyaltyFragment> create(InterfaceC83974a<FlightViewModelFactory> interfaceC83974a, InterfaceC83974a<SignInLauncher> interfaceC83974a2, InterfaceC83974a<FlightsNavigationSourceProviderFactory> interfaceC83974a3) {
        return new OneKeyLoyaltyFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectFlightsNavigationSourceProviderFactory(OneKeyLoyaltyFragment oneKeyLoyaltyFragment, FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory) {
        oneKeyLoyaltyFragment.flightsNavigationSourceProviderFactory = flightsNavigationSourceProviderFactory;
    }

    public static void injectSignInLauncher(OneKeyLoyaltyFragment oneKeyLoyaltyFragment, SignInLauncher signInLauncher) {
        oneKeyLoyaltyFragment.signInLauncher = signInLauncher;
    }

    public static void injectViewModelFactory(OneKeyLoyaltyFragment oneKeyLoyaltyFragment, FlightViewModelFactory flightViewModelFactory) {
        oneKeyLoyaltyFragment.viewModelFactory = flightViewModelFactory;
    }

    public void injectMembers(OneKeyLoyaltyFragment oneKeyLoyaltyFragment) {
        injectViewModelFactory(oneKeyLoyaltyFragment, this.viewModelFactoryProvider.get());
        injectSignInLauncher(oneKeyLoyaltyFragment, this.signInLauncherProvider.get());
        injectFlightsNavigationSourceProviderFactory(oneKeyLoyaltyFragment, this.flightsNavigationSourceProviderFactoryProvider.get());
    }
}
