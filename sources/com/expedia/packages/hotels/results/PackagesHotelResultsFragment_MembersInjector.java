package com.expedia.packages.hotels.results;

import com.expedia.account.user.IUserStateManager;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.searchresults.HotelResultsViewModel;
import com.expedia.hotels.searchresults.tracking.RecentActivitiesAnalyticsHandler;
import com.expedia.hotels.utils.HotelEventsUtil;
import com.expedia.hotels.utils.HotelExposureInputs;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class PackagesHotelResultsFragment_MembersInjector implements InterfaceC53110b<PackagesHotelResultsFragment> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<EGMapMemoryLogger> egMapMemoryLoggerProvider;
    private final InterfaceC83974a<EGWebViewLauncher> egWebViewLauncherProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> featureConfigProvider;
    private final InterfaceC83974a<HotelEventsUtil> hotelEventUtilProvider;
    private final InterfaceC83974a<HotelExposureInputs> hotelExposureInputsProvider;
    private final InterfaceC83974a<HotelLauncher> hotelLauncherProvider;
    private final InterfaceC83974a<HotelResultsViewModel> hotelResultsViewModelProvider;
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> loggerProvider;
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> packageSharedVMProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posProvider;
    private final InterfaceC83974a<RecentActivitiesAnalyticsHandler> recentActivitiesAnalyticsHandlerProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;
    private final InterfaceC83974a<SearchFormLogHelper> searchFormLogHelperProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<ViewModelFactory> viewModelFactoryProvider;
    private final InterfaceC83974a<PackagesHotelResultsFragmentViewModel> viewModelProvider;
    private final InterfaceC83974a<WebCheckoutCookieManager> webCheckoutCookieManagerProvider;
    private final InterfaceC83974a<WebViewHeaderProvider> webViewHeaderProvider;

    public PackagesHotelResultsFragment_MembersInjector(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<PackagesHotelResultsFragmentViewModel> interfaceC83974a2, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<HotelLauncher> interfaceC83974a5, InterfaceC83974a<RemoteLogger> interfaceC83974a6, InterfaceC83974a<WebCheckoutCookieManager> interfaceC83974a7, InterfaceC83974a<HotelResultsViewModel> interfaceC83974a8, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a9, InterfaceC83974a<HotelExposureInputs> interfaceC83974a10, InterfaceC83974a<IUserStateManager> interfaceC83974a11, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a12, InterfaceC83974a<RecentActivitiesAnalyticsHandler> interfaceC83974a13, InterfaceC83974a<SearchFormHelper> interfaceC83974a14, InterfaceC83974a<SearchFormLogHelper> interfaceC83974a15, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a16, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a17, InterfaceC83974a<NonFatalLogger> interfaceC83974a18, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a19, InterfaceC83974a<HotelEventsUtil> interfaceC83974a20, InterfaceC83974a<EGMapMemoryLogger> interfaceC83974a21, InterfaceC83974a<ABTestEvaluator> interfaceC83974a22, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a23, InterfaceC83974a<BuildConfigProvider> interfaceC83974a24) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.viewModelProvider = interfaceC83974a2;
        this.packageSharedVMProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
        this.hotelLauncherProvider = interfaceC83974a5;
        this.remoteLoggerProvider = interfaceC83974a6;
        this.webCheckoutCookieManagerProvider = interfaceC83974a7;
        this.hotelResultsViewModelProvider = interfaceC83974a8;
        this.contextInputProvider = interfaceC83974a9;
        this.hotelExposureInputsProvider = interfaceC83974a10;
        this.userStateManagerProvider = interfaceC83974a11;
        this.egWebViewLauncherProvider = interfaceC83974a12;
        this.recentActivitiesAnalyticsHandlerProvider = interfaceC83974a13;
        this.searchFormHelperProvider = interfaceC83974a14;
        this.searchFormLogHelperProvider = interfaceC83974a15;
        this.webViewHeaderProvider = interfaceC83974a16;
        this.posProvider = interfaceC83974a17;
        this.nonFatalLoggerProvider = interfaceC83974a18;
        this.featureConfigProvider = interfaceC83974a19;
        this.hotelEventUtilProvider = interfaceC83974a20;
        this.egMapMemoryLoggerProvider = interfaceC83974a21;
        this.abTestEvaluatorProvider = interfaceC83974a22;
        this.loggerProvider = interfaceC83974a23;
        this.buildConfigProvider = interfaceC83974a24;
    }

    public static InterfaceC53110b<PackagesHotelResultsFragment> create(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<PackagesHotelResultsFragmentViewModel> interfaceC83974a2, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<HotelLauncher> interfaceC83974a5, InterfaceC83974a<RemoteLogger> interfaceC83974a6, InterfaceC83974a<WebCheckoutCookieManager> interfaceC83974a7, InterfaceC83974a<HotelResultsViewModel> interfaceC83974a8, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a9, InterfaceC83974a<HotelExposureInputs> interfaceC83974a10, InterfaceC83974a<IUserStateManager> interfaceC83974a11, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a12, InterfaceC83974a<RecentActivitiesAnalyticsHandler> interfaceC83974a13, InterfaceC83974a<SearchFormHelper> interfaceC83974a14, InterfaceC83974a<SearchFormLogHelper> interfaceC83974a15, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a16, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a17, InterfaceC83974a<NonFatalLogger> interfaceC83974a18, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a19, InterfaceC83974a<HotelEventsUtil> interfaceC83974a20, InterfaceC83974a<EGMapMemoryLogger> interfaceC83974a21, InterfaceC83974a<ABTestEvaluator> interfaceC83974a22, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a23, InterfaceC83974a<BuildConfigProvider> interfaceC83974a24) {
        return new PackagesHotelResultsFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24);
    }

    public static void injectAbTestEvaluator(PackagesHotelResultsFragment packagesHotelResultsFragment, ABTestEvaluator aBTestEvaluator) {
        packagesHotelResultsFragment.abTestEvaluator = aBTestEvaluator;
    }

    public static void injectBuildConfigProvider(PackagesHotelResultsFragment packagesHotelResultsFragment, BuildConfigProvider buildConfigProvider) {
        packagesHotelResultsFragment.buildConfigProvider = buildConfigProvider;
    }

    public static void injectContextInputProvider(PackagesHotelResultsFragment packagesHotelResultsFragment, BexApiContextInputProvider bexApiContextInputProvider) {
        packagesHotelResultsFragment.contextInputProvider = bexApiContextInputProvider;
    }

    public static void injectEgMapMemoryLogger(PackagesHotelResultsFragment packagesHotelResultsFragment, EGMapMemoryLogger eGMapMemoryLogger) {
        packagesHotelResultsFragment.egMapMemoryLogger = eGMapMemoryLogger;
    }

    public static void injectEgWebViewLauncher(PackagesHotelResultsFragment packagesHotelResultsFragment, EGWebViewLauncher eGWebViewLauncher) {
        packagesHotelResultsFragment.egWebViewLauncher = eGWebViewLauncher;
    }

    public static void injectFeatureConfig(PackagesHotelResultsFragment packagesHotelResultsFragment, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        packagesHotelResultsFragment.featureConfig = productFlavourFeatureConfig;
    }

    public static void injectHotelEventUtil(PackagesHotelResultsFragment packagesHotelResultsFragment, HotelEventsUtil hotelEventsUtil) {
        packagesHotelResultsFragment.hotelEventUtil = hotelEventsUtil;
    }

    public static void injectHotelExposureInputs(PackagesHotelResultsFragment packagesHotelResultsFragment, HotelExposureInputs hotelExposureInputs) {
        packagesHotelResultsFragment.hotelExposureInputs = hotelExposureInputs;
    }

    public static void injectHotelLauncher(PackagesHotelResultsFragment packagesHotelResultsFragment, HotelLauncher hotelLauncher) {
        packagesHotelResultsFragment.hotelLauncher = hotelLauncher;
    }

    public static void injectHotelResultsViewModel(PackagesHotelResultsFragment packagesHotelResultsFragment, HotelResultsViewModel hotelResultsViewModel) {
        packagesHotelResultsFragment.hotelResultsViewModel = hotelResultsViewModel;
    }

    public static void injectLogger(PackagesHotelResultsFragment packagesHotelResultsFragment, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        packagesHotelResultsFragment.logger = firebaseCrashlyticsLogger;
    }

    public static void injectNonFatalLogger(PackagesHotelResultsFragment packagesHotelResultsFragment, NonFatalLogger nonFatalLogger) {
        packagesHotelResultsFragment.nonFatalLogger = nonFatalLogger;
    }

    public static void injectPackageSharedVM(PackagesHotelResultsFragment packagesHotelResultsFragment, PackagesSharedViewModel packagesSharedViewModel) {
        packagesHotelResultsFragment.packageSharedVM = packagesSharedViewModel;
    }

    public static void injectPosProvider(PackagesHotelResultsFragment packagesHotelResultsFragment, IPOSInfoProvider iPOSInfoProvider) {
        packagesHotelResultsFragment.posProvider = iPOSInfoProvider;
    }

    public static void injectRecentActivitiesAnalyticsHandler(PackagesHotelResultsFragment packagesHotelResultsFragment, RecentActivitiesAnalyticsHandler recentActivitiesAnalyticsHandler) {
        packagesHotelResultsFragment.recentActivitiesAnalyticsHandler = recentActivitiesAnalyticsHandler;
    }

    public static void injectRemoteLogger(PackagesHotelResultsFragment packagesHotelResultsFragment, RemoteLogger remoteLogger) {
        packagesHotelResultsFragment.remoteLogger = remoteLogger;
    }

    public static void injectSearchFormHelper(PackagesHotelResultsFragment packagesHotelResultsFragment, SearchFormHelper searchFormHelper) {
        packagesHotelResultsFragment.searchFormHelper = searchFormHelper;
    }

    public static void injectSearchFormLogHelper(PackagesHotelResultsFragment packagesHotelResultsFragment, SearchFormLogHelper searchFormLogHelper) {
        packagesHotelResultsFragment.searchFormLogHelper = searchFormLogHelper;
    }

    public static void injectTnLEvaluator(PackagesHotelResultsFragment packagesHotelResultsFragment, TnLEvaluator tnLEvaluator) {
        packagesHotelResultsFragment.tnLEvaluator = tnLEvaluator;
    }

    public static void injectUserStateManager(PackagesHotelResultsFragment packagesHotelResultsFragment, IUserStateManager iUserStateManager) {
        packagesHotelResultsFragment.userStateManager = iUserStateManager;
    }

    public static void injectViewModelFactory(PackagesHotelResultsFragment packagesHotelResultsFragment, ViewModelFactory viewModelFactory) {
        packagesHotelResultsFragment.viewModelFactory = viewModelFactory;
    }

    public static void injectViewModelProvider(PackagesHotelResultsFragment packagesHotelResultsFragment, InterfaceC83974a<PackagesHotelResultsFragmentViewModel> interfaceC83974a) {
        packagesHotelResultsFragment.viewModelProvider = interfaceC83974a;
    }

    public static void injectWebCheckoutCookieManager(PackagesHotelResultsFragment packagesHotelResultsFragment, WebCheckoutCookieManager webCheckoutCookieManager) {
        packagesHotelResultsFragment.webCheckoutCookieManager = webCheckoutCookieManager;
    }

    public static void injectWebViewHeaderProvider(PackagesHotelResultsFragment packagesHotelResultsFragment, WebViewHeaderProvider webViewHeaderProvider) {
        packagesHotelResultsFragment.webViewHeaderProvider = webViewHeaderProvider;
    }

    public void injectMembers(PackagesHotelResultsFragment packagesHotelResultsFragment) {
        injectViewModelFactory(packagesHotelResultsFragment, this.viewModelFactoryProvider.get());
        injectViewModelProvider(packagesHotelResultsFragment, this.viewModelProvider);
        injectPackageSharedVM(packagesHotelResultsFragment, this.packageSharedVMProvider.get());
        injectTnLEvaluator(packagesHotelResultsFragment, this.tnLEvaluatorProvider.get());
        injectHotelLauncher(packagesHotelResultsFragment, this.hotelLauncherProvider.get());
        injectRemoteLogger(packagesHotelResultsFragment, this.remoteLoggerProvider.get());
        injectWebCheckoutCookieManager(packagesHotelResultsFragment, this.webCheckoutCookieManagerProvider.get());
        injectHotelResultsViewModel(packagesHotelResultsFragment, this.hotelResultsViewModelProvider.get());
        injectContextInputProvider(packagesHotelResultsFragment, this.contextInputProvider.get());
        injectHotelExposureInputs(packagesHotelResultsFragment, this.hotelExposureInputsProvider.get());
        injectUserStateManager(packagesHotelResultsFragment, this.userStateManagerProvider.get());
        injectEgWebViewLauncher(packagesHotelResultsFragment, this.egWebViewLauncherProvider.get());
        injectRecentActivitiesAnalyticsHandler(packagesHotelResultsFragment, this.recentActivitiesAnalyticsHandlerProvider.get());
        injectSearchFormHelper(packagesHotelResultsFragment, this.searchFormHelperProvider.get());
        injectSearchFormLogHelper(packagesHotelResultsFragment, this.searchFormLogHelperProvider.get());
        injectWebViewHeaderProvider(packagesHotelResultsFragment, this.webViewHeaderProvider.get());
        injectPosProvider(packagesHotelResultsFragment, this.posProvider.get());
        injectNonFatalLogger(packagesHotelResultsFragment, this.nonFatalLoggerProvider.get());
        injectFeatureConfig(packagesHotelResultsFragment, this.featureConfigProvider.get());
        injectHotelEventUtil(packagesHotelResultsFragment, this.hotelEventUtilProvider.get());
        injectEgMapMemoryLogger(packagesHotelResultsFragment, this.egMapMemoryLoggerProvider.get());
        injectAbTestEvaluator(packagesHotelResultsFragment, this.abTestEvaluatorProvider.get());
        injectLogger(packagesHotelResultsFragment, this.loggerProvider.get());
        injectBuildConfigProvider(packagesHotelResultsFragment, this.buildConfigProvider.get());
    }
}
