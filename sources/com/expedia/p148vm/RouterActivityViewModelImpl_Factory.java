package com.expedia.p148vm;

import android.content.SharedPreferences;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.activity.SplashScreenVisibilityManagerInt;
import com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils;
import com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager;
import com.expedia.bookings.androidcommon.splashscreen.SplashScreenLaunchListener;
import com.expedia.bookings.androidcommon.startup.AppLaunchTypeEvaluator;
import com.expedia.bookings.appstartup.AppStartupTelemetry;
import com.expedia.bookings.authrefresh.AuthRefreshManager;
import com.expedia.bookings.cookiecleanup.CookieCleanupManager;
import com.expedia.bookings.deeplink.MarketingDeepLinkData;
import com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore;
import com.expedia.bookings.launch.incentives.IncentivesProvider;
import com.expedia.bookings.launch.profilecompleteness.UserSessionCounter;
import com.expedia.bookings.launch.referral.RAFProvider;
import com.expedia.bookings.loyalty.OneKeyUser;
import com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPrefetchHandler;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.telemetry.WebkitCookieStoreTelemetry;
import com.expedia.bookings.tnl.TnlSDKInitializationStateHolder;
import com.expedia.bookings.utils.RouterResourceProvider;
import com.expedia.hotels.utils.ComparePeekManager;
import com.expedia.util.AppInitializerChecker;
import com.expedia.util.BranchUtil;
import com.expedia.util.RouterBucketingUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RouterActivityViewModelImpl_Factory implements InterfaceC86007c<RouterActivityViewModelImpl> {
    private final InterfaceC83974a<AnalyticsServiceUtils> analyticsUtilsProvider;
    private final InterfaceC83974a<AppInitializerChecker> appInitializerCheckerProvider;
    private final InterfaceC83974a<AppLaunchTypeEvaluator> appLaunchTypeEvaluatorProvider;
    private final InterfaceC83974a<AppStartupTelemetry> appStartupTelemetryProvider;
    private final InterfaceC83974a<AppUpgradeSessionStore> appUpgradeSessionStoreProvider;
    private final InterfaceC83974a<AuthRefreshManager> authRefreshManagerProvider;
    private final InterfaceC83974a<AuthRefresher> authRefresherProvider;
    private final InterfaceC83974a<BranchUtil> branchUtilProvider;
    private final InterfaceC83974a<RouterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<ComparePeekManager> comparePeekManagerProvider;
    private final InterfaceC83974a<CookieCleanupManager> cookieCleanupManagerProvider;
    private final InterfaceC83974a<WebkitCookieStoreTelemetry> cookieTelemetryProvider;
    private final InterfaceC83974a<GdprConsentManager> gdprConsentManagerProvider;
    private final InterfaceC83974a<IncentivesProvider> incentivesProvider;
    private final InterfaceC83974a<MarketingDeepLinkData> marketingDeepLinkDataProvider;
    private final InterfaceC83974a<UniversalOnboardingPrefetchHandler> onboardingPrefetchHandlerProvider;
    private final InterfaceC83974a<OneKeyUser> oneKeyUserProvider;
    private final InterfaceC83974a<RAFProvider> rafProvider;
    private final InterfaceC83974a<RouterResourceProvider> resourceProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<SplashScreenLaunchListener> splashScreenLaunchListenerProvider;
    private final InterfaceC83974a<SplashScreenVisibilityManagerInt> splashScreenVisibilityManagerIntProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnlSDKInitializationStateHolder> tnlSDKInitializationStateHolderProvider;
    private final InterfaceC83974a<BexTraceProvider> traceProvider;
    private final InterfaceC83974a<UserSessionCounter> userSessionCounterProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public RouterActivityViewModelImpl_Factory(InterfaceC83974a<AuthRefreshManager> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<SharedPreferences> interfaceC83974a3, InterfaceC83974a<AppInitializerChecker> interfaceC83974a4, InterfaceC83974a<SystemEventLogger> interfaceC83974a5, InterfaceC83974a<AnalyticsServiceUtils> interfaceC83974a6, InterfaceC83974a<OneKeyUser> interfaceC83974a7, InterfaceC83974a<GdprConsentManager> interfaceC83974a8, InterfaceC83974a<RAFProvider> interfaceC83974a9, InterfaceC83974a<IncentivesProvider> interfaceC83974a10, InterfaceC83974a<AuthRefresher> interfaceC83974a11, InterfaceC83974a<CookieCleanupManager> interfaceC83974a12, InterfaceC83974a<WebkitCookieStoreTelemetry> interfaceC83974a13, InterfaceC83974a<ComparePeekManager> interfaceC83974a14, InterfaceC83974a<BexTraceProvider> interfaceC83974a15, InterfaceC83974a<RouterResourceProvider> interfaceC83974a16, InterfaceC83974a<SplashScreenVisibilityManagerInt> interfaceC83974a17, InterfaceC83974a<TnlSDKInitializationStateHolder> interfaceC83974a18, InterfaceC83974a<UserSessionCounter> interfaceC83974a19, InterfaceC83974a<MarketingDeepLinkData> interfaceC83974a20, InterfaceC83974a<RouterBucketingUtil> interfaceC83974a21, InterfaceC83974a<BranchUtil> interfaceC83974a22, InterfaceC83974a<AppStartupTelemetry> interfaceC83974a23, InterfaceC83974a<SplashScreenLaunchListener> interfaceC83974a24, InterfaceC83974a<AppLaunchTypeEvaluator> interfaceC83974a25, InterfaceC83974a<AppUpgradeSessionStore> interfaceC83974a26, InterfaceC83974a<UniversalOnboardingPrefetchHandler> interfaceC83974a27) {
        this.authRefreshManagerProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.sharedPreferencesProvider = interfaceC83974a3;
        this.appInitializerCheckerProvider = interfaceC83974a4;
        this.systemEventLoggerProvider = interfaceC83974a5;
        this.analyticsUtilsProvider = interfaceC83974a6;
        this.oneKeyUserProvider = interfaceC83974a7;
        this.gdprConsentManagerProvider = interfaceC83974a8;
        this.rafProvider = interfaceC83974a9;
        this.incentivesProvider = interfaceC83974a10;
        this.authRefresherProvider = interfaceC83974a11;
        this.cookieCleanupManagerProvider = interfaceC83974a12;
        this.cookieTelemetryProvider = interfaceC83974a13;
        this.comparePeekManagerProvider = interfaceC83974a14;
        this.traceProvider = interfaceC83974a15;
        this.resourceProvider = interfaceC83974a16;
        this.splashScreenVisibilityManagerIntProvider = interfaceC83974a17;
        this.tnlSDKInitializationStateHolderProvider = interfaceC83974a18;
        this.userSessionCounterProvider = interfaceC83974a19;
        this.marketingDeepLinkDataProvider = interfaceC83974a20;
        this.bucketingUtilProvider = interfaceC83974a21;
        this.branchUtilProvider = interfaceC83974a22;
        this.appStartupTelemetryProvider = interfaceC83974a23;
        this.splashScreenLaunchListenerProvider = interfaceC83974a24;
        this.appLaunchTypeEvaluatorProvider = interfaceC83974a25;
        this.appUpgradeSessionStoreProvider = interfaceC83974a26;
        this.onboardingPrefetchHandlerProvider = interfaceC83974a27;
    }

    public static RouterActivityViewModelImpl_Factory create(InterfaceC83974a<AuthRefreshManager> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<SharedPreferences> interfaceC83974a3, InterfaceC83974a<AppInitializerChecker> interfaceC83974a4, InterfaceC83974a<SystemEventLogger> interfaceC83974a5, InterfaceC83974a<AnalyticsServiceUtils> interfaceC83974a6, InterfaceC83974a<OneKeyUser> interfaceC83974a7, InterfaceC83974a<GdprConsentManager> interfaceC83974a8, InterfaceC83974a<RAFProvider> interfaceC83974a9, InterfaceC83974a<IncentivesProvider> interfaceC83974a10, InterfaceC83974a<AuthRefresher> interfaceC83974a11, InterfaceC83974a<CookieCleanupManager> interfaceC83974a12, InterfaceC83974a<WebkitCookieStoreTelemetry> interfaceC83974a13, InterfaceC83974a<ComparePeekManager> interfaceC83974a14, InterfaceC83974a<BexTraceProvider> interfaceC83974a15, InterfaceC83974a<RouterResourceProvider> interfaceC83974a16, InterfaceC83974a<SplashScreenVisibilityManagerInt> interfaceC83974a17, InterfaceC83974a<TnlSDKInitializationStateHolder> interfaceC83974a18, InterfaceC83974a<UserSessionCounter> interfaceC83974a19, InterfaceC83974a<MarketingDeepLinkData> interfaceC83974a20, InterfaceC83974a<RouterBucketingUtil> interfaceC83974a21, InterfaceC83974a<BranchUtil> interfaceC83974a22, InterfaceC83974a<AppStartupTelemetry> interfaceC83974a23, InterfaceC83974a<SplashScreenLaunchListener> interfaceC83974a24, InterfaceC83974a<AppLaunchTypeEvaluator> interfaceC83974a25, InterfaceC83974a<AppUpgradeSessionStore> interfaceC83974a26, InterfaceC83974a<UniversalOnboardingPrefetchHandler> interfaceC83974a27) {
        return new RouterActivityViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27);
    }

    public static RouterActivityViewModelImpl newInstance(AuthRefreshManager authRefreshManager, IUserStateManager iUserStateManager, SharedPreferences sharedPreferences, AppInitializerChecker appInitializerChecker, SystemEventLogger systemEventLogger, AnalyticsServiceUtils analyticsServiceUtils, OneKeyUser oneKeyUser, GdprConsentManager gdprConsentManager, RAFProvider rAFProvider, IncentivesProvider incentivesProvider, AuthRefresher authRefresher, CookieCleanupManager cookieCleanupManager, WebkitCookieStoreTelemetry webkitCookieStoreTelemetry, ComparePeekManager comparePeekManager, BexTraceProvider bexTraceProvider, RouterResourceProvider routerResourceProvider, SplashScreenVisibilityManagerInt splashScreenVisibilityManagerInt, TnlSDKInitializationStateHolder tnlSDKInitializationStateHolder, UserSessionCounter userSessionCounter, MarketingDeepLinkData marketingDeepLinkData, RouterBucketingUtil routerBucketingUtil, BranchUtil branchUtil, AppStartupTelemetry appStartupTelemetry, SplashScreenLaunchListener splashScreenLaunchListener, AppLaunchTypeEvaluator appLaunchTypeEvaluator, AppUpgradeSessionStore appUpgradeSessionStore, UniversalOnboardingPrefetchHandler universalOnboardingPrefetchHandler) {
        return new RouterActivityViewModelImpl(authRefreshManager, iUserStateManager, sharedPreferences, appInitializerChecker, systemEventLogger, analyticsServiceUtils, oneKeyUser, gdprConsentManager, rAFProvider, incentivesProvider, authRefresher, cookieCleanupManager, webkitCookieStoreTelemetry, comparePeekManager, bexTraceProvider, routerResourceProvider, splashScreenVisibilityManagerInt, tnlSDKInitializationStateHolder, userSessionCounter, marketingDeepLinkData, routerBucketingUtil, branchUtil, appStartupTelemetry, splashScreenLaunchListener, appLaunchTypeEvaluator, appUpgradeSessionStore, universalOnboardingPrefetchHandler);
    }

    @Override // xt3.InterfaceC83974a
    public RouterActivityViewModelImpl get() {
        return newInstance(this.authRefreshManagerProvider.get(), this.userStateManagerProvider.get(), this.sharedPreferencesProvider.get(), this.appInitializerCheckerProvider.get(), this.systemEventLoggerProvider.get(), this.analyticsUtilsProvider.get(), this.oneKeyUserProvider.get(), this.gdprConsentManagerProvider.get(), this.rafProvider.get(), this.incentivesProvider.get(), this.authRefresherProvider.get(), this.cookieCleanupManagerProvider.get(), this.cookieTelemetryProvider.get(), this.comparePeekManagerProvider.get(), this.traceProvider.get(), this.resourceProvider.get(), this.splashScreenVisibilityManagerIntProvider.get(), this.tnlSDKInitializationStateHolderProvider.get(), this.userSessionCounterProvider.get(), this.marketingDeepLinkDataProvider.get(), this.bucketingUtilProvider.get(), this.branchUtilProvider.get(), this.appStartupTelemetryProvider.get(), this.splashScreenLaunchListenerProvider.get(), this.appLaunchTypeEvaluatorProvider.get(), this.appUpgradeSessionStoreProvider.get(), this.onboardingPrefetchHandlerProvider.get());
    }
}
