package com.expedia.cars.detail;

import androidx.view.C4135s0;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.analytics.clickstream.CarsMapAnalyticsTracking;
import com.expedia.cars.domain.CarDetailsUseCase;
import com.expedia.cars.shared.CarSearchResultsSharedViewModel;
import com.expedia.cars.shared.CarsDetailSharedState;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import java.util.Map;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarDetailViewModelImpl_Factory implements InterfaceC86007c<CarDetailViewModelImpl> {
    private final InterfaceC83974a<CarDetailsUseCase> carDetailsUseCaseProvider;
    private final InterfaceC83974a<CarsDetailSharedState> carsDetailSharedStateProvider;
    private final InterfaceC83974a<CarsRepository> carsRepositoryProvider;
    private final InterfaceC83974a<CarsTelemetryLogger> carsTelemetryLoggerProvider;
    private final InterfaceC83974a<CarsMapAnalyticsTracking> clickStreamTrackingProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> extensionsProvider;
    private final InterfaceC83974a<PageUsableData> pageUsableDataProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<C4135s0> savedStateHandleProvider;
    private final InterfaceC83974a<CarSearchResultsSharedViewModel> sharedViewModelProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;
    private final InterfaceC83974a<CarsTracking> trackingProvider;
    private final InterfaceC83974a<TripsViewDataHandler> tripsViewDataHandlerProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;

    public CarDetailViewModelImpl_Factory(InterfaceC83974a<CarsRepository> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a3, InterfaceC83974a<CarDetailsUseCase> interfaceC83974a4, InterfaceC83974a<CarsTracking> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<SignInLauncher> interfaceC83974a7, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a8, InterfaceC83974a<CarsDetailSharedState> interfaceC83974a9, InterfaceC83974a<CarSearchResultsSharedViewModel> interfaceC83974a10, InterfaceC83974a<PageUsableData> interfaceC83974a11, InterfaceC83974a<CarsTelemetryLogger> interfaceC83974a12, InterfaceC83974a<C4135s0> interfaceC83974a13, InterfaceC83974a<PointOfSaleSource> interfaceC83974a14, InterfaceC83974a<TnLEvaluator> interfaceC83974a15, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a16, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a17, InterfaceC83974a<CarsMapAnalyticsTracking> interfaceC83974a18) {
        this.carsRepositoryProvider = interfaceC83974a;
        this.endPointProvider = interfaceC83974a2;
        this.extensionsProvider = interfaceC83974a3;
        this.carDetailsUseCaseProvider = interfaceC83974a4;
        this.trackingProvider = interfaceC83974a5;
        this.stringSourceProvider = interfaceC83974a6;
        this.signInLauncherProvider = interfaceC83974a7;
        this.userLoginStateChangeListenerProvider = interfaceC83974a8;
        this.carsDetailSharedStateProvider = interfaceC83974a9;
        this.sharedViewModelProvider = interfaceC83974a10;
        this.pageUsableDataProvider = interfaceC83974a11;
        this.carsTelemetryLoggerProvider = interfaceC83974a12;
        this.savedStateHandleProvider = interfaceC83974a13;
        this.pointOfSaleProvider = interfaceC83974a14;
        this.tnlEvaluatorProvider = interfaceC83974a15;
        this.tripsViewDataHandlerProvider = interfaceC83974a16;
        this.rumTrackerProvider = interfaceC83974a17;
        this.clickStreamTrackingProvider = interfaceC83974a18;
    }

    public static CarDetailViewModelImpl_Factory create(InterfaceC83974a<CarsRepository> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a3, InterfaceC83974a<CarDetailsUseCase> interfaceC83974a4, InterfaceC83974a<CarsTracking> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<SignInLauncher> interfaceC83974a7, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a8, InterfaceC83974a<CarsDetailSharedState> interfaceC83974a9, InterfaceC83974a<CarSearchResultsSharedViewModel> interfaceC83974a10, InterfaceC83974a<PageUsableData> interfaceC83974a11, InterfaceC83974a<CarsTelemetryLogger> interfaceC83974a12, InterfaceC83974a<C4135s0> interfaceC83974a13, InterfaceC83974a<PointOfSaleSource> interfaceC83974a14, InterfaceC83974a<TnLEvaluator> interfaceC83974a15, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a16, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a17, InterfaceC83974a<CarsMapAnalyticsTracking> interfaceC83974a18) {
        return new CarDetailViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18);
    }

    public static CarDetailViewModelImpl newInstance(CarsRepository carsRepository, EndpointProviderInterface endpointProviderInterface, Map<Component, Map<String, Object>> map, CarDetailsUseCase carDetailsUseCase, CarsTracking carsTracking, StringSource stringSource, SignInLauncher signInLauncher, UserLoginStateChangeListener userLoginStateChangeListener, CarsDetailSharedState carsDetailSharedState, CarSearchResultsSharedViewModel carSearchResultsSharedViewModel, PageUsableData pageUsableData, CarsTelemetryLogger carsTelemetryLogger, C4135s0 c4135s0, PointOfSaleSource pointOfSaleSource, TnLEvaluator tnLEvaluator, TripsViewDataHandler tripsViewDataHandler, InterfaceC72640c0 interfaceC72640c0, CarsMapAnalyticsTracking carsMapAnalyticsTracking) {
        return new CarDetailViewModelImpl(carsRepository, endpointProviderInterface, map, carDetailsUseCase, carsTracking, stringSource, signInLauncher, userLoginStateChangeListener, carsDetailSharedState, carSearchResultsSharedViewModel, pageUsableData, carsTelemetryLogger, c4135s0, pointOfSaleSource, tnLEvaluator, tripsViewDataHandler, interfaceC72640c0, carsMapAnalyticsTracking);
    }

    @Override // xt3.InterfaceC83974a
    public CarDetailViewModelImpl get() {
        return newInstance(this.carsRepositoryProvider.get(), this.endPointProvider.get(), this.extensionsProvider.get(), this.carDetailsUseCaseProvider.get(), this.trackingProvider.get(), this.stringSourceProvider.get(), this.signInLauncherProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.carsDetailSharedStateProvider.get(), this.sharedViewModelProvider.get(), this.pageUsableDataProvider.get(), this.carsTelemetryLoggerProvider.get(), this.savedStateHandleProvider.get(), this.pointOfSaleProvider.get(), this.tnlEvaluatorProvider.get(), this.tripsViewDataHandlerProvider.get(), this.rumTrackerProvider.get(), this.clickStreamTrackingProvider.get());
    }
}
