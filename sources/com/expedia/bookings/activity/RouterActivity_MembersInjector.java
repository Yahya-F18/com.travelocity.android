package com.expedia.bookings.activity;

import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.interfaces.ButtonMerchantProvider;
import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.AppLaunchCounter;
import com.expedia.bookings.utils.TrackingUtils;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.expedia.p148vm.RouterActivityViewModel;
import com.expedia.search.utils.SearchFormParamsManager;
import com.expedia.util.BranchUtil;
import com.expedia.util.RouterBucketingUtil;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class RouterActivity_MembersInjector implements InterfaceC53110b<RouterActivity> {
    private final InterfaceC83974a<AppLaunchCounter> appLaunchCounterProvider;
    private final InterfaceC83974a<BranchUtil> branchUtilProvider;
    private final InterfaceC83974a<RouterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<ButtonMerchantProvider> buttonMerchantProvider;
    private final InterfaceC83974a<EGIntentFactory> intentFactoryProvider;
    private final InterfaceC83974a<NavUtilsWrapper> navUtilsWrapperProvider;
    private final InterfaceC83974a<OnboardingController> onboardingControllerProvider;
    private final InterfaceC83974a<SearchFormParamsManager> searchFormParamsManagerProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TrackingUtils> trackingUtilsProvider;
    private final InterfaceC83974a<RouterActivityViewModel> viewModelProvider;

    public RouterActivity_MembersInjector(InterfaceC83974a<EGIntentFactory> interfaceC83974a, InterfaceC83974a<RouterActivityViewModel> interfaceC83974a2, InterfaceC83974a<TrackingUtils> interfaceC83974a3, InterfaceC83974a<AppLaunchCounter> interfaceC83974a4, InterfaceC83974a<ButtonMerchantProvider> interfaceC83974a5, InterfaceC83974a<SignInLauncher> interfaceC83974a6, InterfaceC83974a<BranchUtil> interfaceC83974a7, InterfaceC83974a<BuildConfigProvider> interfaceC83974a8, InterfaceC83974a<SearchFormParamsManager> interfaceC83974a9, InterfaceC83974a<RouterBucketingUtil> interfaceC83974a10, InterfaceC83974a<TnLEvaluator> interfaceC83974a11, InterfaceC83974a<OnboardingController> interfaceC83974a12, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a13) {
        this.intentFactoryProvider = interfaceC83974a;
        this.viewModelProvider = interfaceC83974a2;
        this.trackingUtilsProvider = interfaceC83974a3;
        this.appLaunchCounterProvider = interfaceC83974a4;
        this.buttonMerchantProvider = interfaceC83974a5;
        this.signInLauncherProvider = interfaceC83974a6;
        this.branchUtilProvider = interfaceC83974a7;
        this.buildConfigProvider = interfaceC83974a8;
        this.searchFormParamsManagerProvider = interfaceC83974a9;
        this.bucketingUtilProvider = interfaceC83974a10;
        this.tnLEvaluatorProvider = interfaceC83974a11;
        this.onboardingControllerProvider = interfaceC83974a12;
        this.navUtilsWrapperProvider = interfaceC83974a13;
    }

    public static InterfaceC53110b<RouterActivity> create(InterfaceC83974a<EGIntentFactory> interfaceC83974a, InterfaceC83974a<RouterActivityViewModel> interfaceC83974a2, InterfaceC83974a<TrackingUtils> interfaceC83974a3, InterfaceC83974a<AppLaunchCounter> interfaceC83974a4, InterfaceC83974a<ButtonMerchantProvider> interfaceC83974a5, InterfaceC83974a<SignInLauncher> interfaceC83974a6, InterfaceC83974a<BranchUtil> interfaceC83974a7, InterfaceC83974a<BuildConfigProvider> interfaceC83974a8, InterfaceC83974a<SearchFormParamsManager> interfaceC83974a9, InterfaceC83974a<RouterBucketingUtil> interfaceC83974a10, InterfaceC83974a<TnLEvaluator> interfaceC83974a11, InterfaceC83974a<OnboardingController> interfaceC83974a12, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a13) {
        return new RouterActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13);
    }

    public static void injectAppLaunchCounter(RouterActivity routerActivity, AppLaunchCounter appLaunchCounter) {
        routerActivity.appLaunchCounter = appLaunchCounter;
    }

    public static void injectBranchUtil(RouterActivity routerActivity, BranchUtil branchUtil) {
        routerActivity.branchUtil = branchUtil;
    }

    public static void injectBucketingUtil(RouterActivity routerActivity, RouterBucketingUtil routerBucketingUtil) {
        routerActivity.bucketingUtil = routerBucketingUtil;
    }

    public static void injectBuildConfigProvider(RouterActivity routerActivity, BuildConfigProvider buildConfigProvider) {
        routerActivity.buildConfigProvider = buildConfigProvider;
    }

    public static void injectButtonMerchantProvider(RouterActivity routerActivity, ButtonMerchantProvider buttonMerchantProvider) {
        routerActivity.buttonMerchantProvider = buttonMerchantProvider;
    }

    public static void injectIntentFactory(RouterActivity routerActivity, EGIntentFactory eGIntentFactory) {
        routerActivity.intentFactory = eGIntentFactory;
    }

    public static void injectNavUtilsWrapper(RouterActivity routerActivity, NavUtilsWrapper navUtilsWrapper) {
        routerActivity.navUtilsWrapper = navUtilsWrapper;
    }

    public static void injectOnboardingController(RouterActivity routerActivity, OnboardingController onboardingController) {
        routerActivity.onboardingController = onboardingController;
    }

    public static void injectSearchFormParamsManager(RouterActivity routerActivity, SearchFormParamsManager searchFormParamsManager) {
        routerActivity.searchFormParamsManager = searchFormParamsManager;
    }

    public static void injectSignInLauncher(RouterActivity routerActivity, SignInLauncher signInLauncher) {
        routerActivity.signInLauncher = signInLauncher;
    }

    public static void injectTnLEvaluator(RouterActivity routerActivity, TnLEvaluator tnLEvaluator) {
        routerActivity.tnLEvaluator = tnLEvaluator;
    }

    public static void injectTrackingUtils(RouterActivity routerActivity, TrackingUtils trackingUtils) {
        routerActivity.trackingUtils = trackingUtils;
    }

    public static void injectViewModel(RouterActivity routerActivity, RouterActivityViewModel routerActivityViewModel) {
        routerActivity.viewModel = routerActivityViewModel;
    }

    public void injectMembers(RouterActivity routerActivity) {
        injectIntentFactory(routerActivity, this.intentFactoryProvider.get());
        injectViewModel(routerActivity, this.viewModelProvider.get());
        injectTrackingUtils(routerActivity, this.trackingUtilsProvider.get());
        injectAppLaunchCounter(routerActivity, this.appLaunchCounterProvider.get());
        injectButtonMerchantProvider(routerActivity, this.buttonMerchantProvider.get());
        injectSignInLauncher(routerActivity, this.signInLauncherProvider.get());
        injectBranchUtil(routerActivity, this.branchUtilProvider.get());
        injectBuildConfigProvider(routerActivity, this.buildConfigProvider.get());
        injectSearchFormParamsManager(routerActivity, this.searchFormParamsManagerProvider.get());
        injectBucketingUtil(routerActivity, this.bucketingUtilProvider.get());
        injectTnLEvaluator(routerActivity, this.tnLEvaluatorProvider.get());
        injectOnboardingController(routerActivity, this.onboardingControllerProvider.get());
        injectNavUtilsWrapper(routerActivity, this.navUtilsWrapperProvider.get());
    }
}
