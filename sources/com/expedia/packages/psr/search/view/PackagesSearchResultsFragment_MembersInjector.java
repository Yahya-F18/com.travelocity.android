package com.expedia.packages.psr.search.view;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterViewModel;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.legacy.utils.PackagesWebViewNavUtils;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageFragmentViewModel;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel;
import com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class PackagesSearchResultsFragment_MembersInjector implements InterfaceC53110b<PackagesSearchResultsFragment> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<EGMapMemoryLogger> egMapMemoryLoggerProvider;
    private final InterfaceC83974a<SortAndFilterViewModel> filterViewModelProvider;
    private final InterfaceC83974a<PackagesWebViewNavUtils> packagesWebViewNavUtilsProvider;
    private final InterfaceC83974a<PackageDetailsPageFragmentViewModel> psrDetailsPageViewModelProvider;
    private final InterfaceC83974a<PackagesSearchResultsFragmentViewModel> searchResultsViewModelProvider;
    private final InterfaceC83974a<FilterSearchSuggestionViewModel> searchSuggestionViewModelProvider;
    private final InterfaceC83974a<PSRSortAndFilterViewModel> sortAndFilterViewModelProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<ViewModelFactory> viewModelFactoryProvider;

    public PackagesSearchResultsFragment_MembersInjector(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<PackagesSearchResultsFragmentViewModel> interfaceC83974a2, InterfaceC83974a<PSRSortAndFilterViewModel> interfaceC83974a3, InterfaceC83974a<PackageDetailsPageFragmentViewModel> interfaceC83974a4, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a5, InterfaceC83974a<PackagesWebViewNavUtils> interfaceC83974a6, InterfaceC83974a<SortAndFilterViewModel> interfaceC83974a7, InterfaceC83974a<FilterSearchSuggestionViewModel> interfaceC83974a8, InterfaceC83974a<StringSource> interfaceC83974a9, InterfaceC83974a<TnLEvaluator> interfaceC83974a10, InterfaceC83974a<EGMapMemoryLogger> interfaceC83974a11) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.searchResultsViewModelProvider = interfaceC83974a2;
        this.sortAndFilterViewModelProvider = interfaceC83974a3;
        this.psrDetailsPageViewModelProvider = interfaceC83974a4;
        this.contextInputProvider = interfaceC83974a5;
        this.packagesWebViewNavUtilsProvider = interfaceC83974a6;
        this.filterViewModelProvider = interfaceC83974a7;
        this.searchSuggestionViewModelProvider = interfaceC83974a8;
        this.stringSourceProvider = interfaceC83974a9;
        this.tnLEvaluatorProvider = interfaceC83974a10;
        this.egMapMemoryLoggerProvider = interfaceC83974a11;
    }

    public static InterfaceC53110b<PackagesSearchResultsFragment> create(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<PackagesSearchResultsFragmentViewModel> interfaceC83974a2, InterfaceC83974a<PSRSortAndFilterViewModel> interfaceC83974a3, InterfaceC83974a<PackageDetailsPageFragmentViewModel> interfaceC83974a4, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a5, InterfaceC83974a<PackagesWebViewNavUtils> interfaceC83974a6, InterfaceC83974a<SortAndFilterViewModel> interfaceC83974a7, InterfaceC83974a<FilterSearchSuggestionViewModel> interfaceC83974a8, InterfaceC83974a<StringSource> interfaceC83974a9, InterfaceC83974a<TnLEvaluator> interfaceC83974a10, InterfaceC83974a<EGMapMemoryLogger> interfaceC83974a11) {
        return new PackagesSearchResultsFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static void injectContextInputProvider(PackagesSearchResultsFragment packagesSearchResultsFragment, BexApiContextInputProvider bexApiContextInputProvider) {
        packagesSearchResultsFragment.contextInputProvider = bexApiContextInputProvider;
    }

    public static void injectEgMapMemoryLogger(PackagesSearchResultsFragment packagesSearchResultsFragment, EGMapMemoryLogger eGMapMemoryLogger) {
        packagesSearchResultsFragment.egMapMemoryLogger = eGMapMemoryLogger;
    }

    public static void injectFilterViewModel(PackagesSearchResultsFragment packagesSearchResultsFragment, SortAndFilterViewModel sortAndFilterViewModel) {
        packagesSearchResultsFragment.filterViewModel = sortAndFilterViewModel;
    }

    public static void injectPackagesWebViewNavUtils(PackagesSearchResultsFragment packagesSearchResultsFragment, PackagesWebViewNavUtils packagesWebViewNavUtils) {
        packagesSearchResultsFragment.packagesWebViewNavUtils = packagesWebViewNavUtils;
    }

    public static void injectPsrDetailsPageViewModel(PackagesSearchResultsFragment packagesSearchResultsFragment, PackageDetailsPageFragmentViewModel packageDetailsPageFragmentViewModel) {
        packagesSearchResultsFragment.psrDetailsPageViewModel = packageDetailsPageFragmentViewModel;
    }

    public static void injectSearchResultsViewModelProvider(PackagesSearchResultsFragment packagesSearchResultsFragment, InterfaceC83974a<PackagesSearchResultsFragmentViewModel> interfaceC83974a) {
        packagesSearchResultsFragment.searchResultsViewModelProvider = interfaceC83974a;
    }

    public static void injectSearchSuggestionViewModel(PackagesSearchResultsFragment packagesSearchResultsFragment, FilterSearchSuggestionViewModel filterSearchSuggestionViewModel) {
        packagesSearchResultsFragment.searchSuggestionViewModel = filterSearchSuggestionViewModel;
    }

    public static void injectSortAndFilterViewModel(PackagesSearchResultsFragment packagesSearchResultsFragment, PSRSortAndFilterViewModel pSRSortAndFilterViewModel) {
        packagesSearchResultsFragment.sortAndFilterViewModel = pSRSortAndFilterViewModel;
    }

    public static void injectStringSource(PackagesSearchResultsFragment packagesSearchResultsFragment, StringSource stringSource) {
        packagesSearchResultsFragment.stringSource = stringSource;
    }

    public static void injectTnLEvaluator(PackagesSearchResultsFragment packagesSearchResultsFragment, TnLEvaluator tnLEvaluator) {
        packagesSearchResultsFragment.tnLEvaluator = tnLEvaluator;
    }

    public static void injectViewModelFactory(PackagesSearchResultsFragment packagesSearchResultsFragment, ViewModelFactory viewModelFactory) {
        packagesSearchResultsFragment.viewModelFactory = viewModelFactory;
    }

    public void injectMembers(PackagesSearchResultsFragment packagesSearchResultsFragment) {
        injectViewModelFactory(packagesSearchResultsFragment, this.viewModelFactoryProvider.get());
        injectSearchResultsViewModelProvider(packagesSearchResultsFragment, this.searchResultsViewModelProvider);
        injectSortAndFilterViewModel(packagesSearchResultsFragment, this.sortAndFilterViewModelProvider.get());
        injectPsrDetailsPageViewModel(packagesSearchResultsFragment, this.psrDetailsPageViewModelProvider.get());
        injectContextInputProvider(packagesSearchResultsFragment, this.contextInputProvider.get());
        injectPackagesWebViewNavUtils(packagesSearchResultsFragment, this.packagesWebViewNavUtilsProvider.get());
        injectFilterViewModel(packagesSearchResultsFragment, this.filterViewModelProvider.get());
        injectSearchSuggestionViewModel(packagesSearchResultsFragment, this.searchSuggestionViewModelProvider.get());
        injectStringSource(packagesSearchResultsFragment, this.stringSourceProvider.get());
        injectTnLEvaluator(packagesSearchResultsFragment, this.tnLEvaluatorProvider.get());
        injectEgMapMemoryLogger(packagesSearchResultsFragment, this.egMapMemoryLoggerProvider.get());
    }
}
