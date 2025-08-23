package com.expedia.bookings.dagger;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.C4894c;
import com.expedia.EGTnLABTestEvaluator;
import com.expedia.account.AccountService;
import com.expedia.account.tracking.SignInTracking;
import com.expedia.account.user.IUserStateManager;
import com.expedia.account.user.ProductFlavourUserConfig;
import com.expedia.analytics.legacy.analyticsDebug.AnalyticsDebugger;
import com.expedia.analytics.tracking.OmnitureTrackingDependencySource;
import com.expedia.analytics.tracking.trace.BexTrace;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.android.design.component.dialog.helper.UDSDialogHelper;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.account.AccountLibActivityViewModel;
import com.expedia.bookings.activity.AccountLibActivity;
import com.expedia.bookings.androidcommon.abacus.AbacusAndFeatureConfigDownloader;
import com.expedia.bookings.androidcommon.ads.AdvertisingIdInitHelper;
import com.expedia.bookings.androidcommon.cookiemanagement.util.PlatformDeviceCookieUtil;
import com.expedia.bookings.androidcommon.download.FileDownloadReceiver;
import com.expedia.bookings.androidcommon.itin.ItinFiltersSource;
import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.presenter.PresenterStateListener;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingConfig;
import com.expedia.bookings.androidcommon.startup.AppStartupStateTracker;
import com.expedia.bookings.androidcommon.utils.AppStateManager;
import com.expedia.bookings.androidcommon.utils.AsynchronousPersistenceSource;
import com.expedia.bookings.androidcommon.utils.ClipboardManager;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.appstartup.AppStartupDeeplinkTracker;
import com.expedia.bookings.crash.CrashDataStreamReporter;
import com.expedia.bookings.dagger.CommunicationPrefsComponent;
import com.expedia.bookings.dagger.DeepLinkRouterComponent;
import com.expedia.bookings.dagger.HelpFeedbackComponent;
import com.expedia.bookings.dagger.HotelComponent;
import com.expedia.bookings.dagger.LXComponent;
import com.expedia.bookings.dagger.LaunchComponent;
import com.expedia.bookings.dagger.LegalComponent;
import com.expedia.bookings.dagger.LoyaltyPillarComponent;
import com.expedia.bookings.dagger.MobileNumberVerificationComponent;
import com.expedia.bookings.dagger.NotificationsPopupComponent;
import com.expedia.bookings.dagger.PackageComponentV2;
import com.expedia.bookings.dagger.ProfileBaseComponent;
import com.expedia.bookings.dagger.ProfileSDUIActivityComponent;
import com.expedia.bookings.dagger.RouterActivityComponent;
import com.expedia.bookings.dagger.SettingsBaseComponent;
import com.expedia.bookings.dagger.ShoppingPathComponent;
import com.expedia.bookings.dagger.TripComponent;
import com.expedia.bookings.dagger.WebViewFragmentComponent;
import com.expedia.bookings.data.AppDatabase;
import com.expedia.bookings.deviceRegistry.DeviceRegistryService;
import com.expedia.bookings.deviceRegistry.PushTokenService;
import com.expedia.bookings.egtnl.ExperimentMetadataRepository;
import com.expedia.bookings.engagement.dagger.EngagementComponent;
import com.expedia.bookings.engagement.google.GoogleEngageLifecycleObserver;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.firebasepush.PushNotificationsByFirebase;
import com.expedia.bookings.hotel.infosite.dagger.PriceBreakDownComponent;
import com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils;
import com.expedia.bookings.launch.incentives.IncentivesActivity;
import com.expedia.bookings.launch.incentives.IncentivesProvider;
import com.expedia.bookings.launch.referral.RAFProvider;
import com.expedia.bookings.launch.referral.ShortJourneyActivity;
import com.expedia.bookings.launch.referral.invite.InviteFriendActivity;
import com.expedia.bookings.launch.referral.invite.InviteFriendViewModel;
import com.expedia.bookings.launch.referral.invite.receiver.ShareReferralCodeBroadCastReceiver;
import com.expedia.bookings.lifecycle.BexLifecycleObserver;
import com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver;
import com.expedia.bookings.log.LoggingActivityLifecycleCallbacks;
import com.expedia.bookings.loyalty.FlightDelayBenefitActivity;
import com.expedia.bookings.metrics.DatadogInitializer;
import com.expedia.bookings.metrics.DeviceSettingObserver;
import com.expedia.bookings.notification.FirebaseTokenKeeper;
import com.expedia.bookings.notification.IFlightRegistrationHandler;
import com.expedia.bookings.notification.INotificationUtils;
import com.expedia.bookings.notification.NotificationScheduler;
import com.expedia.bookings.notification.TnsCourierProvider;
import com.expedia.bookings.notification.notificationtest.NotificationMockTriggerUtil;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.AuthRefreshStatus;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.privacy.gdpr.AdTrackingController;
import com.expedia.bookings.privacy.gdpr.settings.activity.GdprPrivacySettingsActivity;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.server.FlightRoutesRefresher;
import com.expedia.bookings.server.NetworkConnectivityListener;
import com.expedia.bookings.services.ITNSServices;
import com.expedia.bookings.services.chatbot.ChatBotAvailabilityChecker;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import com.expedia.bookings.shaketoreport.ShakeToReportController;
import com.expedia.bookings.sharedui.SharedUIInitiator;
import com.expedia.bookings.tnl.ExperimentOverridesCacher;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tnl.TnLSdkAdapter;
import com.expedia.bookings.utils.CompositeDisposableProvider;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.EventLogListener;
import com.expedia.bookings.utils.IToaster;
import com.expedia.bookings.utils.PersistentCookieManager;
import com.expedia.bookings.utils.UserAccountRefresher;
import com.expedia.flights.search.hydration.repository.FlightCacheHydrationDataStore;
import com.expedia.flights.shared.dagger.FlightsLibSharedComponent;
import com.expedia.hotels.dagger.components.CleanlinessAndSafetyComponent;
import com.expedia.hotels.infosite.details.fullScreenGallery.dagger.FullScreenGalleryComponent;
import com.expedia.hotels.infosite.etp.ETPBottomSheetFragment;
import com.expedia.hotels.reviews.dagger.HotelReviewsComponent;
import com.expedia.hotels.utils.IHotelFavoritesCache;
import com.expedia.offline.TripsInitiateOfflineResultRefreshHandler;
import com.expedia.offline.purge.TripsCachePurgeHandler;
import com.expedia.p125lx.infosite.reviews.dagger.LXReviewsComponent;
import com.expedia.p148vm.ForceBucketingDialogFragmentViewModel;
import com.expedia.packages.hotels.reviews.dagger.PackagesReviewsComponent;
import com.expedia.packages.shared.dagger.PackageSharedLibComponent;
import com.expedia.shopping.flights.dagger.FlightComponent;
import com.expedia.util.UniversalLoginExposureTracking;
import com.expedia.util.UniversalLoginFeatureFilter;
import com.expedia.util.migration.BrandMigration;
import com.google.gson.C19427e;
import com.p063eg.clickstream.Clickstream;
import okhttp3.OkHttpClient;
import or3.InterfaceC58286b;
import org.jetbrains.annotations.NotNull;
import vt3.AbstractC78335e;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;

