package com.expedia.flights.shared.launchers;

import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsLinkLauncherImpl_Factory implements InterfaceC86007c<FlightsLinkLauncherImpl> {
    private final InterfaceC83974a<FlightsNavigationSourceProviderFactory> flightsNavigationSourceProviderFactoryProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;

    public FlightsLinkLauncherImpl_Factory(InterfaceC83974a<SignInLauncher> interfaceC83974a, InterfaceC83974a<FlightsNavigationSourceProviderFactory> interfaceC83974a2) {
        this.signInLauncherProvider = interfaceC83974a;
        this.flightsNavigationSourceProviderFactoryProvider = interfaceC83974a2;
    }

    public static FlightsLinkLauncherImpl_Factory create(InterfaceC83974a<SignInLauncher> interfaceC83974a, InterfaceC83974a<FlightsNavigationSourceProviderFactory> interfaceC83974a2) {
        return new FlightsLinkLauncherImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightsLinkLauncherImpl newInstance(SignInLauncher signInLauncher, FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory) {
        return new FlightsLinkLauncherImpl(signInLauncher, flightsNavigationSourceProviderFactory);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsLinkLauncherImpl get() {
        return newInstance(this.signInLauncherProvider.get(), this.flightsNavigationSourceProviderFactoryProvider.get());
    }
}
