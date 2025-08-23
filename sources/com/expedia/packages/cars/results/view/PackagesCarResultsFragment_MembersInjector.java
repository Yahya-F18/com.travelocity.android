package com.expedia.packages.cars.results.view;

import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.legacy.utils.PackagesWebViewNavUtils;
import com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModel;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class PackagesCarResultsFragment_MembersInjector implements InterfaceC53110b<PackagesCarResultsFragment> {
    private final InterfaceC83974a<PackagesWebViewNavUtils> packagesWebViewNavUtilsProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<ViewModelFactory> viewModelFactoryProvider;
    private final InterfaceC83974a<PackagesCarResultsViewModel> viewModelProvider;

    public PackagesCarResultsFragment_MembersInjector(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<PackagesCarResultsViewModel> interfaceC83974a2, InterfaceC83974a<PackagesWebViewNavUtils> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.viewModelProvider = interfaceC83974a2;
        this.packagesWebViewNavUtilsProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
    }

    public static InterfaceC53110b<PackagesCarResultsFragment> create(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<PackagesCarResultsViewModel> interfaceC83974a2, InterfaceC83974a<PackagesWebViewNavUtils> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new PackagesCarResultsFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static void injectPackagesWebViewNavUtils(PackagesCarResultsFragment packagesCarResultsFragment, PackagesWebViewNavUtils packagesWebViewNavUtils) {
        packagesCarResultsFragment.packagesWebViewNavUtils = packagesWebViewNavUtils;
    }

    public static void injectTnLEvaluator(PackagesCarResultsFragment packagesCarResultsFragment, TnLEvaluator tnLEvaluator) {
        packagesCarResultsFragment.tnLEvaluator = tnLEvaluator;
    }

    public static void injectViewModelFactory(PackagesCarResultsFragment packagesCarResultsFragment, ViewModelFactory viewModelFactory) {
        packagesCarResultsFragment.viewModelFactory = viewModelFactory;
    }

    public static void injectViewModelProvider(PackagesCarResultsFragment packagesCarResultsFragment, InterfaceC83974a<PackagesCarResultsViewModel> interfaceC83974a) {
        packagesCarResultsFragment.viewModelProvider = interfaceC83974a;
    }

    public void injectMembers(PackagesCarResultsFragment packagesCarResultsFragment) {
        injectViewModelFactory(packagesCarResultsFragment, this.viewModelFactoryProvider.get());
        injectViewModelProvider(packagesCarResultsFragment, this.viewModelProvider);
        injectPackagesWebViewNavUtils(packagesCarResultsFragment, this.packagesWebViewNavUtilsProvider.get());
        injectTnLEvaluator(packagesCarResultsFragment, this.tnLEvaluatorProvider.get());
    }
}
