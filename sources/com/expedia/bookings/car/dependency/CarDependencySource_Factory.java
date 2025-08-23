package com.expedia.bookings.car.dependency;

import android.location.Location;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.LoggingProvider;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.car.tracking.CarTracking;
import com.expedia.bookings.car.utils.CarsIntentProvider;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationActivityLauncher;
import com.expedia.bookings.itin.tripstore.utils.InMemoryItins;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.cars.analytics.CarsOmnitureTracking;
import com.expedia.cars.search.recentSearch.RecentCarSearchRepository;
import com.expedia.cars.search.tracking.FareFinderTracking;
import com.expedia.p148vm.WebViewConfirmationUtils;
import ws3.AbstractC80849q;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarDependencySource_Factory implements InterfaceC86007c<CarDependencySource> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateSourceProvider;
    private final InterfaceC83974a<CalendarTracking> calendarTrackingProvider;
    private final InterfaceC83974a<CarTracking> carTrackingProvider;
    private final InterfaceC83974a<CarsIntentProvider> carsIntentProvider;
    private final InterfaceC83974a<CarsOmnitureTracking> carsOmnitureTrackingProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProviderInterfaceProvider;
    private final InterfaceC83974a<FareFinderTracking> fareFinderTrackingProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> firebaseLoggerProvider;
    private final InterfaceC83974a<IHtmlCompat> htmlToolsProvider;
    private final InterfaceC83974a<InMemoryItins> inMemoryItinsProvider;
    private final InterfaceC83974a<ItinConfirmationActivityLauncher> itinConfirmationActivityLauncherProvider;
    private final InterfaceC83974a<AbstractC80849q<Location>> locationObservableProvider;
    private final InterfaceC83974a<LoggingProvider> loggingProvider;
    private final InterfaceC83974a<INoOpAccountRefresher> noOpAccountRefresherProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<RecentCarSearchRepository> recentCarSearchRepositoryProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<ISuggestionV4Services> suggestionServicesProvider;
    private final InterfaceC83974a<ISuggestionV4Utils> suggestionUtilsProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UDSDatePickerFactory> udsDatePickerFactoryProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<WebCheckoutCookieManager> webCheckoutCookieManagerProvider;
    private final InterfaceC83974a<WebViewConfirmationUtils> webViewConfirmationUtilsProvider;
    private final InterfaceC83974a<WebViewHeaderProvider> webViewHeaderProvider;

    public CarDependencySource_Factory(InterfaceC83974a<CarTracking> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<IUserStateManager> interfaceC83974a3, InterfaceC83974a<INoOpAccountRefresher> interfaceC83974a4, InterfaceC83974a<ABTestEvaluator> interfaceC83974a5, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a6, InterfaceC83974a<LoggingProvider> interfaceC83974a7, InterfaceC83974a<IHtmlCompat> interfaceC83974a8, InterfaceC83974a<StringSource> interfaceC83974a9, InterfaceC83974a<ISuggestionV4Services> interfaceC83974a10, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a11, InterfaceC83974a<AbstractC80849q<Location>> interfaceC83974a12, InterfaceC83974a<IFetchResources> interfaceC83974a13, InterfaceC83974a<DateTimeSource> interfaceC83974a14, InterfaceC83974a<InMemoryItins> interfaceC83974a15, InterfaceC83974a<ItinConfirmationActivityLauncher> interfaceC83974a16, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a17, InterfaceC83974a<WebViewConfirmationUtils> interfaceC83974a18, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a19, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a20, InterfaceC83974a<FeatureSource> interfaceC83974a21, InterfaceC83974a<AppTestingStateSource> interfaceC83974a22, InterfaceC83974a<UDSDatePickerFactory> interfaceC83974a23, InterfaceC83974a<CalendarTracking> interfaceC83974a24, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a25, InterfaceC83974a<CarsIntentProvider> interfaceC83974a26, InterfaceC83974a<RemoteLogger> interfaceC83974a27, InterfaceC83974a<WebCheckoutCookieManager> interfaceC83974a28, InterfaceC83974a<RecentCarSearchRepository> interfaceC83974a29, InterfaceC83974a<CarsOmnitureTracking> interfaceC83974a30, InterfaceC83974a<TnLEvaluator> interfaceC83974a31, InterfaceC83974a<FareFinderTracking> interfaceC83974a32) {
        this.carTrackingProvider = interfaceC83974a;
        this.pointOfSaleProvider = interfaceC83974a2;
        this.userStateManagerProvider = interfaceC83974a3;
        this.noOpAccountRefresherProvider = interfaceC83974a4;
        this.abTestEvaluatorProvider = interfaceC83974a5;
        this.webViewHeaderProvider = interfaceC83974a6;
        this.loggingProvider = interfaceC83974a7;
        this.htmlToolsProvider = interfaceC83974a8;
        this.stringSourceProvider = interfaceC83974a9;
        this.suggestionServicesProvider = interfaceC83974a10;
        this.suggestionUtilsProvider = interfaceC83974a11;
        this.locationObservableProvider = interfaceC83974a12;
        this.fetchResourcesProvider = interfaceC83974a13;
        this.dateTimeSourceProvider = interfaceC83974a14;
        this.inMemoryItinsProvider = interfaceC83974a15;
        this.itinConfirmationActivityLauncherProvider = interfaceC83974a16;
        this.posInfoProvider = interfaceC83974a17;
        this.webViewConfirmationUtilsProvider = interfaceC83974a18;
        this.endpointProviderInterfaceProvider = interfaceC83974a19;
        this.userLoginStateChangeListenerProvider = interfaceC83974a20;
        this.featureSourceProvider = interfaceC83974a21;
        this.appTestingStateSourceProvider = interfaceC83974a22;
        this.udsDatePickerFactoryProvider = interfaceC83974a23;
        this.calendarTrackingProvider = interfaceC83974a24;
        this.firebaseLoggerProvider = interfaceC83974a25;
        this.carsIntentProvider = interfaceC83974a26;
        this.remoteLoggerProvider = interfaceC83974a27;
        this.webCheckoutCookieManagerProvider = interfaceC83974a28;
        this.recentCarSearchRepositoryProvider = interfaceC83974a29;
        this.carsOmnitureTrackingProvider = interfaceC83974a30;
        this.tnLEvaluatorProvider = interfaceC83974a31;
        this.fareFinderTrackingProvider = interfaceC83974a32;
    }

    public static CarDependencySource_Factory create(InterfaceC83974a<CarTracking> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<IUserStateManager> interfaceC83974a3, InterfaceC83974a<INoOpAccountRefresher> interfaceC83974a4, InterfaceC83974a<ABTestEvaluator> interfaceC83974a5, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a6, InterfaceC83974a<LoggingProvider> interfaceC83974a7, InterfaceC83974a<IHtmlCompat> interfaceC83974a8, InterfaceC83974a<StringSource> interfaceC83974a9, InterfaceC83974a<ISuggestionV4Services> interfaceC83974a10, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a11, InterfaceC83974a<AbstractC80849q<Location>> interfaceC83974a12, InterfaceC83974a<IFetchResources> interfaceC83974a13, InterfaceC83974a<DateTimeSource> interfaceC83974a14, InterfaceC83974a<InMemoryItins> interfaceC83974a15, InterfaceC83974a<ItinConfirmationActivityLauncher> interfaceC83974a16, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a17, InterfaceC83974a<WebViewConfirmationUtils> interfaceC83974a18, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a19, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a20, InterfaceC83974a<FeatureSource> interfaceC83974a21, InterfaceC83974a<AppTestingStateSource> interfaceC83974a22, InterfaceC83974a<UDSDatePickerFactory> interfaceC83974a23, InterfaceC83974a<CalendarTracking> interfaceC83974a24, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a25, InterfaceC83974a<CarsIntentProvider> interfaceC83974a26, InterfaceC83974a<RemoteLogger> interfaceC83974a27, InterfaceC83974a<WebCheckoutCookieManager> interfaceC83974a28, InterfaceC83974a<RecentCarSearchRepository> interfaceC83974a29, InterfaceC83974a<CarsOmnitureTracking> interfaceC83974a30, InterfaceC83974a<TnLEvaluator> interfaceC83974a31, InterfaceC83974a<FareFinderTracking> interfaceC83974a32) {
        return new CarDependencySource_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29, interfaceC83974a30, interfaceC83974a31, interfaceC83974a32);
    }

    public static CarDependencySource newInstance(CarTracking carTracking, PointOfSaleSource pointOfSaleSource, IUserStateManager iUserStateManager, INoOpAccountRefresher iNoOpAccountRefresher, ABTestEvaluator aBTestEvaluator, WebViewHeaderProvider webViewHeaderProvider, LoggingProvider loggingProvider, IHtmlCompat iHtmlCompat, StringSource stringSource, ISuggestionV4Services iSuggestionV4Services, ISuggestionV4Utils iSuggestionV4Utils, AbstractC80849q<Location> abstractC80849q, IFetchResources iFetchResources, DateTimeSource dateTimeSource, InMemoryItins inMemoryItins, ItinConfirmationActivityLauncher itinConfirmationActivityLauncher, IPOSInfoProvider iPOSInfoProvider, WebViewConfirmationUtils webViewConfirmationUtils, EndpointProviderInterface endpointProviderInterface, UserLoginStateChangeListener userLoginStateChangeListener, FeatureSource featureSource, AppTestingStateSource appTestingStateSource, UDSDatePickerFactory uDSDatePickerFactory, CalendarTracking calendarTracking, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger, CarsIntentProvider carsIntentProvider, RemoteLogger remoteLogger, WebCheckoutCookieManager webCheckoutCookieManager, RecentCarSearchRepository recentCarSearchRepository, CarsOmnitureTracking carsOmnitureTracking, TnLEvaluator tnLEvaluator, FareFinderTracking fareFinderTracking) {
        return new CarDependencySource(carTracking, pointOfSaleSource, iUserStateManager, iNoOpAccountRefresher, aBTestEvaluator, webViewHeaderProvider, loggingProvider, iHtmlCompat, stringSource, iSuggestionV4Services, iSuggestionV4Utils, abstractC80849q, iFetchResources, dateTimeSource, inMemoryItins, itinConfirmationActivityLauncher, iPOSInfoProvider, webViewConfirmationUtils, endpointProviderInterface, userLoginStateChangeListener, featureSource, appTestingStateSource, uDSDatePickerFactory, calendarTracking, firebaseCrashlyticsLogger, carsIntentProvider, remoteLogger, webCheckoutCookieManager, recentCarSearchRepository, carsOmnitureTracking, tnLEvaluator, fareFinderTracking);
    }

    @Override // xt3.InterfaceC83974a
    public CarDependencySource get() {
        return newInstance(this.carTrackingProvider.get(), this.pointOfSaleProvider.get(), this.userStateManagerProvider.get(), this.noOpAccountRefresherProvider.get(), this.abTestEvaluatorProvider.get(), this.webViewHeaderProvider.get(), this.loggingProvider.get(), this.htmlToolsProvider.get(), this.stringSourceProvider.get(), this.suggestionServicesProvider.get(), this.suggestionUtilsProvider.get(), this.locationObservableProvider.get(), this.fetchResourcesProvider.get(), this.dateTimeSourceProvider.get(), this.inMemoryItinsProvider.get(), this.itinConfirmationActivityLauncherProvider.get(), this.posInfoProvider.get(), this.webViewConfirmationUtilsProvider.get(), this.endpointProviderInterfaceProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.featureSourceProvider.get(), this.appTestingStateSourceProvider.get(), this.udsDatePickerFactoryProvider.get(), this.calendarTrackingProvider.get(), this.firebaseLoggerProvider.get(), this.carsIntentProvider.get(), this.remoteLoggerProvider.get(), this.webCheckoutCookieManagerProvider.get(), this.recentCarSearchRepositoryProvider.get(), this.carsOmnitureTrackingProvider.get(), this.tnLEvaluatorProvider.get(), this.fareFinderTrackingProvider.get());
    }
}
