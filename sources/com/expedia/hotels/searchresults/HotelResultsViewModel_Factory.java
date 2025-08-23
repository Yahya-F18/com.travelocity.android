package com.expedia.hotels.searchresults;

import com.expedia.analytics.legacy.LegacyUISPrimeProvider;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.android.design.component.datepicker.CustomDateTitleProvider;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingAllowedProvider;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.search.thematicsearch.IHotelThematicSearchCriteriaHandler;
import com.expedia.hotels.searchresults.helpers.HSRShareHelper;
import com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour;
import com.expedia.hotels.searchresults.helpers.SearchTrackingHelper;
import com.expedia.hotels.searchresults.performance.LodgingSRPKeyComponents;
import com.expedia.hotels.tracking.HotelErrorTracking;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.hotels.utils.HotelEventsUtil;
import com.expedia.hotels.utils.HotelSearchManager;
import com.expedia.hotels.utils.IHotelFavoritesCache;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import com.expedia.search.utils.SearchFormParamsManager;
import java.util.Map;
import kotlin.coroutines.CoroutineContext;
import tj0.InterfaceC72640c0;
import tz2.InterfaceC74584p;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelResultsViewModel_Factory implements InterfaceC86007c<HotelResultsViewModel> {
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateSourceProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<CalendarRules> calendarRulesProvider;
    private final InterfaceC83974a<CalendarTracking> calendarTrackingProvider;
    private final InterfaceC83974a<CustomDateTitleProvider> customDateTitleProvider;
    private final InterfaceC83974a<DeviceTypeProvider> deviceTypeProvider;
    private final InterfaceC83974a<CoroutineContext> dispatcherProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<HotelErrorTracking> errorTrackingProvider;
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> extensionsProvider;
    private final InterfaceC83974a<IHotelFavoritesCache> favoritesCacheProvider;
    private final InterfaceC83974a<NewGrowthViewModel> growthViewModelProvider;
    private final InterfaceC83974a<HotelEventsUtil> hotelEventUtilProvider;
    private final InterfaceC83974a<HotelLauncher> hotelLauncherProvider;
    private final InterfaceC83974a<HotelSearchManager> hotelSearchManagerProvider;
    private final InterfaceC83974a<IHotelThematicSearchCriteriaHandler> hotelThematicSearchCriteriaHandlerProvider;
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;
    private final InterfaceC83974a<InterfaceC74584p> httpClientProvider;
    private final InterfaceC83974a<LocaleProvider> localeProvider;
    private final InterfaceC83974a<HSRMapTrackingHelper> mapTrackingHelperProvider;
    private final InterfaceC83974a<MesoEventCollectorDataSource> mesoEventCollectorDataSourceProvider;
    private final InterfaceC83974a<PrivacyTrackingAllowedProvider> privacyTrackingAllowedProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<QualtricsSurvey> qualtricsProvider;
    private final InterfaceC83974a<HotelResultsFunctionalityBehaviour> resultsBehaviorHelperProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;
    private final InterfaceC83974a<SearchFormLogHelper> searchFormLogHelperProvider;
    private final InterfaceC83974a<SearchFormParamsManager> searchFormParamsManagerProvider;
    private final InterfaceC83974a<SearchTrackingHelper> searchTrackingHelperProvider;
    private final InterfaceC83974a<HSRShareHelper> shareHelperProvider;
    private final InterfaceC83974a<LodgingSRPKeyComponents> srpKeyComponentsProvider;
    private final InterfaceC83974a<StepIndicatorResponseAdapter> stepIndicatorAdapterProvider;
    private final InterfaceC83974a<StepIndicatorRepository> stepIndicatorRepositoryProvider;
    private final InterfaceC83974a<StepIndicatorTracking> stepIndicatorTrackingProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TripsNavUtils> tripsNavUtilsProvider;
    private final InterfaceC83974a<TripsNavigationEventProducer> tripsNavigationEventProducerProvider;
    private final InterfaceC83974a<TripsViewDataHandler> tripsViewDataHandlerProvider;
    private final InterfaceC83974a<UDSDatePickerFactory> udsDatePickerFactoryProvider;
    private final InterfaceC83974a<LegacyUISPrimeProvider> uisPrimeProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<UserState> userStateProvider;
    private final InterfaceC83974a<WebViewConfirmationUtilsSource> webViewConfirmationUtilsProvider;

    public HotelResultsViewModel_Factory(InterfaceC83974a<HotelSearchManager> interfaceC83974a, InterfaceC83974a<WebViewConfirmationUtilsSource> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<AppTestingStateSource> interfaceC83974a4, InterfaceC83974a<HotelErrorTracking> interfaceC83974a5, InterfaceC83974a<CalendarRules> interfaceC83974a6, InterfaceC83974a<StringSource> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<StepIndicatorRepository> interfaceC83974a9, InterfaceC83974a<StepIndicatorResponseAdapter> interfaceC83974a10, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a11, InterfaceC83974a<IHotelFavoritesCache> interfaceC83974a12, InterfaceC83974a<HotelTracking> interfaceC83974a13, InterfaceC83974a<SearchTrackingHelper> interfaceC83974a14, InterfaceC83974a<HSRMapTrackingHelper> interfaceC83974a15, InterfaceC83974a<InterfaceC74584p> interfaceC83974a16, InterfaceC83974a<HotelResultsFunctionalityBehaviour> interfaceC83974a17, InterfaceC83974a<HotelLauncher> interfaceC83974a18, InterfaceC83974a<PrivacyTrackingAllowedProvider> interfaceC83974a19, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a20, InterfaceC83974a<ExtensionProvider> interfaceC83974a21, InterfaceC83974a<TripsNavUtils> interfaceC83974a22, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a23, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a24, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a25, InterfaceC83974a<StepIndicatorTracking> interfaceC83974a26, InterfaceC83974a<SearchFormHelper> interfaceC83974a27, InterfaceC83974a<SearchFormParamsManager> interfaceC83974a28, InterfaceC83974a<SearchFormLogHelper> interfaceC83974a29, InterfaceC83974a<NewGrowthViewModel> interfaceC83974a30, InterfaceC83974a<HSRShareHelper> interfaceC83974a31, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a32, InterfaceC83974a<LodgingSRPKeyComponents> interfaceC83974a33, InterfaceC83974a<LegacyUISPrimeProvider> interfaceC83974a34, InterfaceC83974a<DeviceTypeProvider> interfaceC83974a35, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a36, InterfaceC83974a<IHotelThematicSearchCriteriaHandler> interfaceC83974a37, InterfaceC83974a<LocaleProvider> interfaceC83974a38, InterfaceC83974a<QualtricsSurvey> interfaceC83974a39, InterfaceC83974a<BuildConfigProvider> interfaceC83974a40, InterfaceC83974a<UserState> interfaceC83974a41, InterfaceC83974a<UDSDatePickerFactory> interfaceC83974a42, InterfaceC83974a<CalendarTracking> interfaceC83974a43, InterfaceC83974a<CustomDateTitleProvider> interfaceC83974a44, InterfaceC83974a<CoroutineContext> interfaceC83974a45, InterfaceC83974a<AnalyticsLogger> interfaceC83974a46, InterfaceC83974a<HotelEventsUtil> interfaceC83974a47) {
        this.hotelSearchManagerProvider = interfaceC83974a;
        this.webViewConfirmationUtilsProvider = interfaceC83974a2;
        this.endPointProvider = interfaceC83974a3;
        this.appTestingStateSourceProvider = interfaceC83974a4;
        this.errorTrackingProvider = interfaceC83974a5;
        this.calendarRulesProvider = interfaceC83974a6;
        this.stringSourceProvider = interfaceC83974a7;
        this.tnLEvaluatorProvider = interfaceC83974a8;
        this.stepIndicatorRepositoryProvider = interfaceC83974a9;
        this.stepIndicatorAdapterProvider = interfaceC83974a10;
        this.userLoginStateChangeListenerProvider = interfaceC83974a11;
        this.favoritesCacheProvider = interfaceC83974a12;
        this.hotelTrackingProvider = interfaceC83974a13;
        this.searchTrackingHelperProvider = interfaceC83974a14;
        this.mapTrackingHelperProvider = interfaceC83974a15;
        this.httpClientProvider = interfaceC83974a16;
        this.resultsBehaviorHelperProvider = interfaceC83974a17;
        this.hotelLauncherProvider = interfaceC83974a18;
        this.privacyTrackingAllowedProvider = interfaceC83974a19;
        this.extensionsProvider = interfaceC83974a20;
        this.extensionProvider = interfaceC83974a21;
        this.tripsNavUtilsProvider = interfaceC83974a22;
        this.tripsNavigationEventProducerProvider = interfaceC83974a23;
        this.tripsViewDataHandlerProvider = interfaceC83974a24;
        this.productFlavourFeatureConfigProvider = interfaceC83974a25;
        this.stepIndicatorTrackingProvider = interfaceC83974a26;
        this.searchFormHelperProvider = interfaceC83974a27;
        this.searchFormParamsManagerProvider = interfaceC83974a28;
        this.searchFormLogHelperProvider = interfaceC83974a29;
        this.growthViewModelProvider = interfaceC83974a30;
        this.shareHelperProvider = interfaceC83974a31;
        this.rumTrackerProvider = interfaceC83974a32;
        this.srpKeyComponentsProvider = interfaceC83974a33;
        this.uisPrimeProvider = interfaceC83974a34;
        this.deviceTypeProvider = interfaceC83974a35;
        this.mesoEventCollectorDataSourceProvider = interfaceC83974a36;
        this.hotelThematicSearchCriteriaHandlerProvider = interfaceC83974a37;
        this.localeProvider = interfaceC83974a38;
        this.qualtricsProvider = interfaceC83974a39;
        this.buildConfigProvider = interfaceC83974a40;
        this.userStateProvider = interfaceC83974a41;
        this.udsDatePickerFactoryProvider = interfaceC83974a42;
        this.calendarTrackingProvider = interfaceC83974a43;
        this.customDateTitleProvider = interfaceC83974a44;
        this.dispatcherProvider = interfaceC83974a45;
        this.analyticsLoggerProvider = interfaceC83974a46;
        this.hotelEventUtilProvider = interfaceC83974a47;
    }

    public static HotelResultsViewModel_Factory create(InterfaceC83974a<HotelSearchManager> interfaceC83974a, InterfaceC83974a<WebViewConfirmationUtilsSource> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<AppTestingStateSource> interfaceC83974a4, InterfaceC83974a<HotelErrorTracking> interfaceC83974a5, InterfaceC83974a<CalendarRules> interfaceC83974a6, InterfaceC83974a<StringSource> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<StepIndicatorRepository> interfaceC83974a9, InterfaceC83974a<StepIndicatorResponseAdapter> interfaceC83974a10, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a11, InterfaceC83974a<IHotelFavoritesCache> interfaceC83974a12, InterfaceC83974a<HotelTracking> interfaceC83974a13, InterfaceC83974a<SearchTrackingHelper> interfaceC83974a14, InterfaceC83974a<HSRMapTrackingHelper> interfaceC83974a15, InterfaceC83974a<InterfaceC74584p> interfaceC83974a16, InterfaceC83974a<HotelResultsFunctionalityBehaviour> interfaceC83974a17, InterfaceC83974a<HotelLauncher> interfaceC83974a18, InterfaceC83974a<PrivacyTrackingAllowedProvider> interfaceC83974a19, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a20, InterfaceC83974a<ExtensionProvider> interfaceC83974a21, InterfaceC83974a<TripsNavUtils> interfaceC83974a22, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a23, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a24, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a25, InterfaceC83974a<StepIndicatorTracking> interfaceC83974a26, InterfaceC83974a<SearchFormHelper> interfaceC83974a27, InterfaceC83974a<SearchFormParamsManager> interfaceC83974a28, InterfaceC83974a<SearchFormLogHelper> interfaceC83974a29, InterfaceC83974a<NewGrowthViewModel> interfaceC83974a30, InterfaceC83974a<HSRShareHelper> interfaceC83974a31, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a32, InterfaceC83974a<LodgingSRPKeyComponents> interfaceC83974a33, InterfaceC83974a<LegacyUISPrimeProvider> interfaceC83974a34, InterfaceC83974a<DeviceTypeProvider> interfaceC83974a35, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a36, InterfaceC83974a<IHotelThematicSearchCriteriaHandler> interfaceC83974a37, InterfaceC83974a<LocaleProvider> interfaceC83974a38, InterfaceC83974a<QualtricsSurvey> interfaceC83974a39, InterfaceC83974a<BuildConfigProvider> interfaceC83974a40, InterfaceC83974a<UserState> interfaceC83974a41, InterfaceC83974a<UDSDatePickerFactory> interfaceC83974a42, InterfaceC83974a<CalendarTracking> interfaceC83974a43, InterfaceC83974a<CustomDateTitleProvider> interfaceC83974a44, InterfaceC83974a<CoroutineContext> interfaceC83974a45, InterfaceC83974a<AnalyticsLogger> interfaceC83974a46, InterfaceC83974a<HotelEventsUtil> interfaceC83974a47) {
        return new HotelResultsViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29, interfaceC83974a30, interfaceC83974a31, interfaceC83974a32, interfaceC83974a33, interfaceC83974a34, interfaceC83974a35, interfaceC83974a36, interfaceC83974a37, interfaceC83974a38, interfaceC83974a39, interfaceC83974a40, interfaceC83974a41, interfaceC83974a42, interfaceC83974a43, interfaceC83974a44, interfaceC83974a45, interfaceC83974a46, interfaceC83974a47);
    }

    public static HotelResultsViewModel newInstance(HotelSearchManager hotelSearchManager, WebViewConfirmationUtilsSource webViewConfirmationUtilsSource, EndpointProviderInterface endpointProviderInterface, AppTestingStateSource appTestingStateSource, HotelErrorTracking hotelErrorTracking, CalendarRules calendarRules, StringSource stringSource, TnLEvaluator tnLEvaluator, StepIndicatorRepository stepIndicatorRepository, StepIndicatorResponseAdapter stepIndicatorResponseAdapter, UserLoginStateChangeListener userLoginStateChangeListener, IHotelFavoritesCache iHotelFavoritesCache, HotelTracking hotelTracking, SearchTrackingHelper searchTrackingHelper, HSRMapTrackingHelper hSRMapTrackingHelper, InterfaceC74584p interfaceC74584p, HotelResultsFunctionalityBehaviour hotelResultsFunctionalityBehaviour, HotelLauncher hotelLauncher, PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider, Map<Component, Map<String, Object>> map, ExtensionProvider extensionProvider, TripsNavUtils tripsNavUtils, TripsNavigationEventProducer tripsNavigationEventProducer, TripsViewDataHandler tripsViewDataHandler, ProductFlavourFeatureConfig productFlavourFeatureConfig, StepIndicatorTracking stepIndicatorTracking, SearchFormHelper searchFormHelper, SearchFormParamsManager searchFormParamsManager, SearchFormLogHelper searchFormLogHelper, NewGrowthViewModel newGrowthViewModel, HSRShareHelper hSRShareHelper, InterfaceC72640c0 interfaceC72640c0, LodgingSRPKeyComponents lodgingSRPKeyComponents, LegacyUISPrimeProvider legacyUISPrimeProvider, DeviceTypeProvider deviceTypeProvider, MesoEventCollectorDataSource mesoEventCollectorDataSource, IHotelThematicSearchCriteriaHandler iHotelThematicSearchCriteriaHandler, LocaleProvider localeProvider, QualtricsSurvey qualtricsSurvey, BuildConfigProvider buildConfigProvider, UserState userState, UDSDatePickerFactory uDSDatePickerFactory, CalendarTracking calendarTracking, CustomDateTitleProvider customDateTitleProvider, CoroutineContext coroutineContext) {
        return new HotelResultsViewModel(hotelSearchManager, webViewConfirmationUtilsSource, endpointProviderInterface, appTestingStateSource, hotelErrorTracking, calendarRules, stringSource, tnLEvaluator, stepIndicatorRepository, stepIndicatorResponseAdapter, userLoginStateChangeListener, iHotelFavoritesCache, hotelTracking, searchTrackingHelper, hSRMapTrackingHelper, interfaceC74584p, hotelResultsFunctionalityBehaviour, hotelLauncher, privacyTrackingAllowedProvider, map, extensionProvider, tripsNavUtils, tripsNavigationEventProducer, tripsViewDataHandler, productFlavourFeatureConfig, stepIndicatorTracking, searchFormHelper, searchFormParamsManager, searchFormLogHelper, newGrowthViewModel, hSRShareHelper, interfaceC72640c0, lodgingSRPKeyComponents, legacyUISPrimeProvider, deviceTypeProvider, mesoEventCollectorDataSource, iHotelThematicSearchCriteriaHandler, localeProvider, qualtricsSurvey, buildConfigProvider, userState, uDSDatePickerFactory, calendarTracking, customDateTitleProvider, coroutineContext);
    }

    @Override // xt3.InterfaceC83974a
    public HotelResultsViewModel get() {
        HotelResultsViewModel hotelResultsViewModelNewInstance = newInstance(this.hotelSearchManagerProvider.get(), this.webViewConfirmationUtilsProvider.get(), this.endPointProvider.get(), this.appTestingStateSourceProvider.get(), this.errorTrackingProvider.get(), this.calendarRulesProvider.get(), this.stringSourceProvider.get(), this.tnLEvaluatorProvider.get(), this.stepIndicatorRepositoryProvider.get(), this.stepIndicatorAdapterProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.favoritesCacheProvider.get(), this.hotelTrackingProvider.get(), this.searchTrackingHelperProvider.get(), this.mapTrackingHelperProvider.get(), this.httpClientProvider.get(), this.resultsBehaviorHelperProvider.get(), this.hotelLauncherProvider.get(), this.privacyTrackingAllowedProvider.get(), this.extensionsProvider.get(), this.extensionProvider.get(), this.tripsNavUtilsProvider.get(), this.tripsNavigationEventProducerProvider.get(), this.tripsViewDataHandlerProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.stepIndicatorTrackingProvider.get(), this.searchFormHelperProvider.get(), this.searchFormParamsManagerProvider.get(), this.searchFormLogHelperProvider.get(), this.growthViewModelProvider.get(), this.shareHelperProvider.get(), this.rumTrackerProvider.get(), this.srpKeyComponentsProvider.get(), this.uisPrimeProvider.get(), this.deviceTypeProvider.get(), this.mesoEventCollectorDataSourceProvider.get(), this.hotelThematicSearchCriteriaHandlerProvider.get(), this.localeProvider.get(), this.qualtricsProvider.get(), this.buildConfigProvider.get(), this.userStateProvider.get(), this.udsDatePickerFactoryProvider.get(), this.calendarTrackingProvider.get(), this.customDateTitleProvider.get(), this.dispatcherProvider.get());
        HotelResultsViewModel_MembersInjector.injectAnalyticsLogger(hotelResultsViewModelNewInstance, this.analyticsLoggerProvider.get());
        HotelResultsViewModel_MembersInjector.injectHotelEventUtil(hotelResultsViewModelNewInstance, this.hotelEventUtilProvider.get());
        return hotelResultsViewModelNewInstance;
    }
}
