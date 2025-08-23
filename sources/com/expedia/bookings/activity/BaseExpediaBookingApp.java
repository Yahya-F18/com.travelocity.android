package com.expedia.bookings.activity;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AbstractC1565g;
import androidx.view.C4120n0;
import androidx.work.C4894c;
import com.activeandroid.ActiveAndroid;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.analytics.tracking.trace.BexTrace;
import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.abacus.AbacusAndFeatureConfigDownloader;
import com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils;
import com.expedia.bookings.androidcommon.bitmaps.PicassoHelper;
import com.expedia.bookings.androidcommon.data.C10185Db;
import com.expedia.bookings.androidcommon.error.RXErrorHandler;
import com.expedia.bookings.androidcommon.presenter.PresenterLifecycleLogging;
import com.expedia.bookings.androidcommon.startup.AppStartupStateTracker;
import com.expedia.bookings.androidcommon.startup.DefaultAppStartupTimeRecorder;
import com.expedia.bookings.androidcommon.utils.AppLocalesManager;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.SettingUtils;
import com.expedia.bookings.dagger.AppComponent;
import com.expedia.bookings.dagger.HotelInjectingActivityLifecycleCallbacks;
import com.expedia.bookings.dagger.ItinComponentFactory;
import com.expedia.bookings.dagger.LaunchInjectingLifecycleCallbacks;
import com.expedia.bookings.dagger.NotificationsPopupComponentFactory;
import com.expedia.bookings.dagger.PriceBreakDownInjectingActivityLifecycleCallbacks;
import com.expedia.bookings.dagger.TripComponent;
import com.expedia.bookings.dagger.TripsDependencyInjector;
import com.expedia.bookings.dagger.WebViewFragmentComponent;
import com.expedia.bookings.data.pos.PointOfSale;
import com.expedia.bookings.featureconfig.ProductFlavorFeatureConfiguration;
import com.expedia.bookings.fragment.WebInjectingActivityLifecycleCallback;
import com.expedia.bookings.itin.scopes.ItinInjectingActivityLifecycleCallbacks;
import com.expedia.bookings.metrics.DeviceSettingObserver;
import com.expedia.bookings.p082lx.dependency.LXDependencyResolvers;
import com.expedia.bookings.packages.dependency.PackagesInjectingActivityLifecycleCallbacksV2;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.startup.AppStartupConstants;
import com.expedia.bookings.reviews.dependency.SharedActivitiesLifecycleCallbacks;
import com.expedia.bookings.tracking.AdTracker;
import com.expedia.bookings.tracking.AnalyticsActivityLifecycleReporter;
import com.expedia.bookings.utils.DependencyInjectingActivityLifecycleCallbacks;
import com.expedia.bookings.utils.InitializeBuildUtil;
import com.expedia.risk.trustwidget.api.TrustWidgetAPI;
import com.expedia.risk.trustwidget.model.client.ClientConfig;
import com.expedia.shopping.flights.dependency.FlightInjectingActivityLifecycleCallbacks;
import com.expedia.util.FlightsInitialisationManager;
import com.p063eg.clickstream.Clickstream;
import com.squareup.picasso.C20376l;
import com.squareup.picasso.C20383s;
import java.lang.Thread;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kr3.C41597g;
import okhttp3.OkHttpClient;
import or3.C58287c;
import tq3.C74021a;
import tt3.C74134a;

@SuppressLint({"Registered"})
/* loaded from: classes3.dex */
public class BaseExpediaBookingApp extends Application implements Thread.UncaughtExceptionHandler, C4894c.c, AdvertisingIdUtils.OnIDFALoaded, BuildConfigProvider {
    private static boolean sIsDeviceShitty = false;
    private static boolean sIsInstrumentation = false;
    private static boolean sIsRobolectric = false;
    private AppComponent mAppComponent;
    private Thread.UncaughtExceptionHandler mOriginalUncaughtExceptionHandler;
    private TripComponent mTripComponent;
    private WebViewFragmentComponent mWebViewFragmentComponent;

    private void addProdPresenterLogging() {
        PresenterLifecycleLogging.INSTANCE.setListener(appComponent().presenterStateListener());
    }

    private void checkAndSetIsDeviceShitty() {
        sIsDeviceShitty = ((ActivityManager) getSystemService("activity")).getMemoryClass() <= 64;
    }

    private void checkTestBucketing() {
        initializeChatBotAvailabilityChecker();
    }

