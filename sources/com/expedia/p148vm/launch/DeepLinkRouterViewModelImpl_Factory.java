package com.expedia.p148vm.launch;

import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.appsflyer.AppsFlyerDeepLinkSource;
import com.expedia.analytics.appsflyer.AppsFlyerInitializer;
import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.bookings.androidcommon.abacus.AbacusAndFeatureConfigDownloader;
import com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager;
import com.expedia.bookings.appstartup.AppStartupDeeplinkHandler;
import com.expedia.bookings.loyalty.OneKeyUser;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.BrandNameProvider;
import com.expedia.bookings.utils.TrackingUtils;
import com.expedia.p148vm.AuthRefresher;
import com.expedia.util.AppInitializerChecker;
import com.expedia.util.BranchUtil;
import com.expedia.util.RouterBucketingUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DeepLinkRouterViewModelImpl_Factory implements InterfaceC86007c<DeepLinkRouterViewModelImpl> {
    private final InterfaceC83974a<AbacusAndFeatureConfigDownloader> abacusAndFeatureConfigDownloaderProvider;
    private final InterfaceC83974a<AppStartupDeeplinkHandler> appStartupDeeplinkHandlerProvider;
    private final InterfaceC83974a<AppsFlyerDeepLinkSource> appsFlyerDeeplinkSourceProvider;
    private final InterfaceC83974a<AppsFlyerInitializer> appsFlyerInitializerProvider;
    private final InterfaceC83974a<AuthRefresher> authRefresherProvider;
    private final InterfaceC83974a<BranchUtil> branchUtilProvider;
    private final InterfaceC83974a<BrandNameProvider> brandNameProvider;
    private final InterfaceC83974a<RouterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<DeepLinkHandler> deeplinkHandlerProvider;
    private final InterfaceC83974a<GdprConsentManager> gdprConsentManagerProvider;
    private final InterfaceC83974a<AppInitializerChecker> initializerCheckerProvider;
    private final InterfaceC83974a<SystemEventLogger> loggerProvider;
    private final InterfaceC83974a<OneKeyUser> oneKeyUserProvider;
    private final InterfaceC83974a<PlatformEntryDataCollector> platformEntryDataCollectorProvider;
    private final InterfaceC83974a<TrackingUtils> trackingUtilsProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public DeepLinkRouterViewModelImpl_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<AbacusAndFeatureConfigDownloader> interfaceC83974a2, InterfaceC83974a<TrackingUtils> interfaceC83974a3, InterfaceC83974a<DeepLinkHandler> interfaceC83974a4, InterfaceC83974a<AppInitializerChecker> interfaceC83974a5, InterfaceC83974a<AuthRefresher> interfaceC83974a6, InterfaceC83974a<SystemEventLogger> interfaceC83974a7, InterfaceC83974a<BranchUtil> interfaceC83974a8, InterfaceC83974a<OneKeyUser> interfaceC83974a9, InterfaceC83974a<GdprConsentManager> interfaceC83974a10, InterfaceC83974a<PlatformEntryDataCollector> interfaceC83974a11, InterfaceC83974a<BrandNameProvider> interfaceC83974a12, InterfaceC83974a<RouterBucketingUtil> interfaceC83974a13, InterfaceC83974a<AppsFlyerDeepLinkSource> interfaceC83974a14, InterfaceC83974a<AppStartupDeeplinkHandler> interfaceC83974a15, InterfaceC83974a<AppsFlyerInitializer> interfaceC83974a16) {
        this.userStateManagerProvider = interfaceC83974a;
        this.abacusAndFeatureConfigDownloaderProvider = interfaceC83974a2;
        this.trackingUtilsProvider = interfaceC83974a3;
        this.deeplinkHandlerProvider = interfaceC83974a4;
        this.initializerCheckerProvider = interfaceC83974a5;
        this.authRefresherProvider = interfaceC83974a6;
        this.loggerProvider = interfaceC83974a7;
        this.branchUtilProvider = interfaceC83974a8;
        this.oneKeyUserProvider = interfaceC83974a9;
        this.gdprConsentManagerProvider = interfaceC83974a10;
        this.platformEntryDataCollectorProvider = interfaceC83974a11;
        this.brandNameProvider = interfaceC83974a12;
        this.bucketingUtilProvider = interfaceC83974a13;
        this.appsFlyerDeeplinkSourceProvider = interfaceC83974a14;
        this.appStartupDeeplinkHandlerProvider = interfaceC83974a15;
        this.appsFlyerInitializerProvider = interfaceC83974a16;
    }

    public static DeepLinkRouterViewModelImpl_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<AbacusAndFeatureConfigDownloader> interfaceC83974a2, InterfaceC83974a<TrackingUtils> interfaceC83974a3, InterfaceC83974a<DeepLinkHandler> interfaceC83974a4, InterfaceC83974a<AppInitializerChecker> interfaceC83974a5, InterfaceC83974a<AuthRefresher> interfaceC83974a6, InterfaceC83974a<SystemEventLogger> interfaceC83974a7, InterfaceC83974a<BranchUtil> interfaceC83974a8, InterfaceC83974a<OneKeyUser> interfaceC83974a9, InterfaceC83974a<GdprConsentManager> interfaceC83974a10, InterfaceC83974a<PlatformEntryDataCollector> interfaceC83974a11, InterfaceC83974a<BrandNameProvider> interfaceC83974a12, InterfaceC83974a<RouterBucketingUtil> interfaceC83974a13, InterfaceC83974a<AppsFlyerDeepLinkSource> interfaceC83974a14, InterfaceC83974a<AppStartupDeeplinkHandler> interfaceC83974a15, InterfaceC83974a<AppsFlyerInitializer> interfaceC83974a16) {
        return new DeepLinkRouterViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16);
    }

    public static DeepLinkRouterViewModelImpl newInstance(IUserStateManager iUserStateManager, AbacusAndFeatureConfigDownloader abacusAndFeatureConfigDownloader, TrackingUtils trackingUtils, DeepLinkHandler deepLinkHandler, AppInitializerChecker appInitializerChecker, AuthRefresher authRefresher, SystemEventLogger systemEventLogger, BranchUtil branchUtil, OneKeyUser oneKeyUser, GdprConsentManager gdprConsentManager, PlatformEntryDataCollector platformEntryDataCollector, BrandNameProvider brandNameProvider, RouterBucketingUtil routerBucketingUtil, AppsFlyerDeepLinkSource appsFlyerDeepLinkSource, AppStartupDeeplinkHandler appStartupDeeplinkHandler, AppsFlyerInitializer appsFlyerInitializer) {
        return new DeepLinkRouterViewModelImpl(iUserStateManager, abacusAndFeatureConfigDownloader, trackingUtils, deepLinkHandler, appInitializerChecker, authRefresher, systemEventLogger, branchUtil, oneKeyUser, gdprConsentManager, platformEntryDataCollector, brandNameProvider, routerBucketingUtil, appsFlyerDeepLinkSource, appStartupDeeplinkHandler, appsFlyerInitializer);
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkRouterViewModelImpl get() {
        return newInstance(this.userStateManagerProvider.get(), this.abacusAndFeatureConfigDownloaderProvider.get(), this.trackingUtilsProvider.get(), this.deeplinkHandlerProvider.get(), this.initializerCheckerProvider.get(), this.authRefresherProvider.get(), this.loggerProvider.get(), this.branchUtilProvider.get(), this.oneKeyUserProvider.get(), this.gdprConsentManagerProvider.get(), this.platformEntryDataCollectorProvider.get(), this.brandNameProvider.get(), this.bucketingUtilProvider.get(), this.appsFlyerDeeplinkSourceProvider.get(), this.appStartupDeeplinkHandlerProvider.get(), this.appsFlyerInitializerProvider.get());
    }
}