@InterfaceC58286b
/* loaded from: classes4.dex */
public interface AppComponent {
    IShareUtils ShareUtils();

    AbacusAndFeatureConfigDownloader abTestDownloader();

    ABTestEvaluator abTestEvaluator();

    InterfaceC83974a<AccountLibActivityViewModel> accountLibActivityViewModelProvider();

    AccountService accountService();

    AdTrackingController adTrackerController();

    AdvertisingIdInitHelper advertisingIdInitHelper();

    AnalyticsDebugger analyticsDebugger();

    @NotNull
    Context appContext();

    AppStartupDeeplinkTracker appStartupDeeplinkTracker();

    AppStartupStateTracker appStartupStateTracker();

    AppStateManager appStateManager();

    AsynchronousPersistenceSource asynchronousPersistenceSource();

    AbstractC78335e<AuthRefreshStatus> authRefreshStatusSubject();

    BaseFeatureConfigurationInterface baseFeatureConfiguration();

    BexLifecycleObserver bexLifecycleObserver();

    BrandMigration brandMigration();

    ChatBotAvailabilityChecker chatBotAvailabilityChecker();

    Clickstream clickstream();

    ClipboardManager clipboardManager();

    CommunicationPrefsComponent.Factory communicationPrefsComponentFactory();

    CompositeDisposableProvider compositeDisposableProvider();

