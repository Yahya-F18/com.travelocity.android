package com.expedia.packages.psr.search.p132vm.results;

import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import com.expedia.packages.psr.detailsPage.data.PackageDetailsPageSharedStateManager;
import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesRepository;
import com.expedia.packages.psr.network.sortAndFilter.PSRSortAndFilterRepository;
import com.expedia.packages.psr.search.shared.PSRSortAndFilterSharedStateHandler;
import com.expedia.packages.psr.search.tracking.PackageSearchResultsScreenTracking;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.toolbar.PackageToolbarDataProvider;
import java.util.Map;
import tz2.InterfaceC74584p;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSearchResultsFragmentViewModelImpl_Factory implements InterfaceC86007c<PackagesSearchResultsFragmentViewModelImpl> {
    private final InterfaceC83974a<CalendarRules> calendarRulesProvider;
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> extensionsProvider;
    private final InterfaceC83974a<InterfaceC74584p> httpClientProvider;
    private final InterfaceC83974a<PackageDetailsPageSharedStateManager> packageDetailSharedStateManagerProvider;
    private final InterfaceC83974a<PageUsableData> pageUsableDataProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> pkgSharedViewModelProvider;
    private final InterfaceC83974a<PSRSelectPackagesRepository> psrSelectPackagesRepositoryProvider;
    private final InterfaceC83974a<PSRSortAndFilterRepository> psrSortAndFilterRepositoryProvider;
    private final InterfaceC83974a<PSRTelemetryLogger> psrTelemetryLoggerProvider;
    private final InterfaceC83974a<PSRSortAndFilterSharedStateHandler> sharedStateHandlerProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<PackageToolbarDataProvider> toolbarDataProvider;
    private final InterfaceC83974a<PackageSearchResultsScreenTracking> trackingProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;

    public PackagesSearchResultsFragmentViewModelImpl_Factory(InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a, InterfaceC83974a<PackageToolbarDataProvider> interfaceC83974a2, InterfaceC83974a<PackageSearchResultsScreenTracking> interfaceC83974a3, InterfaceC83974a<PSRSelectPackagesRepository> interfaceC83974a4, InterfaceC83974a<PSRSortAndFilterRepository> interfaceC83974a5, InterfaceC83974a<PSRSortAndFilterSharedStateHandler> interfaceC83974a6, InterfaceC83974a<PackageDetailsPageSharedStateManager> interfaceC83974a7, InterfaceC83974a<PSRTelemetryLogger> interfaceC83974a8, InterfaceC83974a<PageUsableData> interfaceC83974a9, InterfaceC83974a<CalendarRules> interfaceC83974a10, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a11, InterfaceC83974a<StringSource> interfaceC83974a12, InterfaceC83974a<SignInLauncher> interfaceC83974a13, InterfaceC83974a<TnLEvaluator> interfaceC83974a14, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a15, InterfaceC83974a<InterfaceC74584p> interfaceC83974a16) {
        this.pkgSharedViewModelProvider = interfaceC83974a;
        this.toolbarDataProvider = interfaceC83974a2;
        this.trackingProvider = interfaceC83974a3;
        this.psrSelectPackagesRepositoryProvider = interfaceC83974a4;
        this.psrSortAndFilterRepositoryProvider = interfaceC83974a5;
        this.sharedStateHandlerProvider = interfaceC83974a6;
        this.packageDetailSharedStateManagerProvider = interfaceC83974a7;
        this.psrTelemetryLoggerProvider = interfaceC83974a8;
        this.pageUsableDataProvider = interfaceC83974a9;
        this.calendarRulesProvider = interfaceC83974a10;
        this.extensionsProvider = interfaceC83974a11;
        this.stringSourceProvider = interfaceC83974a12;
        this.signInLauncherProvider = interfaceC83974a13;
        this.tnLEvaluatorProvider = interfaceC83974a14;
        this.userLoginStateChangeListenerProvider = interfaceC83974a15;
        this.httpClientProvider = interfaceC83974a16;
    }

    public static PackagesSearchResultsFragmentViewModelImpl_Factory create(InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a, InterfaceC83974a<PackageToolbarDataProvider> interfaceC83974a2, InterfaceC83974a<PackageSearchResultsScreenTracking> interfaceC83974a3, InterfaceC83974a<PSRSelectPackagesRepository> interfaceC83974a4, InterfaceC83974a<PSRSortAndFilterRepository> interfaceC83974a5, InterfaceC83974a<PSRSortAndFilterSharedStateHandler> interfaceC83974a6, InterfaceC83974a<PackageDetailsPageSharedStateManager> interfaceC83974a7, InterfaceC83974a<PSRTelemetryLogger> interfaceC83974a8, InterfaceC83974a<PageUsableData> interfaceC83974a9, InterfaceC83974a<CalendarRules> interfaceC83974a10, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a11, InterfaceC83974a<StringSource> interfaceC83974a12, InterfaceC83974a<SignInLauncher> interfaceC83974a13, InterfaceC83974a<TnLEvaluator> interfaceC83974a14, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a15, InterfaceC83974a<InterfaceC74584p> interfaceC83974a16) {
        return new PackagesSearchResultsFragmentViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16);
    }

    public static PackagesSearchResultsFragmentViewModelImpl newInstance(PackagesSharedViewModel packagesSharedViewModel, PackageToolbarDataProvider packageToolbarDataProvider, PackageSearchResultsScreenTracking packageSearchResultsScreenTracking, PSRSelectPackagesRepository pSRSelectPackagesRepository, PSRSortAndFilterRepository pSRSortAndFilterRepository, PSRSortAndFilterSharedStateHandler pSRSortAndFilterSharedStateHandler, PackageDetailsPageSharedStateManager packageDetailsPageSharedStateManager, PSRTelemetryLogger pSRTelemetryLogger, PageUsableData pageUsableData, CalendarRules calendarRules, Map<Component, Map<String, Object>> map, StringSource stringSource, SignInLauncher signInLauncher, TnLEvaluator tnLEvaluator, UserLoginStateChangeListener userLoginStateChangeListener, InterfaceC74584p interfaceC74584p) {
        return new PackagesSearchResultsFragmentViewModelImpl(packagesSharedViewModel, packageToolbarDataProvider, packageSearchResultsScreenTracking, pSRSelectPackagesRepository, pSRSortAndFilterRepository, pSRSortAndFilterSharedStateHandler, packageDetailsPageSharedStateManager, pSRTelemetryLogger, pageUsableData, calendarRules, map, stringSource, signInLauncher, tnLEvaluator, userLoginStateChangeListener, interfaceC74584p);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesSearchResultsFragmentViewModelImpl get() {
        return newInstance(this.pkgSharedViewModelProvider.get(), this.toolbarDataProvider.get(), this.trackingProvider.get(), this.psrSelectPackagesRepositoryProvider.get(), this.psrSortAndFilterRepositoryProvider.get(), this.sharedStateHandlerProvider.get(), this.packageDetailSharedStateManagerProvider.get(), this.psrTelemetryLoggerProvider.get(), this.pageUsableDataProvider.get(), this.calendarRulesProvider.get(), this.extensionsProvider.get(), this.stringSourceProvider.get(), this.signInLauncherProvider.get(), this.tnLEvaluatorProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.httpClientProvider.get());
    }
}
