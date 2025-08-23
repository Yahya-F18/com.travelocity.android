package com.expedia.packages.udp;

import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.AccessibilityState;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.pricepresentation.PackagePricePresentationFactory;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.network.ancillary.domain.FlightsAncillaryBaggageUseCase;
import com.expedia.flights.network.ancillary.domain.FlightsAncillarySeatMapUseCase;
import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler;
import com.expedia.flights.results.sponsoredContent.tracking.InterstitialAdTracking;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.packages.checkout.tracking.PackagesPrepareCheckoutTracking;
import com.expedia.packages.common.displayController.PackagesToastDisplayController;
import com.expedia.packages.data.PrepareCheckoutData;
import com.expedia.packages.network.analytics.MergeMultiItemAnalyticsRepo;
import com.expedia.packages.network.details.PackagesDetailRepository;
import com.expedia.packages.network.save.TripSaveItemRepository;
import com.expedia.packages.psr.common.interceptors.PackagesUISPrimeMergeTraceIdInterceptor;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import com.expedia.packages.psr.network.addProduct.PackagesAddProductRepository;
import com.expedia.packages.psr.network.removeProduct.PackagesRemoveProductRepository;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductRepository;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import com.expedia.packages.udp.data.BottomPriceSummaryData;
import com.expedia.packages.udp.performance.PackagesUDPKeyComponents;
import com.expedia.packages.udp.sponsoredcontent.PackagesUDPSponsoredContentMapper;
import com.expedia.packages.udp.tracking.PackagesUDPTracking;
import com.expedia.packages.udp.tracking.PackagesUDPTrackingV2;
import com.expedia.packages.udp.tracking.PackagesUdpPageLoadTracking;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import md0.NotificationOptionalContextInput;
import p415lq.FlightsPlacard;
import tj0.InterfaceC72640c0;
import vt3.C78331a;
import vt3.C78332b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPFragmentViewModelImpl_Factory implements InterfaceC86007c<PackagesUDPFragmentViewModelImpl> {
    private final InterfaceC83974a<AccessibilityProvider> accessibilityProvider;
    private final InterfaceC83974a<AccessibilityState> accessibilityStateProvider;
    private final InterfaceC83974a<PackagesAddProductRepository> addProductRepositoryProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> bexApiContextInputProvider;
    private final InterfaceC83974a<C78332b<BottomPriceSummaryData>> bottomPriceSummarySubjectProvider;
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<CalendarRules> calendarRulesProvider;
    private final InterfaceC83974a<C78332b<Boolean>> changeFareLoaderSubjectProvider;
    private final InterfaceC83974a<C78332b<MultiItemSessionInfo>> changeHotelSubjectProvider;
    private final InterfaceC83974a<C78332b<EGResult<PrepareCheckoutData>>> communicateCheckoutStateSubjectProvider;
    private final InterfaceC83974a<C78332b<CustomerNotificationsData>> customerNotificationsDataSubjectProvider;
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> extensionsProvider;
    private final InterfaceC83974a<FlightsAncillaryBaggageUseCase> flightsAncillaryBaggageUseCaseProvider;
    private final InterfaceC83974a<FlightsAncillarySeatMapUseCase> flightsAncillarySeatMapUseCaseProvider;
    private final InterfaceC83974a<FlightsAncillaryDataHandler> flightsBaggageDataHandlerProvider;
    private final InterfaceC83974a<FlightsAncillaryDataHandler> flightsSeatDataHandlerProvider;
    private final InterfaceC83974a<C78332b<FlightsPlacard>> freeCancellationCardSubjectProvider;
    private final InterfaceC83974a<InfoSiteWidgetManager> infoSiteWidgetManagerProvider;
    private final InterfaceC83974a<InterstitialAdTracking> interstitialAdTrackingProvider;
    private final InterfaceC83974a<MergeMultiItemAnalyticsRepo> mergeMultiItemAnalyticsRepoProvider;
    private final InterfaceC83974a<MesoEventCollectorDataSource> mesoEventCollectorDataSourceProvider;
    private final InterfaceC83974a<C78332b<List<FlightsPlacard>>> messagingCardResponseSubjectProvider;
    private final InterfaceC83974a<PackagesNavigationSource> navigationSourceProvider;
    private final InterfaceC83974a<NewGrowthViewModel> newGrowthViewModelProvider;
    private final InterfaceC83974a<C78331a<NotificationOptionalContextInput>> notificationOptionalContextSubjectProvider;
    private final InterfaceC83974a<NotificationSpinnerService> notificationSpinnerServiceProvider;
    private final InterfaceC83974a<PackagesUDPTracking> packageUDPTrackingProvider;
    private final InterfaceC83974a<PackagesUDPTrackingV2> packageUDPTrackingV2Provider;
    private final InterfaceC83974a<PackagesDetailRepository> packagesDetailRepositoryProvider;
    private final InterfaceC83974a<PackagesErrorDetails> packagesErrorDetailsProvider;
    private final InterfaceC83974a<PackagesUISPrimeMergeTraceIdInterceptor> packagesMergeTraceIdInterceptorProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> packagesSharedViewModelProvider;
    private final InterfaceC83974a<PackagesToastDisplayController> packagesToastDisplayControllerProvider;
    private final InterfaceC83974a<PackagesUDPKeyComponents> packagesUDPKeyComponentsProvider;
    private final InterfaceC83974a<PackagesUDPSponsoredContentMapper> packagesUDPSponsoredContentMapperProvider;
    private final InterfaceC83974a<PackagesPrepareCheckoutTracking> prepareCheckoutTrackingProvider;
    private final InterfaceC83974a<PackagePricePresentationFactory> pricePresentationFactoryProvider;
    private final InterfaceC83974a<PSRTelemetryLogger> psrTelemetryLoggerProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<PackagesRemoveProductRepository> removeProductRepositoryProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<C78332b<Pair<String, String>>> splitTicketMessagingCardDataSubjectProvider;
    private final InterfaceC83974a<StepIndicatorResponseAdapter> stepIndicatorAdapterProvider;
    private final InterfaceC83974a<StepIndicatorRepository> stepIndicatorRepositoryProvider;
    private final InterfaceC83974a<StepIndicatorTracking> stepIndicatorTrackingProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TripSaveItemRepository> tripSaveItemRepositoryProvider;
    private final InterfaceC83974a<TripsViewDataHandler> tripsViewDataHandlerProvider;
    private final InterfaceC83974a<PackagesUdpPageLoadTracking> udpPageLoadTrackingProvider;
    private final InterfaceC83974a<PSRMishopUIUpdateProductRepository> updateProductRepositoryProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;

    public PackagesUDPFragmentViewModelImpl_Factory(InterfaceC83974a<PackagesDetailRepository> interfaceC83974a, InterfaceC83974a<TripSaveItemRepository> interfaceC83974a2, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a3, InterfaceC83974a<AccessibilityState> interfaceC83974a4, InterfaceC83974a<AccessibilityProvider> interfaceC83974a5, InterfaceC83974a<InfoSiteWidgetManager> interfaceC83974a6, InterfaceC83974a<PSRMishopUIUpdateProductRepository> interfaceC83974a7, InterfaceC83974a<PackagesAddProductRepository> interfaceC83974a8, InterfaceC83974a<PackagesRemoveProductRepository> interfaceC83974a9, InterfaceC83974a<StepIndicatorResponseAdapter> interfaceC83974a10, InterfaceC83974a<StepIndicatorRepository> interfaceC83974a11, InterfaceC83974a<C78332b<MultiItemSessionInfo>> interfaceC83974a12, InterfaceC83974a<C78332b<CustomerNotificationsData>> interfaceC83974a13, InterfaceC83974a<NotificationSpinnerService> interfaceC83974a14, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a15, InterfaceC83974a<C78332b<BottomPriceSummaryData>> interfaceC83974a16, InterfaceC83974a<StringSource> interfaceC83974a17, InterfaceC83974a<BrandNameSource> interfaceC83974a18, InterfaceC83974a<C78332b<EGResult<PrepareCheckoutData>>> interfaceC83974a19, InterfaceC83974a<C78332b<FlightsPlacard>> interfaceC83974a20, InterfaceC83974a<C78332b<Pair<String, String>>> interfaceC83974a21, InterfaceC83974a<C78332b<List<FlightsPlacard>>> interfaceC83974a22, InterfaceC83974a<C78332b<Boolean>> interfaceC83974a23, InterfaceC83974a<CalendarRules> interfaceC83974a24, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a25, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a26, InterfaceC83974a<PackagePricePresentationFactory> interfaceC83974a27, InterfaceC83974a<PackagesPrepareCheckoutTracking> interfaceC83974a28, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a29, InterfaceC83974a<ExtensionProvider> interfaceC83974a30, InterfaceC83974a<PackagesErrorDetails> interfaceC83974a31, InterfaceC83974a<PackagesUdpPageLoadTracking> interfaceC83974a32, InterfaceC83974a<StepIndicatorTracking> interfaceC83974a33, InterfaceC83974a<TnLEvaluator> interfaceC83974a34, InterfaceC83974a<NewGrowthViewModel> interfaceC83974a35, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a36, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a37, InterfaceC83974a<PackagesUDPTrackingV2> interfaceC83974a38, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a39, InterfaceC83974a<FlightsAncillaryDataHandler> interfaceC83974a40, InterfaceC83974a<FlightsAncillaryDataHandler> interfaceC83974a41, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a42, InterfaceC83974a<FlightsAncillarySeatMapUseCase> interfaceC83974a43, InterfaceC83974a<FlightsAncillaryBaggageUseCase> interfaceC83974a44, InterfaceC83974a<PackagesUDPSponsoredContentMapper> interfaceC83974a45, InterfaceC83974a<InterstitialAdTracking> interfaceC83974a46, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a47, InterfaceC83974a<RemoteLogger> interfaceC83974a48, InterfaceC83974a<PackagesToastDisplayController> interfaceC83974a49, InterfaceC83974a<MergeMultiItemAnalyticsRepo> interfaceC83974a50, InterfaceC83974a<PackagesUISPrimeMergeTraceIdInterceptor> interfaceC83974a51, InterfaceC83974a<PSRTelemetryLogger> interfaceC83974a52, InterfaceC83974a<PackagesUDPKeyComponents> interfaceC83974a53) {
        this.packagesDetailRepositoryProvider = interfaceC83974a;
        this.tripSaveItemRepositoryProvider = interfaceC83974a2;
        this.packagesSharedViewModelProvider = interfaceC83974a3;
        this.accessibilityStateProvider = interfaceC83974a4;
        this.accessibilityProvider = interfaceC83974a5;
        this.infoSiteWidgetManagerProvider = interfaceC83974a6;
        this.updateProductRepositoryProvider = interfaceC83974a7;
        this.addProductRepositoryProvider = interfaceC83974a8;
        this.removeProductRepositoryProvider = interfaceC83974a9;
        this.stepIndicatorAdapterProvider = interfaceC83974a10;
        this.stepIndicatorRepositoryProvider = interfaceC83974a11;
        this.changeHotelSubjectProvider = interfaceC83974a12;
        this.customerNotificationsDataSubjectProvider = interfaceC83974a13;
        this.notificationSpinnerServiceProvider = interfaceC83974a14;
        this.notificationOptionalContextSubjectProvider = interfaceC83974a15;
        this.bottomPriceSummarySubjectProvider = interfaceC83974a16;
        this.stringSourceProvider = interfaceC83974a17;
        this.brandNameSourceProvider = interfaceC83974a18;
        this.communicateCheckoutStateSubjectProvider = interfaceC83974a19;
        this.freeCancellationCardSubjectProvider = interfaceC83974a20;
        this.splitTicketMessagingCardDataSubjectProvider = interfaceC83974a21;
        this.messagingCardResponseSubjectProvider = interfaceC83974a22;
        this.changeFareLoaderSubjectProvider = interfaceC83974a23;
        this.calendarRulesProvider = interfaceC83974a24;
        this.userLoginStateChangeListenerProvider = interfaceC83974a25;
        this.navigationSourceProvider = interfaceC83974a26;
        this.pricePresentationFactoryProvider = interfaceC83974a27;
        this.prepareCheckoutTrackingProvider = interfaceC83974a28;
        this.extensionsProvider = interfaceC83974a29;
        this.extensionProvider = interfaceC83974a30;
        this.packagesErrorDetailsProvider = interfaceC83974a31;
        this.udpPageLoadTrackingProvider = interfaceC83974a32;
        this.stepIndicatorTrackingProvider = interfaceC83974a33;
        this.tnLEvaluatorProvider = interfaceC83974a34;
        this.newGrowthViewModelProvider = interfaceC83974a35;
        this.tripsViewDataHandlerProvider = interfaceC83974a36;
        this.packageUDPTrackingProvider = interfaceC83974a37;
        this.packageUDPTrackingV2Provider = interfaceC83974a38;
        this.rumTrackerProvider = interfaceC83974a39;
        this.flightsSeatDataHandlerProvider = interfaceC83974a40;
        this.flightsBaggageDataHandlerProvider = interfaceC83974a41;
        this.bexApiContextInputProvider = interfaceC83974a42;
        this.flightsAncillarySeatMapUseCaseProvider = interfaceC83974a43;
        this.flightsAncillaryBaggageUseCaseProvider = interfaceC83974a44;
        this.packagesUDPSponsoredContentMapperProvider = interfaceC83974a45;
        this.interstitialAdTrackingProvider = interfaceC83974a46;
        this.mesoEventCollectorDataSourceProvider = interfaceC83974a47;
        this.remoteLoggerProvider = interfaceC83974a48;
        this.packagesToastDisplayControllerProvider = interfaceC83974a49;
        this.mergeMultiItemAnalyticsRepoProvider = interfaceC83974a50;
        this.packagesMergeTraceIdInterceptorProvider = interfaceC83974a51;
        this.psrTelemetryLoggerProvider = interfaceC83974a52;
        this.packagesUDPKeyComponentsProvider = interfaceC83974a53;
    }

    public static PackagesUDPFragmentViewModelImpl_Factory create(InterfaceC83974a<PackagesDetailRepository> interfaceC83974a, InterfaceC83974a<TripSaveItemRepository> interfaceC83974a2, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a3, InterfaceC83974a<AccessibilityState> interfaceC83974a4, InterfaceC83974a<AccessibilityProvider> interfaceC83974a5, InterfaceC83974a<InfoSiteWidgetManager> interfaceC83974a6, InterfaceC83974a<PSRMishopUIUpdateProductRepository> interfaceC83974a7, InterfaceC83974a<PackagesAddProductRepository> interfaceC83974a8, InterfaceC83974a<PackagesRemoveProductRepository> interfaceC83974a9, InterfaceC83974a<StepIndicatorResponseAdapter> interfaceC83974a10, InterfaceC83974a<StepIndicatorRepository> interfaceC83974a11, InterfaceC83974a<C78332b<MultiItemSessionInfo>> interfaceC83974a12, InterfaceC83974a<C78332b<CustomerNotificationsData>> interfaceC83974a13, InterfaceC83974a<NotificationSpinnerService> interfaceC83974a14, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a15, InterfaceC83974a<C78332b<BottomPriceSummaryData>> interfaceC83974a16, InterfaceC83974a<StringSource> interfaceC83974a17, InterfaceC83974a<BrandNameSource> interfaceC83974a18, InterfaceC83974a<C78332b<EGResult<PrepareCheckoutData>>> interfaceC83974a19, InterfaceC83974a<C78332b<FlightsPlacard>> interfaceC83974a20, InterfaceC83974a<C78332b<Pair<String, String>>> interfaceC83974a21, InterfaceC83974a<C78332b<List<FlightsPlacard>>> interfaceC83974a22, InterfaceC83974a<C78332b<Boolean>> interfaceC83974a23, InterfaceC83974a<CalendarRules> interfaceC83974a24, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a25, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a26, InterfaceC83974a<PackagePricePresentationFactory> interfaceC83974a27, InterfaceC83974a<PackagesPrepareCheckoutTracking> interfaceC83974a28, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a29, InterfaceC83974a<ExtensionProvider> interfaceC83974a30, InterfaceC83974a<PackagesErrorDetails> interfaceC83974a31, InterfaceC83974a<PackagesUdpPageLoadTracking> interfaceC83974a32, InterfaceC83974a<StepIndicatorTracking> interfaceC83974a33, InterfaceC83974a<TnLEvaluator> interfaceC83974a34, InterfaceC83974a<NewGrowthViewModel> interfaceC83974a35, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a36, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a37, InterfaceC83974a<PackagesUDPTrackingV2> interfaceC83974a38, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a39, InterfaceC83974a<FlightsAncillaryDataHandler> interfaceC83974a40, InterfaceC83974a<FlightsAncillaryDataHandler> interfaceC83974a41, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a42, InterfaceC83974a<FlightsAncillarySeatMapUseCase> interfaceC83974a43, InterfaceC83974a<FlightsAncillaryBaggageUseCase> interfaceC83974a44, InterfaceC83974a<PackagesUDPSponsoredContentMapper> interfaceC83974a45, InterfaceC83974a<InterstitialAdTracking> interfaceC83974a46, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a47, InterfaceC83974a<RemoteLogger> interfaceC83974a48, InterfaceC83974a<PackagesToastDisplayController> interfaceC83974a49, InterfaceC83974a<MergeMultiItemAnalyticsRepo> interfaceC83974a50, InterfaceC83974a<PackagesUISPrimeMergeTraceIdInterceptor> interfaceC83974a51, InterfaceC83974a<PSRTelemetryLogger> interfaceC83974a52, InterfaceC83974a<PackagesUDPKeyComponents> interfaceC83974a53) {
        return new PackagesUDPFragmentViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29, interfaceC83974a30, interfaceC83974a31, interfaceC83974a32, interfaceC83974a33, interfaceC83974a34, interfaceC83974a35, interfaceC83974a36, interfaceC83974a37, interfaceC83974a38, interfaceC83974a39, interfaceC83974a40, interfaceC83974a41, interfaceC83974a42, interfaceC83974a43, interfaceC83974a44, interfaceC83974a45, interfaceC83974a46, interfaceC83974a47, interfaceC83974a48, interfaceC83974a49, interfaceC83974a50, interfaceC83974a51, interfaceC83974a52, interfaceC83974a53);
    }

    public static PackagesUDPFragmentViewModelImpl newInstance(PackagesDetailRepository packagesDetailRepository, TripSaveItemRepository tripSaveItemRepository, PackagesSharedViewModel packagesSharedViewModel, AccessibilityState accessibilityState, AccessibilityProvider accessibilityProvider, InfoSiteWidgetManager infoSiteWidgetManager, PSRMishopUIUpdateProductRepository pSRMishopUIUpdateProductRepository, PackagesAddProductRepository packagesAddProductRepository, PackagesRemoveProductRepository packagesRemoveProductRepository, StepIndicatorResponseAdapter stepIndicatorResponseAdapter, StepIndicatorRepository stepIndicatorRepository, C78332b<MultiItemSessionInfo> c78332b, C78332b<CustomerNotificationsData> c78332b2, NotificationSpinnerService notificationSpinnerService, C78331a<NotificationOptionalContextInput> c78331a, C78332b<BottomPriceSummaryData> c78332b3, StringSource stringSource, BrandNameSource brandNameSource, C78332b<EGResult<PrepareCheckoutData>> c78332b4, C78332b<FlightsPlacard> c78332b5, C78332b<Pair<String, String>> c78332b6, C78332b<List<FlightsPlacard>> c78332b7, C78332b<Boolean> c78332b8, CalendarRules calendarRules, UserLoginStateChangeListener userLoginStateChangeListener, PackagesNavigationSource packagesNavigationSource, PackagePricePresentationFactory packagePricePresentationFactory, PackagesPrepareCheckoutTracking packagesPrepareCheckoutTracking, Map<Component, Map<String, Object>> map, ExtensionProvider extensionProvider, PackagesErrorDetails packagesErrorDetails, PackagesUdpPageLoadTracking packagesUdpPageLoadTracking, StepIndicatorTracking stepIndicatorTracking, TnLEvaluator tnLEvaluator, NewGrowthViewModel newGrowthViewModel, TripsViewDataHandler tripsViewDataHandler, PackagesUDPTracking packagesUDPTracking, PackagesUDPTrackingV2 packagesUDPTrackingV2, InterfaceC72640c0 interfaceC72640c0, FlightsAncillaryDataHandler flightsAncillaryDataHandler, FlightsAncillaryDataHandler flightsAncillaryDataHandler2, BexApiContextInputProvider bexApiContextInputProvider, FlightsAncillarySeatMapUseCase flightsAncillarySeatMapUseCase, FlightsAncillaryBaggageUseCase flightsAncillaryBaggageUseCase, PackagesUDPSponsoredContentMapper packagesUDPSponsoredContentMapper, InterstitialAdTracking interstitialAdTracking, MesoEventCollectorDataSource mesoEventCollectorDataSource, RemoteLogger remoteLogger, PackagesToastDisplayController packagesToastDisplayController, MergeMultiItemAnalyticsRepo mergeMultiItemAnalyticsRepo, PackagesUISPrimeMergeTraceIdInterceptor packagesUISPrimeMergeTraceIdInterceptor, PSRTelemetryLogger pSRTelemetryLogger, PackagesUDPKeyComponents packagesUDPKeyComponents) {
        return new PackagesUDPFragmentViewModelImpl(packagesDetailRepository, tripSaveItemRepository, packagesSharedViewModel, accessibilityState, accessibilityProvider, infoSiteWidgetManager, pSRMishopUIUpdateProductRepository, packagesAddProductRepository, packagesRemoveProductRepository, stepIndicatorResponseAdapter, stepIndicatorRepository, c78332b, c78332b2, notificationSpinnerService, c78331a, c78332b3, stringSource, brandNameSource, c78332b4, c78332b5, c78332b6, c78332b7, c78332b8, calendarRules, userLoginStateChangeListener, packagesNavigationSource, packagePricePresentationFactory, packagesPrepareCheckoutTracking, map, extensionProvider, packagesErrorDetails, packagesUdpPageLoadTracking, stepIndicatorTracking, tnLEvaluator, newGrowthViewModel, tripsViewDataHandler, packagesUDPTracking, packagesUDPTrackingV2, interfaceC72640c0, flightsAncillaryDataHandler, flightsAncillaryDataHandler2, bexApiContextInputProvider, flightsAncillarySeatMapUseCase, flightsAncillaryBaggageUseCase, packagesUDPSponsoredContentMapper, interstitialAdTracking, mesoEventCollectorDataSource, remoteLogger, packagesToastDisplayController, mergeMultiItemAnalyticsRepo, packagesUISPrimeMergeTraceIdInterceptor, pSRTelemetryLogger, packagesUDPKeyComponents);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesUDPFragmentViewModelImpl get() {
        return newInstance(this.packagesDetailRepositoryProvider.get(), this.tripSaveItemRepositoryProvider.get(), this.packagesSharedViewModelProvider.get(), this.accessibilityStateProvider.get(), this.accessibilityProvider.get(), this.infoSiteWidgetManagerProvider.get(), this.updateProductRepositoryProvider.get(), this.addProductRepositoryProvider.get(), this.removeProductRepositoryProvider.get(), this.stepIndicatorAdapterProvider.get(), this.stepIndicatorRepositoryProvider.get(), this.changeHotelSubjectProvider.get(), this.customerNotificationsDataSubjectProvider.get(), this.notificationSpinnerServiceProvider.get(), this.notificationOptionalContextSubjectProvider.get(), this.bottomPriceSummarySubjectProvider.get(), this.stringSourceProvider.get(), this.brandNameSourceProvider.get(), this.communicateCheckoutStateSubjectProvider.get(), this.freeCancellationCardSubjectProvider.get(), this.splitTicketMessagingCardDataSubjectProvider.get(), this.messagingCardResponseSubjectProvider.get(), this.changeFareLoaderSubjectProvider.get(), this.calendarRulesProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.navigationSourceProvider.get(), this.pricePresentationFactoryProvider.get(), this.prepareCheckoutTrackingProvider.get(), this.extensionsProvider.get(), this.extensionProvider.get(), this.packagesErrorDetailsProvider.get(), this.udpPageLoadTrackingProvider.get(), this.stepIndicatorTrackingProvider.get(), this.tnLEvaluatorProvider.get(), this.newGrowthViewModelProvider.get(), this.tripsViewDataHandlerProvider.get(), this.packageUDPTrackingProvider.get(), this.packageUDPTrackingV2Provider.get(), this.rumTrackerProvider.get(), this.flightsSeatDataHandlerProvider.get(), this.flightsBaggageDataHandlerProvider.get(), this.bexApiContextInputProvider.get(), this.flightsAncillarySeatMapUseCaseProvider.get(), this.flightsAncillaryBaggageUseCaseProvider.get(), this.packagesUDPSponsoredContentMapperProvider.get(), this.interstitialAdTrackingProvider.get(), this.mesoEventCollectorDataSourceProvider.get(), this.remoteLoggerProvider.get(), this.packagesToastDisplayControllerProvider.get(), this.mergeMultiItemAnalyticsRepoProvider.get(), this.packagesMergeTraceIdInterceptorProvider.get(), this.psrTelemetryLoggerProvider.get(), this.packagesUDPKeyComponentsProvider.get());
    }
}
