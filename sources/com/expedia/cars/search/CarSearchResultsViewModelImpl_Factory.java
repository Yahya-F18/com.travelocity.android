package com.expedia.cars.search;

import androidx.view.C4135s0;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.data.search.SalesUnlocked;
import com.expedia.cars.domain.CarBRLDataResultsUseCase;
import com.expedia.cars.domain.CarSearchResultsQueryUseCase;
import com.expedia.cars.map.CarMapSharedViewModel;
import com.expedia.cars.search.calendar.CarsCalendarViewModel;
import com.expedia.cars.search.recentSearch.RecentCarSearchRepository;
import com.expedia.cars.shared.CarSearchResultsSharedViewModel;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import com.expedia.cars.utils.UserInactivityTracker;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.util.SystemTimeSource;
import tj0.InterfaceC72640c0;
import tz2.AbstractC74583o;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarSearchResultsViewModelImpl_Factory implements InterfaceC86007c<CarSearchResultsViewModelImpl> {
    private final InterfaceC83974a<CarBRLDataResultsUseCase> carBRLDataResultsUseCaseProvider;
    private final InterfaceC83974a<CarSearchResultsQueryUseCase> carResultsUseCaseProvider;
    private final InterfaceC83974a<CarMapSharedViewModel> carsMapSharedViewModelProvider;
    private final InterfaceC83974a<CarsTelemetryLogger> carsTelemetryLoggerProvider;
    private final InterfaceC83974a<CarsTracking> carsTrackingProvider;
    private final InterfaceC83974a<CarsCalendarViewModel> dropCalendarViewModelProvider;
    private final InterfaceC83974a<AbstractC74583o> experimentProvider;
    private final InterfaceC83974a<MesoEventCollectorDataSource> mesoEventCollectorDataSourceProvider;
    private final InterfaceC83974a<PageUsableData> pageUsableDataProvider;
    private final InterfaceC83974a<CarsCalendarViewModel> pickupCalendarViewModelProvider;
    private final InterfaceC83974a<RecentCarSearchRepository> recentCarSearchRepositoryProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<SalesUnlocked> salesUnlockedProvider;
    private final InterfaceC83974a<C4135s0> savedStateHandleProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;
    private final InterfaceC83974a<CarSearchResultsSharedViewModel> sharedViewModelProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SystemTimeSource> systemTimeProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TripsNavUtils> tripsNavUtilsProvider;
    private final InterfaceC83974a<TripsViewDataHandler> tripsViewDataHandlerProvider;
    private final InterfaceC83974a<UserInactivityTracker> userInactivityTrackerProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;

    public CarSearchResultsViewModelImpl_Factory(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<CarSearchResultsQueryUseCase> interfaceC83974a2, InterfaceC83974a<CarBRLDataResultsUseCase> interfaceC83974a3, InterfaceC83974a<CarSearchResultsSharedViewModel> interfaceC83974a4, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a5, InterfaceC83974a<SignInLauncher> interfaceC83974a6, InterfaceC83974a<CarsCalendarViewModel> interfaceC83974a7, InterfaceC83974a<CarsCalendarViewModel> interfaceC83974a8, InterfaceC83974a<UserInactivityTracker> interfaceC83974a9, InterfaceC83974a<StringSource> interfaceC83974a10, InterfaceC83974a<CarsTracking> interfaceC83974a11, InterfaceC83974a<TnLEvaluator> interfaceC83974a12, InterfaceC83974a<CarMapSharedViewModel> interfaceC83974a13, InterfaceC83974a<PageUsableData> interfaceC83974a14, InterfaceC83974a<SystemTimeSource> interfaceC83974a15, InterfaceC83974a<CarsTelemetryLogger> interfaceC83974a16, InterfaceC83974a<RecentCarSearchRepository> interfaceC83974a17, InterfaceC83974a<SearchFormHelper> interfaceC83974a18, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a19, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a20, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a21, InterfaceC83974a<TripsNavUtils> interfaceC83974a22, InterfaceC83974a<SalesUnlocked> interfaceC83974a23, InterfaceC83974a<AbstractC74583o> interfaceC83974a24) {
        this.savedStateHandleProvider = interfaceC83974a;
        this.carResultsUseCaseProvider = interfaceC83974a2;
        this.carBRLDataResultsUseCaseProvider = interfaceC83974a3;
        this.sharedViewModelProvider = interfaceC83974a4;
        this.userLoginStateChangeListenerProvider = interfaceC83974a5;
        this.signInLauncherProvider = interfaceC83974a6;
        this.pickupCalendarViewModelProvider = interfaceC83974a7;
        this.dropCalendarViewModelProvider = interfaceC83974a8;
        this.userInactivityTrackerProvider = interfaceC83974a9;
        this.stringSourceProvider = interfaceC83974a10;
        this.carsTrackingProvider = interfaceC83974a11;
        this.tnLEvaluatorProvider = interfaceC83974a12;
        this.carsMapSharedViewModelProvider = interfaceC83974a13;
        this.pageUsableDataProvider = interfaceC83974a14;
        this.systemTimeProvider = interfaceC83974a15;
        this.carsTelemetryLoggerProvider = interfaceC83974a16;
        this.recentCarSearchRepositoryProvider = interfaceC83974a17;
        this.searchFormHelperProvider = interfaceC83974a18;
        this.mesoEventCollectorDataSourceProvider = interfaceC83974a19;
        this.tripsViewDataHandlerProvider = interfaceC83974a20;
        this.rumTrackerProvider = interfaceC83974a21;
        this.tripsNavUtilsProvider = interfaceC83974a22;
        this.salesUnlockedProvider = interfaceC83974a23;
        this.experimentProvider = interfaceC83974a24;
    }

    public static CarSearchResultsViewModelImpl_Factory create(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<CarSearchResultsQueryUseCase> interfaceC83974a2, InterfaceC83974a<CarBRLDataResultsUseCase> interfaceC83974a3, InterfaceC83974a<CarSearchResultsSharedViewModel> interfaceC83974a4, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a5, InterfaceC83974a<SignInLauncher> interfaceC83974a6, InterfaceC83974a<CarsCalendarViewModel> interfaceC83974a7, InterfaceC83974a<CarsCalendarViewModel> interfaceC83974a8, InterfaceC83974a<UserInactivityTracker> interfaceC83974a9, InterfaceC83974a<StringSource> interfaceC83974a10, InterfaceC83974a<CarsTracking> interfaceC83974a11, InterfaceC83974a<TnLEvaluator> interfaceC83974a12, InterfaceC83974a<CarMapSharedViewModel> interfaceC83974a13, InterfaceC83974a<PageUsableData> interfaceC83974a14, InterfaceC83974a<SystemTimeSource> interfaceC83974a15, InterfaceC83974a<CarsTelemetryLogger> interfaceC83974a16, InterfaceC83974a<RecentCarSearchRepository> interfaceC83974a17, InterfaceC83974a<SearchFormHelper> interfaceC83974a18, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a19, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a20, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a21, InterfaceC83974a<TripsNavUtils> interfaceC83974a22, InterfaceC83974a<SalesUnlocked> interfaceC83974a23, InterfaceC83974a<AbstractC74583o> interfaceC83974a24) {
        return new CarSearchResultsViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24);
    }

    public static CarSearchResultsViewModelImpl newInstance(C4135s0 c4135s0, CarSearchResultsQueryUseCase carSearchResultsQueryUseCase, CarBRLDataResultsUseCase carBRLDataResultsUseCase, CarSearchResultsSharedViewModel carSearchResultsSharedViewModel, UserLoginStateChangeListener userLoginStateChangeListener, SignInLauncher signInLauncher, CarsCalendarViewModel carsCalendarViewModel, CarsCalendarViewModel carsCalendarViewModel2, UserInactivityTracker userInactivityTracker, StringSource stringSource, CarsTracking carsTracking, TnLEvaluator tnLEvaluator, CarMapSharedViewModel carMapSharedViewModel, PageUsableData pageUsableData, SystemTimeSource systemTimeSource, CarsTelemetryLogger carsTelemetryLogger, RecentCarSearchRepository recentCarSearchRepository, SearchFormHelper searchFormHelper, MesoEventCollectorDataSource mesoEventCollectorDataSource, TripsViewDataHandler tripsViewDataHandler, InterfaceC72640c0 interfaceC72640c0, TripsNavUtils tripsNavUtils, SalesUnlocked salesUnlocked, AbstractC74583o abstractC74583o) {
        return new CarSearchResultsViewModelImpl(c4135s0, carSearchResultsQueryUseCase, carBRLDataResultsUseCase, carSearchResultsSharedViewModel, userLoginStateChangeListener, signInLauncher, carsCalendarViewModel, carsCalendarViewModel2, userInactivityTracker, stringSource, carsTracking, tnLEvaluator, carMapSharedViewModel, pageUsableData, systemTimeSource, carsTelemetryLogger, recentCarSearchRepository, searchFormHelper, mesoEventCollectorDataSource, tripsViewDataHandler, interfaceC72640c0, tripsNavUtils, salesUnlocked, abstractC74583o);
    }

    @Override // xt3.InterfaceC83974a
    public CarSearchResultsViewModelImpl get() {
        return newInstance(this.savedStateHandleProvider.get(), this.carResultsUseCaseProvider.get(), this.carBRLDataResultsUseCaseProvider.get(), this.sharedViewModelProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.signInLauncherProvider.get(), this.pickupCalendarViewModelProvider.get(), this.dropCalendarViewModelProvider.get(), this.userInactivityTrackerProvider.get(), this.stringSourceProvider.get(), this.carsTrackingProvider.get(), this.tnLEvaluatorProvider.get(), this.carsMapSharedViewModelProvider.get(), this.pageUsableDataProvider.get(), this.systemTimeProvider.get(), this.carsTelemetryLoggerProvider.get(), this.recentCarSearchRepositoryProvider.get(), this.searchFormHelperProvider.get(), this.mesoEventCollectorDataSourceProvider.get(), this.tripsViewDataHandlerProvider.get(), this.rumTrackerProvider.get(), this.tripsNavUtilsProvider.get(), this.salesUnlockedProvider.get(), this.experimentProvider.get());
    }
}
