package com.expedia.shopping.flights.search.view;

import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.utils.navigation.PackageNavUtils;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import com.expedia.shopping.flights.search.FlightSearchFragmentDependencySource;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class FlightSearchFragment_MembersInjector implements InterfaceC53110b<FlightSearchFragment> {
    private final InterfaceC83974a<DeepLinkIntentFactory> deepLinkIntentFactoryProvider;
    private final InterfaceC83974a<FlightSearchFragmentDependencySource> flightSearchFragmentDependencySourceProvider;
    private final InterfaceC83974a<PackageNavUtils> packageNavUtilsProvider;
    private final InterfaceC83974a<FlightViewModelFactory> viewModelFactoryProvider;

    public FlightSearchFragment_MembersInjector(InterfaceC83974a<FlightViewModelFactory> interfaceC83974a, InterfaceC83974a<FlightSearchFragmentDependencySource> interfaceC83974a2, InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a3, InterfaceC83974a<PackageNavUtils> interfaceC83974a4) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.flightSearchFragmentDependencySourceProvider = interfaceC83974a2;
        this.deepLinkIntentFactoryProvider = interfaceC83974a3;
        this.packageNavUtilsProvider = interfaceC83974a4;
    }

    public static InterfaceC53110b<FlightSearchFragment> create(InterfaceC83974a<FlightViewModelFactory> interfaceC83974a, InterfaceC83974a<FlightSearchFragmentDependencySource> interfaceC83974a2, InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a3, InterfaceC83974a<PackageNavUtils> interfaceC83974a4) {
        return new FlightSearchFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static void injectDeepLinkIntentFactory(FlightSearchFragment flightSearchFragment, DeepLinkIntentFactory deepLinkIntentFactory) {
        flightSearchFragment.deepLinkIntentFactory = deepLinkIntentFactory;
    }

    public static void injectFlightSearchFragmentDependencySource(FlightSearchFragment flightSearchFragment, FlightSearchFragmentDependencySource flightSearchFragmentDependencySource) {
        flightSearchFragment.flightSearchFragmentDependencySource = flightSearchFragmentDependencySource;
    }

    public static void injectPackageNavUtils(FlightSearchFragment flightSearchFragment, PackageNavUtils packageNavUtils) {
        flightSearchFragment.packageNavUtils = packageNavUtils;
    }

    public static void injectViewModelFactory(FlightSearchFragment flightSearchFragment, FlightViewModelFactory flightViewModelFactory) {
        flightSearchFragment.viewModelFactory = flightViewModelFactory;
    }

    public void injectMembers(FlightSearchFragment flightSearchFragment) {
        injectViewModelFactory(flightSearchFragment, this.viewModelFactoryProvider.get());
        injectFlightSearchFragmentDependencySource(flightSearchFragment, this.flightSearchFragmentDependencySourceProvider.get());
        injectDeepLinkIntentFactory(flightSearchFragment, this.deepLinkIntentFactoryProvider.get());
        injectPackageNavUtils(flightSearchFragment, this.packageNavUtilsProvider.get());
    }
}
