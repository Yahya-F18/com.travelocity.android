package com.expedia.packages.search.view;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.packages.search.viewModel.PackagesSearchFragmentViewModel;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class PackagesSearchFragment_MembersInjector implements InterfaceC53110b<PackagesSearchFragment> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<PackagesNavigationSource> packagesNavSourceProvider;
    private final InterfaceC83974a<PackagesSearchFragmentViewModel> packagesSearchFragmentViewModelProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> pkgSharedViewModelProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;
    private final InterfaceC83974a<SearchFormLogHelper> searchFormLogHelperProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public PackagesSearchFragment_MembersInjector(InterfaceC83974a<PackagesSearchFragmentViewModel> interfaceC83974a, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a2, InterfaceC83974a<ABTestEvaluator> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a5, InterfaceC83974a<SearchFormHelper> interfaceC83974a6, InterfaceC83974a<SearchFormLogHelper> interfaceC83974a7, InterfaceC83974a<PointOfSaleSource> interfaceC83974a8) {
        this.packagesSearchFragmentViewModelProvider = interfaceC83974a;
        this.packagesNavSourceProvider = interfaceC83974a2;
        this.abTestEvaluatorProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
        this.pkgSharedViewModelProvider = interfaceC83974a5;
        this.searchFormHelperProvider = interfaceC83974a6;
        this.searchFormLogHelperProvider = interfaceC83974a7;
        this.pointOfSaleSourceProvider = interfaceC83974a8;
    }

    public static InterfaceC53110b<PackagesSearchFragment> create(InterfaceC83974a<PackagesSearchFragmentViewModel> interfaceC83974a, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a2, InterfaceC83974a<ABTestEvaluator> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a5, InterfaceC83974a<SearchFormHelper> interfaceC83974a6, InterfaceC83974a<SearchFormLogHelper> interfaceC83974a7, InterfaceC83974a<PointOfSaleSource> interfaceC83974a8) {
        return new PackagesSearchFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static void injectAbTestEvaluator(PackagesSearchFragment packagesSearchFragment, ABTestEvaluator aBTestEvaluator) {
        packagesSearchFragment.abTestEvaluator = aBTestEvaluator;
    }

    public static void injectPackagesNavSource(PackagesSearchFragment packagesSearchFragment, PackagesNavigationSource packagesNavigationSource) {
        packagesSearchFragment.packagesNavSource = packagesNavigationSource;
    }

    public static void injectPackagesSearchFragmentViewModel(PackagesSearchFragment packagesSearchFragment, PackagesSearchFragmentViewModel packagesSearchFragmentViewModel) {
        packagesSearchFragment.packagesSearchFragmentViewModel = packagesSearchFragmentViewModel;
    }

    public static void injectPkgSharedViewModel(PackagesSearchFragment packagesSearchFragment, PackagesSharedViewModel packagesSharedViewModel) {
        packagesSearchFragment.pkgSharedViewModel = packagesSharedViewModel;
    }

    public static void injectPointOfSaleSource(PackagesSearchFragment packagesSearchFragment, PointOfSaleSource pointOfSaleSource) {
        packagesSearchFragment.pointOfSaleSource = pointOfSaleSource;
    }

    public static void injectSearchFormHelper(PackagesSearchFragment packagesSearchFragment, SearchFormHelper searchFormHelper) {
        packagesSearchFragment.searchFormHelper = searchFormHelper;
    }

    public static void injectSearchFormLogHelper(PackagesSearchFragment packagesSearchFragment, SearchFormLogHelper searchFormLogHelper) {
        packagesSearchFragment.searchFormLogHelper = searchFormLogHelper;
    }

    public static void injectTnLEvaluator(PackagesSearchFragment packagesSearchFragment, TnLEvaluator tnLEvaluator) {
        packagesSearchFragment.tnLEvaluator = tnLEvaluator;
    }

    public void injectMembers(PackagesSearchFragment packagesSearchFragment) {
        injectPackagesSearchFragmentViewModel(packagesSearchFragment, this.packagesSearchFragmentViewModelProvider.get());
        injectPackagesNavSource(packagesSearchFragment, this.packagesNavSourceProvider.get());
        injectAbTestEvaluator(packagesSearchFragment, this.abTestEvaluatorProvider.get());
        injectTnLEvaluator(packagesSearchFragment, this.tnLEvaluatorProvider.get());
        injectPkgSharedViewModel(packagesSearchFragment, this.pkgSharedViewModelProvider.get());
        injectSearchFormHelper(packagesSearchFragment, this.searchFormHelperProvider.get());
        injectSearchFormLogHelper(packagesSearchFragment, this.searchFormLogHelperProvider.get());
        injectPointOfSaleSource(packagesSearchFragment, this.pointOfSaleSourceProvider.get());
    }
}