    private void configureButtonSdk() {
        if (ProductFlavorFeatureConfiguration.getInstance().isButtonSdkEnabled()) {
            C41597g.m131109b(this, getString(C9869R.string.button_app_id));
        }
    }

    private void downloadFlightRoutesIfPOSNeedsFlightDropDownRates() {
        if (PointOfSale.getPointOfSale(this).displayFlightDropDownRoutes()) {
            appComponent().flightsDropDownRefresher().updateFlightRoutesData(getApplicationContext());
        }
    }

    private void executeBrandMigration() {
        if (ProductFlavorFeatureConfiguration.getInstance().isBrandMigrationRequired()) {
            appComponent().brandMigration().performBrandMigration();
        }
    }

    private void fetchExperimentMetadata() {
        this.mAppComponent.experimentMetadataRepository().fetch();
    }

    private Locale getLocaleForPointOfSale(Context context) {
        String[] strArrSplit = PointOfSale.getPointOfSale(context).getLocaleIdentifier().split("_");
        return new Locale(strArrSplit[0], strArrSplit[1]);
    }

    private void initAppLifecycleObserver() {
        C4120n0.m18726k().getLifecycle().mo18743a(appComponent().bexLifecycleObserver());
        registerActivityLifecycleCallbacks(appComponent().matchLifecycleObserver());
        registerActivityLifecycleCallbacks(appComponent().shakeToReportController());
    }

    private void initAppStartupStateTracking() {
        AppStartupStateTracker appStartupStateTracker = appComponent().appStartupStateTracker();
        C4120n0.m18726k().getLifecycle().mo18743a(appStartupStateTracker);
        registerActivityLifecycleCallbacks(appStartupStateTracker);
        C4120n0.m18726k().getLifecycle().mo18743a(appComponent().appStartupDeeplinkTracker());
        registerActivityLifecycleCallbacks(appComponent().appStartupDeeplinkTracker());
    }

    private void initAppStateManager() {
        C4120n0.m18726k().getLifecycle().mo18743a(appComponent().appStateManager());
    }

    private void initDuaid() {
        appComponent().duaidProvider().getDuaid();
    }

    private void initEgTnL() {
        appComponent().provideTnlCacheTrace().start();
        appComponent().provideTnlNetworkTrace().start();
        appComponent().provideTnLSDKAdapter().initEvaluator();
    }

    private void initEventLogListener() {
        appComponent().eventLogListener();
    }

    private void initFlightComponent() {
        if (PointOfSale.getPointOfSale(this).supports(LineOfBusiness.FLIGHTS)) {
            setupFlightRegistrationHandler();
            downloadFlightRoutesIfPOSNeedsFlightDropDownRates();
            invalidateFlightsCacheHydrationStore();
        }
    }

    private void initNotificationScheduler() {
        appComponent().notificationScheduler();
    }

    public static void initPicasso(Context context, OkHttpClient okHttpClient) {
        if (isAutomation()) {
            return;
        }
        C74021a c74021a = new C74021a(okHttpClient);
        PicassoHelper.mPicassoLruCache = new C20376l(context);
        boolean z14 = SettingUtils.get(context, context.getString(C9869R.string.preference_enable_picasso_logging), false);
        C20383s c20383sM59250a = new C20383s.b(context).m59251b(c74021a).m59252c(PicassoHelper.mPicassoLruCache).m59250a();
        c20383sM59250a.m59247u(z14);
        try {
            C20383s.m59226v(c20383sM59250a);
        } catch (IllegalStateException unused) {
        }
    }

    private void initRxErrorHandler() {
        C74134a.m233734C(new RXErrorHandler());
    }

    private void initSharedUI() {
        appComponent().sharedUIInitiator().init();
    }

    private void initTrustWidgetSDK() {
        TrustWidgetAPI.init(new ClientConfig("Mobile,Android,AtoShield", "LOGIN", null), getApplicationContext());
    }