    IContextInputProvider contextInputProvider();

    TnsCourierProvider courierProvider();

    CrashDataStreamReporter crashDataStreamReporter();

    CrashlyticsUtils crashlyticsUtils();

    DateTimeSource dateTimeSource();

    DeviceRegistryService deviceRegistryService();

    DeviceSettingObserver deviceSettingObserver();

    DeviceUserAgentIdProvider duaidProvider();

    EndpointProviderInterface endpointProvider();

    EventLogListener eventLogListener();

    ExperimentMetadataRepository experimentMetadataRepository();

    ExperimentOverridesCacher experimentOverridesCacher();

    FeatureSource featureProvider();

    FileDownloadReceiver fileDownloadListener();

    IFlightRegistrationHandler flightRegistrationService();

    FlightCacheHydrationDataStore flightsCacheHydrationStore();

    FlightRoutesRefresher flightsDropDownRefresher();

    FlightsLibSharedComponent.Factory flightsLibSharedComponent();

    FullScreenGalleryComponent.Factory fullScreenGalleryFactory();

    GoogleEngageLifecycleObserver googleEngageLifecycleObserver();

    C19427e gson();

    HelpFeedbackComponent.Factory helpFeedbackComponentFactory();

    IHotelFavoritesCache hotelFavoritesCache();

    IncentivesProvider incentivesProvider();

    void inject(AccountLibActivity accountLibActivity);

    void inject(IncentivesActivity incentivesActivity);

    void inject(ShortJourneyActivity shortJourneyActivity);

    void inject(InviteFriendActivity inviteFriendActivity);

    void inject(ShareReferralCodeBroadCastReceiver shareReferralCodeBroadCastReceiver);

    void inject(FlightDelayBenefitActivity flightDelayBenefitActivity);

    void inject(GdprPrivacySettingsActivity gdprPrivacySettingsActivity);

    void inject(UserAccountRefresher userAccountRefresher);

    void inject(ETPBottomSheetFragment eTPBottomSheetFragment);

    InterfaceC83974a<InviteFriendViewModel> inviteFriendViewModel();

    AbstractC84087k0 ioDispatcher();

    ItinFiltersSource itinFilters();

    ItinSource jsonUtilProvider();

    LegalComponent.Factory legalComponentFactory();

    LoyaltyPillarComponent.Factory loyaltyPillarComponent();

    AbstractC84087k0 mainDispatcher();

    PlatformEntryLifecycleObserver matchLifecycleObserver();

    MobileNumberVerificationComponent.Factory mobileNumberVerificationComponentFactory();

    NetworkConnectivityListener networkConnectivityListener();

    INoOpAccountRefresher noOpAccountRefresher();

    NotificationScheduler notificationScheduler();

    NotificationMockTriggerUtil notificationTriggerUtils();

    INotificationUtils notificationUtils();

    OkHttpClient okHttpClient();

    OmnitureTrackingDependencySource omnitureTrackingDependencySource();

