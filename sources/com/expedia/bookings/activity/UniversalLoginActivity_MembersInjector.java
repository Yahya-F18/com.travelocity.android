package com.expedia.bookings.activity;

import androidx.view.C4095g1;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.universallogin.arkose.ArkoseService;
import com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.profile.webview.WebviewBuilderSource;
import com.expedia.universalloginv2.provider.NavigationProvider;
import com.expedia.universalloginv2.provider.UserAuthenticationProvider;
import d23.InterfaceC21207i;
import mr3.InterfaceC53110b;
import t82.C71890g;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class UniversalLoginActivity_MembersInjector implements InterfaceC53110b<UniversalLoginActivity> {
    private final InterfaceC83974a<ArkoseService> arkoseServiceProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> bexApiContextInputProvider;
    private final InterfaceC83974a<CoroutineHelper> coroutineHelperProvider;
    private final InterfaceC83974a<DeepLinkActionHandler> deepLinkActionHandlerProvider;
    private final InterfaceC83974a<NavigationProvider> navigationProvider;
    private final InterfaceC83974a<C71890g> oDPSAuthProvider;
    private final InterfaceC83974a<OnboardingController> onboardingControllerProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<InterfaceC21207i> uLPerformanceTrackerProvider;
    private final InterfaceC83974a<ULNavigationActionHandler> ulNavigationActionHandlerProvider;
    private final InterfaceC83974a<UserAuthenticationProvider> userAuthenticationProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;
    private final InterfaceC83974a<WebviewBuilderSource> webviewBuilderSourceProvider;

    public UniversalLoginActivity_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a2, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a3, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a4, InterfaceC83974a<ULNavigationActionHandler> interfaceC83974a5, InterfaceC83974a<NavigationProvider> interfaceC83974a6, InterfaceC83974a<OnboardingController> interfaceC83974a7, InterfaceC83974a<ArkoseService> interfaceC83974a8, InterfaceC83974a<SystemEventLogger> interfaceC83974a9, InterfaceC83974a<UserAuthenticationProvider> interfaceC83974a10, InterfaceC83974a<InterfaceC21207i> interfaceC83974a11, InterfaceC83974a<TnLEvaluator> interfaceC83974a12, InterfaceC83974a<CoroutineHelper> interfaceC83974a13, InterfaceC83974a<C71890g> interfaceC83974a14) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.deepLinkActionHandlerProvider = interfaceC83974a2;
        this.webviewBuilderSourceProvider = interfaceC83974a3;
        this.bexApiContextInputProvider = interfaceC83974a4;
        this.ulNavigationActionHandlerProvider = interfaceC83974a5;
        this.navigationProvider = interfaceC83974a6;
        this.onboardingControllerProvider = interfaceC83974a7;
        this.arkoseServiceProvider = interfaceC83974a8;
        this.systemEventLoggerProvider = interfaceC83974a9;
        this.userAuthenticationProvider = interfaceC83974a10;
        this.uLPerformanceTrackerProvider = interfaceC83974a11;
        this.tnLEvaluatorProvider = interfaceC83974a12;
        this.coroutineHelperProvider = interfaceC83974a13;
        this.oDPSAuthProvider = interfaceC83974a14;
    }

    public static InterfaceC53110b<UniversalLoginActivity> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a2, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a3, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a4, InterfaceC83974a<ULNavigationActionHandler> interfaceC83974a5, InterfaceC83974a<NavigationProvider> interfaceC83974a6, InterfaceC83974a<OnboardingController> interfaceC83974a7, InterfaceC83974a<ArkoseService> interfaceC83974a8, InterfaceC83974a<SystemEventLogger> interfaceC83974a9, InterfaceC83974a<UserAuthenticationProvider> interfaceC83974a10, InterfaceC83974a<InterfaceC21207i> interfaceC83974a11, InterfaceC83974a<TnLEvaluator> interfaceC83974a12, InterfaceC83974a<CoroutineHelper> interfaceC83974a13, InterfaceC83974a<C71890g> interfaceC83974a14) {
        return new UniversalLoginActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14);
    }

    public static void injectArkoseService(UniversalLoginActivity universalLoginActivity, ArkoseService arkoseService) {
        universalLoginActivity.arkoseService = arkoseService;
    }

    public static void injectBexApiContextInputProvider(UniversalLoginActivity universalLoginActivity, BexApiContextInputProvider bexApiContextInputProvider) {
        universalLoginActivity.bexApiContextInputProvider = bexApiContextInputProvider;
    }

    public static void injectCoroutineHelper(UniversalLoginActivity universalLoginActivity, CoroutineHelper coroutineHelper) {
        universalLoginActivity.coroutineHelper = coroutineHelper;
    }

    public static void injectDeepLinkActionHandler(UniversalLoginActivity universalLoginActivity, DeepLinkActionHandler deepLinkActionHandler) {
        universalLoginActivity.deepLinkActionHandler = deepLinkActionHandler;
    }

    public static void injectNavigationProvider(UniversalLoginActivity universalLoginActivity, NavigationProvider navigationProvider) {
        universalLoginActivity.navigationProvider = navigationProvider;
    }

    public static void injectODPSAuthProvider(UniversalLoginActivity universalLoginActivity, C71890g c71890g) {
        universalLoginActivity.oDPSAuthProvider = c71890g;
    }

    public static void injectOnboardingController(UniversalLoginActivity universalLoginActivity, OnboardingController onboardingController) {
        universalLoginActivity.onboardingController = onboardingController;
    }

    public static void injectSystemEventLogger(UniversalLoginActivity universalLoginActivity, SystemEventLogger systemEventLogger) {
        universalLoginActivity.systemEventLogger = systemEventLogger;
    }

    public static void injectTnLEvaluator(UniversalLoginActivity universalLoginActivity, TnLEvaluator tnLEvaluator) {
        universalLoginActivity.tnLEvaluator = tnLEvaluator;
    }

    public static void injectULPerformanceTrackerProvider(UniversalLoginActivity universalLoginActivity, InterfaceC21207i interfaceC21207i) {
        universalLoginActivity.uLPerformanceTrackerProvider = interfaceC21207i;
    }

    public static void injectUlNavigationActionHandler(UniversalLoginActivity universalLoginActivity, ULNavigationActionHandler uLNavigationActionHandler) {
        universalLoginActivity.ulNavigationActionHandler = uLNavigationActionHandler;
    }

    public static void injectUserAuthenticationProvider(UniversalLoginActivity universalLoginActivity, UserAuthenticationProvider userAuthenticationProvider) {
        universalLoginActivity.userAuthenticationProvider = userAuthenticationProvider;
    }

    public static void injectViewModelFactory(UniversalLoginActivity universalLoginActivity, C4095g1.c cVar) {
        universalLoginActivity.viewModelFactory = cVar;
    }

    public static void injectWebviewBuilderSource(UniversalLoginActivity universalLoginActivity, WebviewBuilderSource webviewBuilderSource) {
        universalLoginActivity.webviewBuilderSource = webviewBuilderSource;
    }

    public void injectMembers(UniversalLoginActivity universalLoginActivity) {
        injectViewModelFactory(universalLoginActivity, this.viewModelFactoryProvider.get());
        injectDeepLinkActionHandler(universalLoginActivity, this.deepLinkActionHandlerProvider.get());
        injectWebviewBuilderSource(universalLoginActivity, this.webviewBuilderSourceProvider.get());
        injectBexApiContextInputProvider(universalLoginActivity, this.bexApiContextInputProvider.get());
        injectUlNavigationActionHandler(universalLoginActivity, this.ulNavigationActionHandlerProvider.get());
        injectNavigationProvider(universalLoginActivity, this.navigationProvider.get());
        injectOnboardingController(universalLoginActivity, this.onboardingControllerProvider.get());
        injectArkoseService(universalLoginActivity, this.arkoseServiceProvider.get());
        injectSystemEventLogger(universalLoginActivity, this.systemEventLoggerProvider.get());
        injectUserAuthenticationProvider(universalLoginActivity, this.userAuthenticationProvider.get());
        injectULPerformanceTrackerProvider(universalLoginActivity, this.uLPerformanceTrackerProvider.get());
        injectTnLEvaluator(universalLoginActivity, this.tnLEvaluatorProvider.get());
        injectCoroutineHelper(universalLoginActivity, this.coroutineHelperProvider.get());
        injectODPSAuthProvider(universalLoginActivity, this.oDPSAuthProvider.get());
    }
}
