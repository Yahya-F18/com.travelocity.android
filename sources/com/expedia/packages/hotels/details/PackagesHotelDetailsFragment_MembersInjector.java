package com.expedia.packages.hotels.details;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.infosite.HotelDetailPresenterViewModel;
import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel;
import com.expedia.hotels.infosite.details.duetSurvey.ToolbarDuetSurveyImpl;
import com.expedia.hotels.infosite.details.map.BaseHotelMapViewModel;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.packages.shared.PackagesSharedViewModel;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class PackagesHotelDetailsFragment_MembersInjector implements InterfaceC53110b<PackagesHotelDetailsFragment> {
    private final InterfaceC83974a<BaseHotelDetailViewModel> baseHotelDetailViewModelProvider;
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<EGMapMemoryLogger> egMapMemoryLoggerProvider;
    private final InterfaceC83974a<HotelDetailPresenterViewModel> hotelDetailPresenterViewModelProvider;
    private final InterfaceC83974a<HotelLauncher> hotelLauncherProvider;
    private final InterfaceC83974a<BaseHotelMapViewModel> hotelMapViewModelProvider;
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> loggerProvider;
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> packageSharedVMProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<QualtricsSurvey> qualtricsProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<ToolbarDuetSurveyImpl> toolbarDuetSurveyImplProvider;
    private final InterfaceC83974a<TripsViewDataHandler> tripsViewDataHandlerProvider;
    private final InterfaceC83974a<UserState> userStateProvider;
    private final InterfaceC83974a<ViewModelFactory> viewModelFactoryProvider;
    private final InterfaceC83974a<PackageHotelDetailsFragmentViewModel> viewModelProvider;

    public PackagesHotelDetailsFragment_MembersInjector(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<PackageHotelDetailsFragmentViewModel> interfaceC83974a2, InterfaceC83974a<NonFatalLogger> interfaceC83974a3, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<HotelDetailPresenterViewModel> interfaceC83974a6, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a7, InterfaceC83974a<BrandNameSource> interfaceC83974a8, InterfaceC83974a<ToolbarDuetSurveyImpl> interfaceC83974a9, InterfaceC83974a<HotelLauncher> interfaceC83974a10, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a11, InterfaceC83974a<QualtricsSurvey> interfaceC83974a12, InterfaceC83974a<UserState> interfaceC83974a13, InterfaceC83974a<BaseHotelDetailViewModel> interfaceC83974a14, InterfaceC83974a<BaseHotelMapViewModel> interfaceC83974a15, InterfaceC83974a<HotelTracking> interfaceC83974a16, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a17, InterfaceC83974a<EGMapMemoryLogger> interfaceC83974a18, InterfaceC83974a<BuildConfigProvider> interfaceC83974a19) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.viewModelProvider = interfaceC83974a2;
        this.nonFatalLoggerProvider = interfaceC83974a3;
        this.packageSharedVMProvider = interfaceC83974a4;
        this.tnLEvaluatorProvider = interfaceC83974a5;
        this.hotelDetailPresenterViewModelProvider = interfaceC83974a6;
        this.productFlavourFeatureConfigProvider = interfaceC83974a7;
        this.brandNameSourceProvider = interfaceC83974a8;
        this.toolbarDuetSurveyImplProvider = interfaceC83974a9;
        this.hotelLauncherProvider = interfaceC83974a10;
        this.tripsViewDataHandlerProvider = interfaceC83974a11;
        this.qualtricsProvider = interfaceC83974a12;
        this.userStateProvider = interfaceC83974a13;
        this.baseHotelDetailViewModelProvider = interfaceC83974a14;
        this.hotelMapViewModelProvider = interfaceC83974a15;
        this.hotelTrackingProvider = interfaceC83974a16;
        this.loggerProvider = interfaceC83974a17;
        this.egMapMemoryLoggerProvider = interfaceC83974a18;
        this.buildConfigProvider = interfaceC83974a19;
    }

    public static InterfaceC53110b<PackagesHotelDetailsFragment> create(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<PackageHotelDetailsFragmentViewModel> interfaceC83974a2, InterfaceC83974a<NonFatalLogger> interfaceC83974a3, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<HotelDetailPresenterViewModel> interfaceC83974a6, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a7, InterfaceC83974a<BrandNameSource> interfaceC83974a8, InterfaceC83974a<ToolbarDuetSurveyImpl> interfaceC83974a9, InterfaceC83974a<HotelLauncher> interfaceC83974a10, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a11, InterfaceC83974a<QualtricsSurvey> interfaceC83974a12, InterfaceC83974a<UserState> interfaceC83974a13, InterfaceC83974a<BaseHotelDetailViewModel> interfaceC83974a14, InterfaceC83974a<BaseHotelMapViewModel> interfaceC83974a15, InterfaceC83974a<HotelTracking> interfaceC83974a16, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a17, InterfaceC83974a<EGMapMemoryLogger> interfaceC83974a18, InterfaceC83974a<BuildConfigProvider> interfaceC83974a19) {
        return new PackagesHotelDetailsFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19);
    }

    public static void injectBaseHotelDetailViewModel(PackagesHotelDetailsFragment packagesHotelDetailsFragment, BaseHotelDetailViewModel baseHotelDetailViewModel) {
        packagesHotelDetailsFragment.baseHotelDetailViewModel = baseHotelDetailViewModel;
    }

    public static void injectBrandNameSource(PackagesHotelDetailsFragment packagesHotelDetailsFragment, BrandNameSource brandNameSource) {
        packagesHotelDetailsFragment.brandNameSource = brandNameSource;
    }

    public static void injectBuildConfigProvider(PackagesHotelDetailsFragment packagesHotelDetailsFragment, BuildConfigProvider buildConfigProvider) {
        packagesHotelDetailsFragment.buildConfigProvider = buildConfigProvider;
    }

    public static void injectEgMapMemoryLogger(PackagesHotelDetailsFragment packagesHotelDetailsFragment, EGMapMemoryLogger eGMapMemoryLogger) {
        packagesHotelDetailsFragment.egMapMemoryLogger = eGMapMemoryLogger;
    }

    public static void injectHotelDetailPresenterViewModel(PackagesHotelDetailsFragment packagesHotelDetailsFragment, HotelDetailPresenterViewModel hotelDetailPresenterViewModel) {
        packagesHotelDetailsFragment.hotelDetailPresenterViewModel = hotelDetailPresenterViewModel;
    }

    public static void injectHotelLauncher(PackagesHotelDetailsFragment packagesHotelDetailsFragment, HotelLauncher hotelLauncher) {
        packagesHotelDetailsFragment.hotelLauncher = hotelLauncher;
    }

    public static void injectHotelMapViewModel(PackagesHotelDetailsFragment packagesHotelDetailsFragment, BaseHotelMapViewModel baseHotelMapViewModel) {
        packagesHotelDetailsFragment.hotelMapViewModel = baseHotelMapViewModel;
    }

    public static void injectHotelTracking(PackagesHotelDetailsFragment packagesHotelDetailsFragment, HotelTracking hotelTracking) {
        packagesHotelDetailsFragment.hotelTracking = hotelTracking;
    }

    public static void injectLogger(PackagesHotelDetailsFragment packagesHotelDetailsFragment, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        packagesHotelDetailsFragment.logger = firebaseCrashlyticsLogger;
    }

    public static void injectNonFatalLogger(PackagesHotelDetailsFragment packagesHotelDetailsFragment, NonFatalLogger nonFatalLogger) {
        packagesHotelDetailsFragment.nonFatalLogger = nonFatalLogger;
    }

    public static void injectPackageSharedVM(PackagesHotelDetailsFragment packagesHotelDetailsFragment, PackagesSharedViewModel packagesSharedViewModel) {
        packagesHotelDetailsFragment.packageSharedVM = packagesSharedViewModel;
    }

    public static void injectProductFlavourFeatureConfig(PackagesHotelDetailsFragment packagesHotelDetailsFragment, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        packagesHotelDetailsFragment.productFlavourFeatureConfig = productFlavourFeatureConfig;
    }

    public static void injectQualtrics(PackagesHotelDetailsFragment packagesHotelDetailsFragment, QualtricsSurvey qualtricsSurvey) {
        packagesHotelDetailsFragment.qualtrics = qualtricsSurvey;
    }

    public static void injectTnLEvaluator(PackagesHotelDetailsFragment packagesHotelDetailsFragment, TnLEvaluator tnLEvaluator) {
        packagesHotelDetailsFragment.tnLEvaluator = tnLEvaluator;
    }

    public static void injectToolbarDuetSurveyImpl(PackagesHotelDetailsFragment packagesHotelDetailsFragment, ToolbarDuetSurveyImpl toolbarDuetSurveyImpl) {
        packagesHotelDetailsFragment.toolbarDuetSurveyImpl = toolbarDuetSurveyImpl;
    }

    public static void injectTripsViewDataHandler(PackagesHotelDetailsFragment packagesHotelDetailsFragment, TripsViewDataHandler tripsViewDataHandler) {
        packagesHotelDetailsFragment.tripsViewDataHandler = tripsViewDataHandler;
    }

    public static void injectUserState(PackagesHotelDetailsFragment packagesHotelDetailsFragment, UserState userState) {
        packagesHotelDetailsFragment.userState = userState;
    }

    public static void injectViewModelFactory(PackagesHotelDetailsFragment packagesHotelDetailsFragment, ViewModelFactory viewModelFactory) {
        packagesHotelDetailsFragment.viewModelFactory = viewModelFactory;
    }

    public static void injectViewModelProvider(PackagesHotelDetailsFragment packagesHotelDetailsFragment, InterfaceC83974a<PackageHotelDetailsFragmentViewModel> interfaceC83974a) {
        packagesHotelDetailsFragment.viewModelProvider = interfaceC83974a;
    }

    public void injectMembers(PackagesHotelDetailsFragment packagesHotelDetailsFragment) {
        injectViewModelFactory(packagesHotelDetailsFragment, this.viewModelFactoryProvider.get());
        injectViewModelProvider(packagesHotelDetailsFragment, this.viewModelProvider);
        injectNonFatalLogger(packagesHotelDetailsFragment, this.nonFatalLoggerProvider.get());
        injectPackageSharedVM(packagesHotelDetailsFragment, this.packageSharedVMProvider.get());
        injectTnLEvaluator(packagesHotelDetailsFragment, this.tnLEvaluatorProvider.get());
        injectHotelDetailPresenterViewModel(packagesHotelDetailsFragment, this.hotelDetailPresenterViewModelProvider.get());
        injectProductFlavourFeatureConfig(packagesHotelDetailsFragment, this.productFlavourFeatureConfigProvider.get());
        injectBrandNameSource(packagesHotelDetailsFragment, this.brandNameSourceProvider.get());
        injectToolbarDuetSurveyImpl(packagesHotelDetailsFragment, this.toolbarDuetSurveyImplProvider.get());
        injectHotelLauncher(packagesHotelDetailsFragment, this.hotelLauncherProvider.get());
        injectTripsViewDataHandler(packagesHotelDetailsFragment, this.tripsViewDataHandlerProvider.get());
        injectQualtrics(packagesHotelDetailsFragment, this.qualtricsProvider.get());
        injectUserState(packagesHotelDetailsFragment, this.userStateProvider.get());
        injectBaseHotelDetailViewModel(packagesHotelDetailsFragment, this.baseHotelDetailViewModelProvider.get());
        injectHotelMapViewModel(packagesHotelDetailsFragment, this.hotelMapViewModelProvider.get());
        injectHotelTracking(packagesHotelDetailsFragment, this.hotelTrackingProvider.get());
        injectLogger(packagesHotelDetailsFragment, this.loggerProvider.get());
        injectEgMapMemoryLogger(packagesHotelDetailsFragment, this.egMapMemoryLoggerProvider.get());
        injectBuildConfigProvider(packagesHotelDetailsFragment, this.buildConfigProvider.get());
    }
}
