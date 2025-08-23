package com.expedia.packages.checkout;

import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import com.expedia.packages.shared.PackagesNavigationSource;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class PackagesWebCheckoutFragment_MembersInjector implements InterfaceC53110b<PackagesWebCheckoutFragment> {
    private final InterfaceC83974a<ItinCheckoutUtil> itinCheckoutUtilProvider;
    private final InterfaceC83974a<PackagesNavigationSource> navigationSourceProvider;
    private final InterfaceC83974a<ViewModelFactory> viewModelFactoryProvider;
    private final InterfaceC83974a<PackagesWebCheckoutFragmentViewModel> webCheckoutFragmentViewModelProvider;

    public PackagesWebCheckoutFragment_MembersInjector(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<PackagesWebCheckoutFragmentViewModel> interfaceC83974a2, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a3, InterfaceC83974a<ItinCheckoutUtil> interfaceC83974a4) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.webCheckoutFragmentViewModelProvider = interfaceC83974a2;
        this.navigationSourceProvider = interfaceC83974a3;
        this.itinCheckoutUtilProvider = interfaceC83974a4;
    }

    public static InterfaceC53110b<PackagesWebCheckoutFragment> create(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<PackagesWebCheckoutFragmentViewModel> interfaceC83974a2, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a3, InterfaceC83974a<ItinCheckoutUtil> interfaceC83974a4) {
        return new PackagesWebCheckoutFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static void injectItinCheckoutUtil(PackagesWebCheckoutFragment packagesWebCheckoutFragment, ItinCheckoutUtil itinCheckoutUtil) {
        packagesWebCheckoutFragment.itinCheckoutUtil = itinCheckoutUtil;
    }

    public static void injectNavigationSource(PackagesWebCheckoutFragment packagesWebCheckoutFragment, PackagesNavigationSource packagesNavigationSource) {
        packagesWebCheckoutFragment.navigationSource = packagesNavigationSource;
    }

    public static void injectViewModelFactory(PackagesWebCheckoutFragment packagesWebCheckoutFragment, ViewModelFactory viewModelFactory) {
        packagesWebCheckoutFragment.viewModelFactory = viewModelFactory;
    }

    public static void injectWebCheckoutFragmentViewModelProvider(PackagesWebCheckoutFragment packagesWebCheckoutFragment, InterfaceC83974a<PackagesWebCheckoutFragmentViewModel> interfaceC83974a) {
        packagesWebCheckoutFragment.webCheckoutFragmentViewModelProvider = interfaceC83974a;
    }

    public void injectMembers(PackagesWebCheckoutFragment packagesWebCheckoutFragment) {
        injectViewModelFactory(packagesWebCheckoutFragment, this.viewModelFactoryProvider.get());
        injectWebCheckoutFragmentViewModelProvider(packagesWebCheckoutFragment, this.webCheckoutFragmentViewModelProvider);
        injectNavigationSource(packagesWebCheckoutFragment, this.navigationSourceProvider.get());
        injectItinCheckoutUtil(packagesWebCheckoutFragment, this.itinCheckoutUtilProvider.get());
    }
}