    PackageSharedLibComponent.Builder packageSharedLibComponentBuilder();

    PersistentCookieManager persistentCookieManager();

    PlatformDeviceCookieUtil platformDeviceCookieUtil();

    PointOfSaleSource pointOfSaleSource();

    PresenterStateListener presenterStateListener();

    ProductFlavourUserConfig productFlavourUserConfig();

    ProfileBaseComponent.Factory profileBaseComponentFactory();

    ProfileSDUIActivityComponent.Factory profileSDUIActivityComponentFactory();

    AppDatabase provideAppDatabase();

    BexTraceProvider provideBexTraceProvider();

    CleanlinessAndSafetyComponent.Factory provideCleanlinessAndSafetyComponentFactory();

    DatadogInitializer provideDatadogInitializer();

    DeepLinkRouterComponent.Factory provideDeepLinkRouterComponentFactory();

    EGTnLABTestEvaluator provideEGTnLABTestEvaluator();

    EngagementComponent.Factory provideEngagementComponentFactory();

    IFetchResources provideFetchResources();

    FlightComponent.Factory provideFlightComponentFactory();

    HotelComponent.Factory provideHotelComponentFactory();

    HotelReviewsComponent.Factory provideHotelReviewsComponentFactory();

    LXComponent.Factory provideLXComponentFactory();

    LXReviewsComponent.Factory provideLXReviewsComponentFactory();

    LaunchComponent.Factory provideLaunchComponentFactory();

    LoggingActivityLifecycleCallbacks provideLoggingActivityCallbacks();

    NotificationsPopupComponent.Factory provideNotificationsPopupComponentFactory();

    PackageComponentV2.Factory providePackageComponentV2Factory();

    PackagesReviewsComponent.Factory providePackageReviewsComponentFactory();

    PriceBreakDownComponent.Factory providePriceBreakDownComponentFactory();

    PrivacyTrackingConfig providePrivacyTrackingConfig();

    SignInTracking provideSignInTracking();

    TnLSdkAdapter provideTnLSDKAdapter();

    BexTrace provideTnlCacheTrace();

    BexTrace provideTnlNetworkTrace();

    FirebaseTokenKeeper provideTokenKeeper();

    TripComponent.Factory provideTripComponentFactory();

    WebViewFragmentComponent.Factory provideWebViewFragmentComponentFactory();

    PushNotificationsByFirebase pushNotificationsByFirebase();

    PushTokenService pushTokenService();

    RAFProvider rafProvider();

    RemoteLogger remoteLogger();

    RouterActivityComponent.Factory routerComponentFactory();

    ForceBucketingDialogFragmentViewModel serverSideBucketingViewModel();

    SettingsBaseComponent.Factory settingBaseComponentFactory();

    ShakeToReportController shakeToReportController();

    SharedPreferences sharedPreferences();

    SharedUIInitiator sharedUIInitiator();

    ShoppingPathComponent.Factory shoppingPathComponent();

    PersistenceProvider splashScreenAnimationPreferences();

    StringSource stringSource();

    SystemEventLogger systemEventLogger();

    TnLEvaluator tnlEvaluator();

    ITNSServices tnsService();

    IToaster toaster();

    ITripsJsonFileUtils tripJsonFileUtils();

    TripsCachePurgeHandler tripsCachePurgeHandler();

    TripsInitiateOfflineResultRefreshHandler tripsInitiateOfflineResultRefreshHandler();

    UDSDialogHelper udsDialogHelper();

    PersistenceProvider uniquePersistenceProvider();

    UniversalLoginExposureTracking universalLoginExposureTracking();

    UniversalLoginFeatureFilter universalLoginFeatureFilter();

    UriProvider uriProvider();

    UserLoginStateChangeListener userLoginStateChangedModel();

    IUserStateManager userStateManager();

    ViewModelFactory viewModelFactory();

    C4894c workManagerConfiguration();
}