    private void initializeAndDownloadAbacusTests() {
        AbacusAndFeatureConfigDownloader abacusAndFeatureConfigDownloaderAbTestDownloader = appComponent().abTestDownloader();
        final BexTrace bexTraceNewTrace = appComponent().provideBexTraceProvider().newTrace(AppStartupConstants.METRIC_NAME, AppStartupConstants.TRACE_SATELLITE_FEATURE_FETCH);
        bexTraceNewTrace.start();
        abacusAndFeatureConfigDownloaderAbTestDownloader.downloadTestBucketingWithShortTimeout(new Function0() { // from class: com.expedia.bookings.activity.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f47301d.lambda$initializeAndDownloadAbacusTests$0(bexTraceNewTrace);
            }
        }, new Function0() { // from class: com.expedia.bookings.activity.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f47304d.lambda$initializeAndDownloadAbacusTests$1(bexTraceNewTrace);
            }
        });
    }

    private void initializeChatBotAvailabilityChecker() {
        appComponent().chatBotAvailabilityChecker().checkChatBotAvailability();
    }

    private void initializeClickStream() {
        Clickstream clickstream = appComponent().clickstream();
        clickstream.initialize();
        clickstream.enableDebugging(false);
    }

    private void initializeCookies() {
        appComponent().platformDeviceCookieUtil().setupCookies();
    }

    private void initializeDatadog() {
        appComponent().provideDatadogInitializer().initializeDatadog();
    }

    private void initializeDeviceSettingsTracker() {
        C4120n0.m18726k().getLifecycle().mo18743a(appComponent().deviceSettingObserver());
    }

    private void initializeEngageLifecycleObserver() {
        C4120n0.m18726k().getLifecycle().mo18743a(appComponent().googleEngageLifecycleObserver());
    }

    private void initializeFileDownloadListener() {
        appComponent().fileDownloadListener();
    }

    private void initializeFirebaseToken() {
        appComponent().provideTokenKeeper();
    }

    private void initializeInjectingActivityLifecycleCallbacks() {
        registerActivityLifecycleCallbacks(new HotelInjectingActivityLifecycleCallbacks(appComponent()));
        if (PointOfSale.getPointOfSale(this).supports(LineOfBusiness.FLIGHTS)) {
            registerActivityLifecycleCallbacks(new FlightInjectingActivityLifecycleCallbacks(appComponent(), new NotificationsPopupComponentFactory()));
        }
        registerActivityLifecycleCallbacks(new PackagesInjectingActivityLifecycleCallbacksV2(appComponent()));
        registerActivityLifecycleCallbacks(new PriceBreakDownInjectingActivityLifecycleCallbacks(appComponent()));
        registerActivityLifecycleCallbacks(new LaunchInjectingLifecycleCallbacks(appComponent(), tripComponent()));
        registerActivityLifecycleCallbacks(createItinInjectingActivityLifecycleCallbacks());
        registerActivityLifecycleCallbacks(appComponent().provideLoggingActivityCallbacks());
        registerActivityLifecycleCallbacks(new WebInjectingActivityLifecycleCallback(webViewFragmentComponent()));
        registerActivityLifecycleCallbacks(new SharedActivitiesLifecycleCallbacks(appComponent()));
        registerActivityLifecycleCallbacks(appComponent().provideEGTnLABTestEvaluator());
    }

    private void initializeNetworkStatusListener() {
        appComponent().networkConnectivityListener();
    }

    private void initializeOmnitureTracking() {
        OmnitureTracking.init(appComponent().omnitureTrackingDependencySource());
        registerActivityLifecycleCallbacks(new AnalyticsActivityLifecycleReporter(appComponent().omnitureTrackingDependencySource().getAppAnalyticsFactory()));
        if (isAutomation()) {
            return;
        }
        this.mOriginalUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    private void initializePicasso() {
        initPicasso(this, appComponent().okHttpClient());
    }

    private void initializeTripComponent() {
        defaultTripComponents();
    }

    private void invalidateFlightsCacheHydrationStore() {
        new FlightsInitialisationManager(appComponent().mainDispatcher()).invalidateFlightsHydrationAsync(appComponent().flightsCacheHydrationStore());
    }

    public static boolean isAutomation() {
        return sIsRobolectric;
    }

    public static boolean isDeviceShitty() {
        return sIsDeviceShitty && !isAutomation();
    }

    public static boolean isInstrumentation() {
        return sIsInstrumentation;
    }

    public static boolean isRobolectric() {
        return sIsRobolectric;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$initializeAndDownloadAbacusTests$0(BexTrace bexTrace) {
        bexTrace.stop();
        checkTestBucketing();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$initializeAndDownloadAbacusTests$1(BexTrace bexTrace) {
        bexTrace.addAttribute("error", "Failed to download Abacus test bucketing");
        bexTrace.stop();
        checkTestBucketing();
        return Unit.f159932a;
    }

    private void loadAdvertisingId() {
        if (isAutomation()) {
            return;
        }
        AdvertisingIdUtils.loadIDFA(this, this);
    }

    private void monitorNotificationPermission() {
        appComponent().notificationUtils().monitorNotificationPermission();
    }

    private void recordApplicationCreateEnd() {
        DefaultAppStartupTimeRecorder.INSTANCE.recordApplicationOnCreateEnd();
    }

    private static void recordApplicationCreateStart() {
        DefaultAppStartupTimeRecorder.INSTANCE.recordApplicationOnCreateStart();
    }

    private void registerDependencyResolvers() {
        DependencyInjectingActivityLifecycleCallbacks dependencyInjectingActivityLifecycleCallbacks = new DependencyInjectingActivityLifecycleCallbacks();
        registerActivityLifecycleCallbacks(dependencyInjectingActivityLifecycleCallbacks);
        dependencyInjectingActivityLifecycleCallbacks.register(new LXDependencyResolvers(appComponent()).getResolvers());
    }

    public static void setIsInstrumentation(boolean z14) {
        sIsInstrumentation = z14;
    }

    public static void setIsRobolectric(boolean z14) {
        sIsRobolectric = z14;
    }

    @Deprecated
    private void setLocale() {
        if (ProductFlavorFeatureConfiguration.getInstance().shouldHandleApplicationLocales()) {
            return;
        }
        Locale localeForPointOfSale = getLocaleForPointOfSale(this);
        Configuration configuration = new Configuration(getResources().getConfiguration());
        Locale.setDefault(localeForPointOfSale);
        configuration.locale = localeForPointOfSale;
        getBaseContext().getResources().updateConfiguration(configuration, getResources().getDisplayMetrics());
    }

    private void setupFlightRegistrationHandler() {
        appComponent().userLoginStateChangedModel().getUserLoginStateChanged().subscribe(appComponent().flightRegistrationService().getUserLoginStateChanged());
    }

    private boolean shouldAbsorb(Throwable th4) {
        return Build.VERSION.SDK_INT == 33 && th4.getClass().getSimpleName().equals("CannotDeliverBroadcastException");
    }

    private void startAdTracker() {
        appComponent().adTrackerController().start();
    }

    public AppComponent appComponent() {
        return this.mAppComponent;
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (ProductFlavorFeatureConfiguration.getInstance().shouldHandleApplicationLocales()) {
            context = AppLocalesManager.INSTANCE.setupApplicationLocales(context, PointOfSale.getPointOfSale(context));
        }
        super.attachBaseContext(context);
    }

    public Application.ActivityLifecycleCallbacks createItinInjectingActivityLifecycleCallbacks() {
        return new ItinInjectingActivityLifecycleCallbacks(new ItinComponentFactory(appComponent().provideTripComponentFactory().create()));
    }

    public void defaultTripComponents() {
        setTripComponent(appComponent().provideTripComponentFactory().create());
    }

    public void defaultWebViewFragmentComponent() {
        this.mWebViewFragmentComponent = appComponent().provideWebViewFragmentComponentFactory().create();
    }

    public void finalizeOnCreate() {
        initializeInjectingActivityLifecycleCallbacks();
        registerDependencyResolvers();
        if (isAutomation()) {
            return;
        }
        addProdPresenterLogging();
    }

    @Override // com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider
    @NonNull
    public String getClientInfo() {
        return "android.com.travelocity.android,2025.31.0,external";
    }

    @Override // com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider
    @NonNull
    public String getDeepLinkScheme() {
        return "tvly";
    }

    @Override // com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider
    @NonNull
    public String getFlavor() {
        return "travelocity";
    }

    @Override // com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider
    @NonNull
    public String getMediaUrl() {
        return BuildConfig.MEDIA_URL;
    }

    @Override // com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider
    @NonNull
    public String getUserAgent() {
        return BuildConfig.USER_AGENT;
    }

    @Override // com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider
    @NonNull
    public String getVersionName() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // androidx.work.C4894c.c
    @NonNull
    public C4894c getWorkManagerConfiguration() {
        return appComponent().workManagerConfiguration();
    }

    @Deprecated
    public void handleConfigurationChanged(Configuration configuration, Locale locale) {
        if (locale.equals(getResources().getConfiguration().locale)) {
            Log.m40551d("No Locale change required, locale=" + locale.toString());
            return;
        }
        Log.m40551d("Forcing locale to " + locale.getLanguage());
        Configuration configuration2 = new Configuration(configuration);
        Locale.setDefault(locale);
        configuration2.locale = locale;
        getBaseContext().getResources().updateConfiguration(configuration2, getResources().getDisplayMetrics());
        super.onConfigurationChanged(configuration);
    }

    public void initializeActiveAndroid() {
        ActiveAndroid.initialize(this);
    }

    @Override // com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider
    /* renamed from: isDebug */
    public boolean getIsDebug() {
        return false;
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        AdTracker.updatePOS(this);
        C10185Db.sharedInstance.deleteCachedFlightRoutes(getBaseContext());
        if (ProductFlavorFeatureConfiguration.getInstance().shouldHandleApplicationLocales()) {
            super.onConfigurationChanged(configuration);
        } else {
            handleConfigurationChanged(configuration, getLocaleForPointOfSale(this));
        }
        sendBroadcast(new Intent(DeviceSettingObserver.ON_CONFIGURATION_CHANGED));
    }

    @Override // android.app.Application
    public void onCreate() {
        recordApplicationCreateStart();
        InitializeBuildUtil.initializeLanguageForDebugBuild(this);
        super.onCreate();
        setAppComponentWithAppModule();
        initDuaid();
        initEgTnL();
        initializeDatadog();
        initAppLifecycleObserver();
        initAppStartupStateTracking();
        initTrustWidgetSDK();
        initRxErrorHandler();
        com.expedia.bookings.platformfeatures.Log.setLoggingEnabled(false);
        setNighModeAllowed();
        checkAndSetIsDeviceShitty();
        InitializeBuildUtil.initializeMockWebServerIfMockMode(this, appComponent());
        initializePicasso();
        initializeActiveAndroid();
        initializeNetworkStatusListener();
        initializeFileDownloadListener();
        InitializeBuildUtil.configureAppLogger();
        loadAdvertisingId();
        initializeOmnitureTracking();
        initializeCookies();
        setLocale();
        initializeTripComponent();
        defaultWebViewFragmentComponent();
        initializeAndDownloadAbacusTests();
        finalizeOnCreate();
        initNotificationScheduler();
        initializeFirebaseToken();
        initializeClickStream();
        monitorNotificationPermission();
        configureButtonSdk();
        initEventLogListener();
        initAppStateManager();
        initFlightComponent();
        startAdTracker();
        initSharedUI();
        executeBrandMigration();
        fetchExperimentMetadata();
        initializeEngageLifecycleObserver();
        initializeDeviceSettingsTracker();
        recordApplicationCreateEnd();
    }

    @Override // com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils.OnIDFALoaded
    public void onIDFAFailed() {
        appComponent().advertisingIdInitHelper().setInitialized();
    }

    @Override // com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils.OnIDFALoaded
    public void onIDFALoaded(String str) {
        appComponent().advertisingIdInitHelper().setInitialized();
    }

    public void setAppComponent(AppComponent appComponent) {
        this.mAppComponent = appComponent;
    }

    public void setAppComponentWithAppModule() {
        setAppComponent((AppComponent) C58287c.m182402a(this, AppComponent.class));
    }

    public void setNighModeAllowed() {
        if (ProductFlavorFeatureConfiguration.getInstance().shouldDisableNightMode()) {
            AbstractC1565g.m5039S(1);
        }
    }

    public void setTripComponent(TripComponent tripComponent) {
        this.mTripComponent = tripComponent;
        TripsDependencyInjector.tripsDependencies = tripComponent;
    }

    public TripComponent tripComponent() {
        return this.mTripComponent;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th4) {
        Log.m40556e("UncaughtException", "Thread " + thread.getName() + ", " + th4.getMessage());
        if (shouldAbsorb(th4)) {
            return;
        }
        try {
            appComponent().crashDataStreamReporter().reportCrash(th4);
        } catch (Exception e14) {
            Log.m40556e("UncaughtException", "Failed to report crash: " + e14.getMessage());
        }
        try {
            appComponent().crashlyticsUtils().setCrashlyticsMetadata();
        } catch (Exception e15) {
            Log.m40556e("UncaughtException", "Failed to set crashlytics metadata: " + e15.getMessage());
        }
        this.mOriginalUncaughtExceptionHandler.uncaughtException(thread, th4);
        OmnitureTracking.trackCrash(th4);
    }

    public WebViewFragmentComponent webViewFragmentComponent() {
        return this.mWebViewFragmentComponent;
    }
}
