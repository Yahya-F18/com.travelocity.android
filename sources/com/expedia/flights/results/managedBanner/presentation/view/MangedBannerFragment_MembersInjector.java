package com.expedia.flights.results.managedBanner.presentation.view;

import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class MangedBannerFragment_MembersInjector implements InterfaceC53110b<MangedBannerFragment> {
    private final InterfaceC83974a<DeepLinkActionHandler> deepLinkActionHandlerProvider;
    private final InterfaceC83974a<FlightsNavigationSourceProviderFactory> flightsNavigationSourceProviderFactoryProvider;

    public MangedBannerFragment_MembersInjector(InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a, InterfaceC83974a<FlightsNavigationSourceProviderFactory> interfaceC83974a2) {
        this.deepLinkActionHandlerProvider = interfaceC83974a;
        this.flightsNavigationSourceProviderFactoryProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<MangedBannerFragment> create(InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a, InterfaceC83974a<FlightsNavigationSourceProviderFactory> interfaceC83974a2) {
        return new MangedBannerFragment_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectDeepLinkActionHandler(MangedBannerFragment mangedBannerFragment, DeepLinkActionHandler deepLinkActionHandler) {
        mangedBannerFragment.deepLinkActionHandler = deepLinkActionHandler;
    }

    public static void injectFlightsNavigationSourceProviderFactory(MangedBannerFragment mangedBannerFragment, FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory) {
        mangedBannerFragment.flightsNavigationSourceProviderFactory = flightsNavigationSourceProviderFactory;
    }

    public void injectMembers(MangedBannerFragment mangedBannerFragment) {
        injectDeepLinkActionHandler(mangedBannerFragment, this.deepLinkActionHandlerProvider.get());
        injectFlightsNavigationSourceProviderFactory(mangedBannerFragment, this.flightsNavigationSourceProviderFactoryProvider.get());
    }
}
