package com.expedia.packages.cars.results.viewmodel;

import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.data.search.SalesUnlocked;
import com.expedia.cars.domain.CarSearchResultsQueryUseCase;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import com.expedia.packages.cars.results.helpers.PackagesCarResultsHelper;
import com.expedia.packages.cars.sortAndFilter.PackagesCarsSortAndFilterSharedUIViewModel;
import com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductRepository;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepository;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.util.SystemTimeSource;
import java.util.Map;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesCarResultsViewModelImpl_Factory implements InterfaceC86007c<PackagesCarResultsViewModelImpl> {
    private final InterfaceC83974a<CarSearchResultsQueryUseCase> carResultsUseCaseProvider;
    private final InterfaceC83974a<PackagesCarsSortAndFilterSharedUIViewModel> carsSortAndFilterVMProvider;
    private final InterfaceC83974a<CarsTelemetryLogger> carsTelemetryLoggerProvider;
    private final InterfaceC83974a<CarsTracking> carsTrackingProvider;
    private final InterfaceC83974a<MishopUIChangeSelectedProductRepository> changeSelectedProductRepositoryProvider;
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> extensionsProvider;
    private final InterfaceC83974a<PackagesNavigationSource> navigationSourceProvider;
    private final InterfaceC83974a<PackagesCarResultsHelper> packagesCarResultsHelperProvider;
    private final InterfaceC83974a<PageUsableData> pageUsableDataProvider;
    private final InterfaceC83974a<PackagesPrepareCheckoutRepository> prepareCheckoutRepositoryProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<SalesUnlocked> salesUnlockedProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> sharedViewModelProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<StepIndicatorResponseAdapter> stepIndicatorAdapterProvider;
    private final InterfaceC83974a<StepIndicatorRepository> stepIndicatorRepositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SystemTimeSource> systemTimeProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;

    public PackagesCarResultsViewModelImpl_Factory(InterfaceC83974a<CarSearchResultsQueryUseCase> interfaceC83974a, InterfaceC83974a<MishopUIChangeSelectedProductRepository> interfaceC83974a2, InterfaceC83974a<PackagesPrepareCheckoutRepository> interfaceC83974a3, InterfaceC83974a<StepIndicatorResponseAdapter> interfaceC83974a4, InterfaceC83974a<StepIndicatorRepository> interfaceC83974a5, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a6, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a7, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a8, InterfaceC83974a<ExtensionProvider> interfaceC83974a9, InterfaceC83974a<PackagesCarResultsHelper> interfaceC83974a10, InterfaceC83974a<PackagesCarsSortAndFilterSharedUIViewModel> interfaceC83974a11, InterfaceC83974a<TnLEvaluator> interfaceC83974a12, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a13, InterfaceC83974a<SalesUnlocked> interfaceC83974a14, InterfaceC83974a<SignInLauncher> interfaceC83974a15, InterfaceC83974a<SystemTimeSource> interfaceC83974a16, InterfaceC83974a<CarsTelemetryLogger> interfaceC83974a17, InterfaceC83974a<PageUsableData> interfaceC83974a18, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a19, InterfaceC83974a<CarsTracking> interfaceC83974a20, InterfaceC83974a<StringSource> interfaceC83974a21) {
        this.carResultsUseCaseProvider = interfaceC83974a;
        this.changeSelectedProductRepositoryProvider = interfaceC83974a2;
        this.prepareCheckoutRepositoryProvider = interfaceC83974a3;
        this.stepIndicatorAdapterProvider = interfaceC83974a4;
        this.stepIndicatorRepositoryProvider = interfaceC83974a5;
        this.navigationSourceProvider = interfaceC83974a6;
        this.userLoginStateChangeListenerProvider = interfaceC83974a7;
        this.extensionsProvider = interfaceC83974a8;
        this.extensionProvider = interfaceC83974a9;
        this.packagesCarResultsHelperProvider = interfaceC83974a10;
        this.carsSortAndFilterVMProvider = interfaceC83974a11;
        this.tnLEvaluatorProvider = interfaceC83974a12;
        this.sharedViewModelProvider = interfaceC83974a13;
        this.salesUnlockedProvider = interfaceC83974a14;
        this.signInLauncherProvider = interfaceC83974a15;
        this.systemTimeProvider = interfaceC83974a16;
        this.carsTelemetryLoggerProvider = interfaceC83974a17;
        this.pageUsableDataProvider = interfaceC83974a18;
        this.rumTrackerProvider = interfaceC83974a19;
        this.carsTrackingProvider = interfaceC83974a20;
        this.stringSourceProvider = interfaceC83974a21;
    }

    public static PackagesCarResultsViewModelImpl_Factory create(InterfaceC83974a<CarSearchResultsQueryUseCase> interfaceC83974a, InterfaceC83974a<MishopUIChangeSelectedProductRepository> interfaceC83974a2, InterfaceC83974a<PackagesPrepareCheckoutRepository> interfaceC83974a3, InterfaceC83974a<StepIndicatorResponseAdapter> interfaceC83974a4, InterfaceC83974a<StepIndicatorRepository> interfaceC83974a5, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a6, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a7, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a8, InterfaceC83974a<ExtensionProvider> interfaceC83974a9, InterfaceC83974a<PackagesCarResultsHelper> interfaceC83974a10, InterfaceC83974a<PackagesCarsSortAndFilterSharedUIViewModel> interfaceC83974a11, InterfaceC83974a<TnLEvaluator> interfaceC83974a12, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a13, InterfaceC83974a<SalesUnlocked> interfaceC83974a14, InterfaceC83974a<SignInLauncher> interfaceC83974a15, InterfaceC83974a<SystemTimeSource> interfaceC83974a16, InterfaceC83974a<CarsTelemetryLogger> interfaceC83974a17, InterfaceC83974a<PageUsableData> interfaceC83974a18, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a19, InterfaceC83974a<CarsTracking> interfaceC83974a20, InterfaceC83974a<StringSource> interfaceC83974a21) {
        return new PackagesCarResultsViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21);
    }

    public static PackagesCarResultsViewModelImpl newInstance(CarSearchResultsQueryUseCase carSearchResultsQueryUseCase, MishopUIChangeSelectedProductRepository mishopUIChangeSelectedProductRepository, PackagesPrepareCheckoutRepository packagesPrepareCheckoutRepository, StepIndicatorResponseAdapter stepIndicatorResponseAdapter, StepIndicatorRepository stepIndicatorRepository, PackagesNavigationSource packagesNavigationSource, UserLoginStateChangeListener userLoginStateChangeListener, Map<Component, Map<String, Object>> map, ExtensionProvider extensionProvider, PackagesCarResultsHelper packagesCarResultsHelper, PackagesCarsSortAndFilterSharedUIViewModel packagesCarsSortAndFilterSharedUIViewModel, TnLEvaluator tnLEvaluator, PackagesSharedViewModel packagesSharedViewModel, SalesUnlocked salesUnlocked, SignInLauncher signInLauncher, SystemTimeSource systemTimeSource, CarsTelemetryLogger carsTelemetryLogger, PageUsableData pageUsableData, InterfaceC72640c0 interfaceC72640c0, CarsTracking carsTracking, StringSource stringSource) {
        return new PackagesCarResultsViewModelImpl(carSearchResultsQueryUseCase, mishopUIChangeSelectedProductRepository, packagesPrepareCheckoutRepository, stepIndicatorResponseAdapter, stepIndicatorRepository, packagesNavigationSource, userLoginStateChangeListener, map, extensionProvider, packagesCarResultsHelper, packagesCarsSortAndFilterSharedUIViewModel, tnLEvaluator, packagesSharedViewModel, salesUnlocked, signInLauncher, systemTimeSource, carsTelemetryLogger, pageUsableData, interfaceC72640c0, carsTracking, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesCarResultsViewModelImpl get() {
        return newInstance(this.carResultsUseCaseProvider.get(), this.changeSelectedProductRepositoryProvider.get(), this.prepareCheckoutRepositoryProvider.get(), this.stepIndicatorAdapterProvider.get(), this.stepIndicatorRepositoryProvider.get(), this.navigationSourceProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.extensionsProvider.get(), this.extensionProvider.get(), this.packagesCarResultsHelperProvider.get(), this.carsSortAndFilterVMProvider.get(), this.tnLEvaluatorProvider.get(), this.sharedViewModelProvider.get(), this.salesUnlockedProvider.get(), this.signInLauncherProvider.get(), this.systemTimeProvider.get(), this.carsTelemetryLoggerProvider.get(), this.pageUsableDataProvider.get(), this.rumTrackerProvider.get(), this.carsTrackingProvider.get(), this.stringSourceProvider.get());
    }
}
