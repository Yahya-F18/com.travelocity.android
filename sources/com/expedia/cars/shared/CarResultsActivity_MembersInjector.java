package com.expedia.cars.shared;

import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.data.search.SalesUnlocked;
import com.expedia.cars.map.NavigateToMaps;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import com.expedia.cars.utils.UserInactivityTracker;
import com.expedia.cars.webView.NativeCarsWebRouter;
import mr3.InterfaceC53109a;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;
import yr3.C86006b;

/* loaded from: classes5.dex */
public final class CarResultsActivity_MembersInjector implements InterfaceC53110b<CarResultsActivity> {
    private final InterfaceC83974a<CarSuggestionAdapterViewModel> carSuggestionAdapterViewModelProvider;
    private final InterfaceC83974a<CarsTelemetryLogger> carsLoggerProvider;
    private final InterfaceC83974a<NavigateToMaps> mapRouterProvider;
    private final InterfaceC83974a<TripsNavigationEventProducer> navEventProducerProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleProvider;
    private final InterfaceC83974a<SalesUnlocked> salesUnlockedProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UserInactivityTracker> userInactivityTrackerProvider;
    private final InterfaceC83974a<NativeCarsWebRouter> webViewRouterProvider;

    public CarResultsActivity_MembersInjector(InterfaceC83974a<UserInactivityTracker> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<CarSuggestionAdapterViewModel> interfaceC83974a3, InterfaceC83974a<NativeCarsWebRouter> interfaceC83974a4, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a5, InterfaceC83974a<SalesUnlocked> interfaceC83974a6, InterfaceC83974a<CarsTelemetryLogger> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<NavigateToMaps> interfaceC83974a9) {
        this.userInactivityTrackerProvider = interfaceC83974a;
        this.pointOfSaleProvider = interfaceC83974a2;
        this.carSuggestionAdapterViewModelProvider = interfaceC83974a3;
        this.webViewRouterProvider = interfaceC83974a4;
        this.navEventProducerProvider = interfaceC83974a5;
        this.salesUnlockedProvider = interfaceC83974a6;
        this.carsLoggerProvider = interfaceC83974a7;
        this.tnLEvaluatorProvider = interfaceC83974a8;
        this.mapRouterProvider = interfaceC83974a9;
    }

    public static InterfaceC53110b<CarResultsActivity> create(InterfaceC83974a<UserInactivityTracker> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<CarSuggestionAdapterViewModel> interfaceC83974a3, InterfaceC83974a<NativeCarsWebRouter> interfaceC83974a4, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a5, InterfaceC83974a<SalesUnlocked> interfaceC83974a6, InterfaceC83974a<CarsTelemetryLogger> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<NavigateToMaps> interfaceC83974a9) {
        return new CarResultsActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static void injectCarSuggestionAdapterViewModel(CarResultsActivity carResultsActivity, InterfaceC53109a<CarSuggestionAdapterViewModel> interfaceC53109a) {
        carResultsActivity.carSuggestionAdapterViewModel = interfaceC53109a;
    }

    public static void injectCarsLogger(CarResultsActivity carResultsActivity, CarsTelemetryLogger carsTelemetryLogger) {
        carResultsActivity.carsLogger = carsTelemetryLogger;
    }

    public static void injectMapRouter(CarResultsActivity carResultsActivity, InterfaceC53109a<NavigateToMaps> interfaceC53109a) {
        carResultsActivity.mapRouter = interfaceC53109a;
    }

    public static void injectNavEventProducer(CarResultsActivity carResultsActivity, TripsNavigationEventProducer tripsNavigationEventProducer) {
        carResultsActivity.navEventProducer = tripsNavigationEventProducer;
    }

    public static void injectPointOfSale(CarResultsActivity carResultsActivity, PointOfSaleSource pointOfSaleSource) {
        carResultsActivity.pointOfSale = pointOfSaleSource;
    }

    public static void injectSalesUnlocked(CarResultsActivity carResultsActivity, SalesUnlocked salesUnlocked) {
        carResultsActivity.salesUnlocked = salesUnlocked;
    }

    public static void injectTnLEvaluator(CarResultsActivity carResultsActivity, TnLEvaluator tnLEvaluator) {
        carResultsActivity.tnLEvaluator = tnLEvaluator;
    }

    public static void injectUserInactivityTracker(CarResultsActivity carResultsActivity, UserInactivityTracker userInactivityTracker) {
        carResultsActivity.userInactivityTracker = userInactivityTracker;
    }

    public static void injectWebViewRouter(CarResultsActivity carResultsActivity, InterfaceC53109a<NativeCarsWebRouter> interfaceC53109a) {
        carResultsActivity.webViewRouter = interfaceC53109a;
    }

    public void injectMembers(CarResultsActivity carResultsActivity) {
        injectUserInactivityTracker(carResultsActivity, this.userInactivityTrackerProvider.get());
        injectPointOfSale(carResultsActivity, this.pointOfSaleProvider.get());
        injectCarSuggestionAdapterViewModel(carResultsActivity, C86006b.m270108a(this.carSuggestionAdapterViewModelProvider));
        injectWebViewRouter(carResultsActivity, C86006b.m270108a(this.webViewRouterProvider));
        injectNavEventProducer(carResultsActivity, this.navEventProducerProvider.get());
        injectSalesUnlocked(carResultsActivity, this.salesUnlockedProvider.get());
        injectCarsLogger(carResultsActivity, this.carsLoggerProvider.get());
        injectTnLEvaluator(carResultsActivity, this.tnLEvaluatorProvider.get());
        injectMapRouter(carResultsActivity, C86006b.m270108a(this.mapRouterProvider));
    }
}
