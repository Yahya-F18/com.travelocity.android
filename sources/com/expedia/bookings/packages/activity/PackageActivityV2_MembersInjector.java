package com.expedia.bookings.packages.activity;

import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import com.expedia.packages.shared.PackagesSharedViewModel;
import mr3.InterfaceC53110b;
import vt3.C78332b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class PackageActivityV2_MembersInjector implements InterfaceC53110b<PackageActivityV2> {
    private final InterfaceC83974a<C78332b<Boolean>> floatingLoaderProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> pkgSharedViewModelProvider;
    private final InterfaceC83974a<FlightViewModelFactory> viewModelFactoryProvider;

    public PackageActivityV2_MembersInjector(InterfaceC83974a<C78332b<Boolean>> interfaceC83974a, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a2, InterfaceC83974a<FlightViewModelFactory> interfaceC83974a3) {
        this.floatingLoaderProvider = interfaceC83974a;
        this.pkgSharedViewModelProvider = interfaceC83974a2;
        this.viewModelFactoryProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<PackageActivityV2> create(InterfaceC83974a<C78332b<Boolean>> interfaceC83974a, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a2, InterfaceC83974a<FlightViewModelFactory> interfaceC83974a3) {
        return new PackageActivityV2_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectFloatingLoader(PackageActivityV2 packageActivityV2, C78332b<Boolean> c78332b) {
        packageActivityV2.floatingLoader = c78332b;
    }

    public static void injectPkgSharedViewModel(PackageActivityV2 packageActivityV2, PackagesSharedViewModel packagesSharedViewModel) {
        packageActivityV2.pkgSharedViewModel = packagesSharedViewModel;
    }

    public static void injectViewModelFactory(PackageActivityV2 packageActivityV2, FlightViewModelFactory flightViewModelFactory) {
        packageActivityV2.viewModelFactory = flightViewModelFactory;
    }

    public void injectMembers(PackageActivityV2 packageActivityV2) {
        injectFloatingLoader(packageActivityV2, this.floatingLoaderProvider.get());
        injectPkgSharedViewModel(packageActivityV2, this.pkgSharedViewModelProvider.get());
        injectViewModelFactory(packageActivityV2, this.viewModelFactoryProvider.get());
    }
}
