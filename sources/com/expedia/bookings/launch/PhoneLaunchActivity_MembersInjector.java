package com.expedia.bookings.launch;

import android.net.ConnectivityManager;
import androidx.view.C4095g1;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragmentFactory;
import com.expedia.bookings.androidcommon.fragments.UserReviewRatingDialogFragmentFactory;
import com.expedia.bookings.androidcommon.inappreview.InAppReviewFactory;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.ChatBotWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.SettingUtilsWrapper;
import com.expedia.bookings.androidcommon.utils.SnackbarProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import com.expedia.bookings.launch.chatbot.ChatBotUrlDialogFragmentFactory;
import com.expedia.bookings.launch.directword.DirectWordLauncher;
import com.expedia.bookings.launch.geosoftprompt.GeoSoftPromptFlags;
import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefresher;
import com.expedia.bookings.sdui.navigation.TripsRouter;
import com.expedia.bookings.tracking.AccountLoyaltySectionNewTracking;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.google.android.material.tabs.TabLayout;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class PhoneLaunchActivity_MembersInjector implements InterfaceC53110b<PhoneLaunchActivity> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<AffiliateTokenSource> affiliateTokenSourceProvider;
    private final InterfaceC83974a<BadgeHelper> badgeHelperProvider;
    private final InterfaceC83974a<BlockingBannerDialogFragmentFactory> blockingBannerDialogFragmentFactoryProvider;
    private final InterfaceC83974a<HomeScreenBottomNavHelper> bottomNavHelperProvider;
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<ChatBotUrlDialogFragmentFactory> chatBotUrlDialogFragmentFactoryProvider;
    private final InterfaceC83974a<ChatBotWebViewLauncher> chatBotWebViewLauncherProvider;
    private final InterfaceC83974a<ConnectivityManager> connectivityManagerProvider;
    private final InterfaceC83974a<DirectWordLauncher> directWordLauncherProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<GeoSoftPromptFlags> geoSoftPromptFlagsProvider;
    private final InterfaceC83974a<InAppReviewFactory> inAppReviewFactoryProvider;
    private final InterfaceC83974a<LocationProvider> locationProvider;
    private final InterfaceC83974a<ConnectivityManager.NetworkCallback> networkCallbackProvider;
    private final InterfaceC83974a<NetworkConnectivity> networkConnectivityProvider;
    private final InterfaceC83974a<OnboardingController> onboardingControllerProvider;
    private final InterfaceC83974a<IUserStateManager> p0Provider;
    private final InterfaceC83974a<AccountLoyaltySectionNewTracking> p0Provider2;
    private final InterfaceC83974a<SettingUtilsWrapper> settingUtilsWrapperProvider;
    private final InterfaceC83974a<IShareUtils> shareUtilProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<SnackbarProvider> snackbarProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TabLayout.InterfaceC19043d> tabSelectedListenerProvider;
    private final InterfaceC83974a<TripsRouter> tripsRouterProvider;
    private final InterfaceC83974a<ITripsTracking> tripsTrackingProvider;
    private final InterfaceC83974a<UniversalProfileContextProvider> upContextProvider;
    private final InterfaceC83974a<IUserAccountRefresher> userAccountRefresherProvider;
    private final InterfaceC83974a<UserReviewRatingDialogFragmentFactory> userReviewRatingDialogFragmentFactoryProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public PhoneLaunchActivity_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<ITripsTracking> interfaceC83974a2, InterfaceC83974a<ChatBotWebViewLauncher> interfaceC83974a3, InterfaceC83974a<InAppReviewFactory> interfaceC83974a4, InterfaceC83974a<TripsRouter> interfaceC83974a5, InterfaceC83974a<ChatBotUrlDialogFragmentFactory> interfaceC83974a6, InterfaceC83974a<UserReviewRatingDialogFragmentFactory> interfaceC83974a7, InterfaceC83974a<BlockingBannerDialogFragmentFactory> interfaceC83974a8, InterfaceC83974a<TabLayout.InterfaceC19043d> interfaceC83974a9, InterfaceC83974a<SnackbarProvider> interfaceC83974a10, InterfaceC83974a<SignInLauncher> interfaceC83974a11, InterfaceC83974a<ABTestEvaluator> interfaceC83974a12, InterfaceC83974a<FeatureSource> interfaceC83974a13, InterfaceC83974a<HomeScreenBottomNavHelper> interfaceC83974a14, InterfaceC83974a<IUserAccountRefresher> interfaceC83974a15, InterfaceC83974a<ConnectivityManager> interfaceC83974a16, InterfaceC83974a<ConnectivityManager.NetworkCallback> interfaceC83974a17, InterfaceC83974a<LocationProvider> interfaceC83974a18, InterfaceC83974a<StringSource> interfaceC83974a19, InterfaceC83974a<BrandNameSource> interfaceC83974a20, InterfaceC83974a<DirectWordLauncher> interfaceC83974a21, InterfaceC83974a<BadgeHelper> interfaceC83974a22, InterfaceC83974a<IShareUtils> interfaceC83974a23, InterfaceC83974a<GeoSoftPromptFlags> interfaceC83974a24, InterfaceC83974a<AffiliateTokenSource> interfaceC83974a25, InterfaceC83974a<SettingUtilsWrapper> interfaceC83974a26, InterfaceC83974a<OnboardingController> interfaceC83974a27, InterfaceC83974a<NetworkConnectivity> interfaceC83974a28, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a29, InterfaceC83974a<IUserStateManager> interfaceC83974a30, InterfaceC83974a<AccountLoyaltySectionNewTracking> interfaceC83974a31) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.tripsTrackingProvider = interfaceC83974a2;
        this.chatBotWebViewLauncherProvider = interfaceC83974a3;
        this.inAppReviewFactoryProvider = interfaceC83974a4;
        this.tripsRouterProvider = interfaceC83974a5;
        this.chatBotUrlDialogFragmentFactoryProvider = interfaceC83974a6;
        this.userReviewRatingDialogFragmentFactoryProvider = interfaceC83974a7;
        this.blockingBannerDialogFragmentFactoryProvider = interfaceC83974a8;
        this.tabSelectedListenerProvider = interfaceC83974a9;
        this.snackbarProvider = interfaceC83974a10;
        this.signInLauncherProvider = interfaceC83974a11;
        this.abTestEvaluatorProvider = interfaceC83974a12;
        this.featureSourceProvider = interfaceC83974a13;
        this.bottomNavHelperProvider = interfaceC83974a14;
        this.userAccountRefresherProvider = interfaceC83974a15;
        this.connectivityManagerProvider = interfaceC83974a16;
        this.networkCallbackProvider = interfaceC83974a17;
        this.locationProvider = interfaceC83974a18;
        this.stringSourceProvider = interfaceC83974a19;
        this.brandNameSourceProvider = interfaceC83974a20;
        this.directWordLauncherProvider = interfaceC83974a21;
        this.badgeHelperProvider = interfaceC83974a22;
        this.shareUtilProvider = interfaceC83974a23;
        this.geoSoftPromptFlagsProvider = interfaceC83974a24;
        this.affiliateTokenSourceProvider = interfaceC83974a25;
        this.settingUtilsWrapperProvider = interfaceC83974a26;
        this.onboardingControllerProvider = interfaceC83974a27;
        this.networkConnectivityProvider = interfaceC83974a28;
        this.upContextProvider = interfaceC83974a29;
        this.p0Provider = interfaceC83974a30;
        this.p0Provider2 = interfaceC83974a31;
    }

    public static InterfaceC53110b<PhoneLaunchActivity> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<ITripsTracking> interfaceC83974a2, InterfaceC83974a<ChatBotWebViewLauncher> interfaceC83974a3, InterfaceC83974a<InAppReviewFactory> interfaceC83974a4, InterfaceC83974a<TripsRouter> interfaceC83974a5, InterfaceC83974a<ChatBotUrlDialogFragmentFactory> interfaceC83974a6, InterfaceC83974a<UserReviewRatingDialogFragmentFactory> interfaceC83974a7, InterfaceC83974a<BlockingBannerDialogFragmentFactory> interfaceC83974a8, InterfaceC83974a<TabLayout.InterfaceC19043d> interfaceC83974a9, InterfaceC83974a<SnackbarProvider> interfaceC83974a10, InterfaceC83974a<SignInLauncher> interfaceC83974a11, InterfaceC83974a<ABTestEvaluator> interfaceC83974a12, InterfaceC83974a<FeatureSource> interfaceC83974a13, InterfaceC83974a<HomeScreenBottomNavHelper> interfaceC83974a14, InterfaceC83974a<IUserAccountRefresher> interfaceC83974a15, InterfaceC83974a<ConnectivityManager> interfaceC83974a16, InterfaceC83974a<ConnectivityManager.NetworkCallback> interfaceC83974a17, InterfaceC83974a<LocationProvider> interfaceC83974a18, InterfaceC83974a<StringSource> interfaceC83974a19, InterfaceC83974a<BrandNameSource> interfaceC83974a20, InterfaceC83974a<DirectWordLauncher> interfaceC83974a21, InterfaceC83974a<BadgeHelper> interfaceC83974a22, InterfaceC83974a<IShareUtils> interfaceC83974a23, InterfaceC83974a<GeoSoftPromptFlags> interfaceC83974a24, InterfaceC83974a<AffiliateTokenSource> interfaceC83974a25, InterfaceC83974a<SettingUtilsWrapper> interfaceC83974a26, InterfaceC83974a<OnboardingController> interfaceC83974a27, InterfaceC83974a<NetworkConnectivity> interfaceC83974a28, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a29, InterfaceC83974a<IUserStateManager> interfaceC83974a30, InterfaceC83974a<AccountLoyaltySectionNewTracking> interfaceC83974a31) {
        return new PhoneLaunchActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29, interfaceC83974a30, interfaceC83974a31);
    }

    public static void injectAbTestEvaluator(PhoneLaunchActivity phoneLaunchActivity, ABTestEvaluator aBTestEvaluator) {
        phoneLaunchActivity.abTestEvaluator = aBTestEvaluator;
    }

    public static void injectAffiliateTokenSource(PhoneLaunchActivity phoneLaunchActivity, AffiliateTokenSource affiliateTokenSource) {
        phoneLaunchActivity.affiliateTokenSource = affiliateTokenSource;
    }

    public static void injectBadgeHelper(PhoneLaunchActivity phoneLaunchActivity, BadgeHelper badgeHelper) {
        phoneLaunchActivity.badgeHelper = badgeHelper;
    }

    public static void injectBlockingBannerDialogFragmentFactory(PhoneLaunchActivity phoneLaunchActivity, BlockingBannerDialogFragmentFactory blockingBannerDialogFragmentFactory) {
        phoneLaunchActivity.blockingBannerDialogFragmentFactory = blockingBannerDialogFragmentFactory;
    }

    public static void injectBottomNavHelper(PhoneLaunchActivity phoneLaunchActivity, HomeScreenBottomNavHelper homeScreenBottomNavHelper) {
        phoneLaunchActivity.bottomNavHelper = homeScreenBottomNavHelper;
    }

    public static void injectBrandNameSource(PhoneLaunchActivity phoneLaunchActivity, BrandNameSource brandNameSource) {
        phoneLaunchActivity.brandNameSource = brandNameSource;
    }

    public static void injectChatBotUrlDialogFragmentFactory(PhoneLaunchActivity phoneLaunchActivity, ChatBotUrlDialogFragmentFactory chatBotUrlDialogFragmentFactory) {
        phoneLaunchActivity.chatBotUrlDialogFragmentFactory = chatBotUrlDialogFragmentFactory;
    }

    public static void injectChatBotWebViewLauncher(PhoneLaunchActivity phoneLaunchActivity, ChatBotWebViewLauncher chatBotWebViewLauncher) {
        phoneLaunchActivity.chatBotWebViewLauncher = chatBotWebViewLauncher;
    }

    public static void injectConnectivityManager(PhoneLaunchActivity phoneLaunchActivity, ConnectivityManager connectivityManager) {
        phoneLaunchActivity.connectivityManager = connectivityManager;
    }

    public static void injectDirectWordLauncher(PhoneLaunchActivity phoneLaunchActivity, DirectWordLauncher directWordLauncher) {
        phoneLaunchActivity.directWordLauncher = directWordLauncher;
    }

    public static void injectFeatureSource(PhoneLaunchActivity phoneLaunchActivity, FeatureSource featureSource) {
        phoneLaunchActivity.featureSource = featureSource;
    }

    public static void injectGeoSoftPromptFlags(PhoneLaunchActivity phoneLaunchActivity, GeoSoftPromptFlags geoSoftPromptFlags) {
        phoneLaunchActivity.geoSoftPromptFlags = geoSoftPromptFlags;
    }

    public static void injectInAppReviewFactory(PhoneLaunchActivity phoneLaunchActivity, InAppReviewFactory inAppReviewFactory) {
        phoneLaunchActivity.inAppReviewFactory = inAppReviewFactory;
    }

    public static void injectLocationProvider(PhoneLaunchActivity phoneLaunchActivity, LocationProvider locationProvider) {
        phoneLaunchActivity.locationProvider = locationProvider;
    }

    public static void injectNetworkCallback(PhoneLaunchActivity phoneLaunchActivity, ConnectivityManager.NetworkCallback networkCallback) {
        phoneLaunchActivity.networkCallback = networkCallback;
    }

    public static void injectNetworkConnectivity(PhoneLaunchActivity phoneLaunchActivity, NetworkConnectivity networkConnectivity) {
        phoneLaunchActivity.networkConnectivity = networkConnectivity;
    }

    public static void injectOnboardingController(PhoneLaunchActivity phoneLaunchActivity, OnboardingController onboardingController) {
        phoneLaunchActivity.onboardingController = onboardingController;
    }

    public static void injectSetAccountLoyaltySectionTracking(PhoneLaunchActivity phoneLaunchActivity, AccountLoyaltySectionNewTracking accountLoyaltySectionNewTracking) {
        phoneLaunchActivity.setAccountLoyaltySectionTracking(accountLoyaltySectionNewTracking);
    }

    public static void injectSetUserStateManager(PhoneLaunchActivity phoneLaunchActivity, IUserStateManager iUserStateManager) {
        phoneLaunchActivity.setUserStateManager(iUserStateManager);
    }

    public static void injectSettingUtilsWrapper(PhoneLaunchActivity phoneLaunchActivity, SettingUtilsWrapper settingUtilsWrapper) {
        phoneLaunchActivity.settingUtilsWrapper = settingUtilsWrapper;
    }

    public static void injectShareUtil(PhoneLaunchActivity phoneLaunchActivity, IShareUtils iShareUtils) {
        phoneLaunchActivity.shareUtil = iShareUtils;
    }

    public static void injectSignInLauncher(PhoneLaunchActivity phoneLaunchActivity, SignInLauncher signInLauncher) {
        phoneLaunchActivity.signInLauncher = signInLauncher;
    }

    public static void injectSnackbarProvider(PhoneLaunchActivity phoneLaunchActivity, SnackbarProvider snackbarProvider) {
        phoneLaunchActivity.snackbarProvider = snackbarProvider;
    }

    public static void injectStringSource(PhoneLaunchActivity phoneLaunchActivity, StringSource stringSource) {
        phoneLaunchActivity.stringSource = stringSource;
    }

    public static void injectTabSelectedListener(PhoneLaunchActivity phoneLaunchActivity, TabLayout.InterfaceC19043d interfaceC19043d) {
        phoneLaunchActivity.tabSelectedListener = interfaceC19043d;
    }

    public static void injectTripsRouter(PhoneLaunchActivity phoneLaunchActivity, TripsRouter tripsRouter) {
        phoneLaunchActivity.tripsRouter = tripsRouter;
    }

    public static void injectTripsTracking(PhoneLaunchActivity phoneLaunchActivity, ITripsTracking iTripsTracking) {
        phoneLaunchActivity.tripsTracking = iTripsTracking;
    }

    public static void injectUpContextProvider(PhoneLaunchActivity phoneLaunchActivity, UniversalProfileContextProvider universalProfileContextProvider) {
        phoneLaunchActivity.upContextProvider = universalProfileContextProvider;
    }

    public static void injectUserAccountRefresher(PhoneLaunchActivity phoneLaunchActivity, IUserAccountRefresher iUserAccountRefresher) {
        phoneLaunchActivity.userAccountRefresher = iUserAccountRefresher;
    }

    public static void injectUserReviewRatingDialogFragmentFactory(PhoneLaunchActivity phoneLaunchActivity, UserReviewRatingDialogFragmentFactory userReviewRatingDialogFragmentFactory) {
        phoneLaunchActivity.userReviewRatingDialogFragmentFactory = userReviewRatingDialogFragmentFactory;
    }

    public static void injectViewModelFactory(PhoneLaunchActivity phoneLaunchActivity, C4095g1.c cVar) {
        phoneLaunchActivity.viewModelFactory = cVar;
    }

    public void injectMembers(PhoneLaunchActivity phoneLaunchActivity) {
        injectViewModelFactory(phoneLaunchActivity, this.viewModelFactoryProvider.get());
        injectTripsTracking(phoneLaunchActivity, this.tripsTrackingProvider.get());
        injectChatBotWebViewLauncher(phoneLaunchActivity, this.chatBotWebViewLauncherProvider.get());
        injectInAppReviewFactory(phoneLaunchActivity, this.inAppReviewFactoryProvider.get());
        injectTripsRouter(phoneLaunchActivity, this.tripsRouterProvider.get());
        injectChatBotUrlDialogFragmentFactory(phoneLaunchActivity, this.chatBotUrlDialogFragmentFactoryProvider.get());
        injectUserReviewRatingDialogFragmentFactory(phoneLaunchActivity, this.userReviewRatingDialogFragmentFactoryProvider.get());
        injectBlockingBannerDialogFragmentFactory(phoneLaunchActivity, this.blockingBannerDialogFragmentFactoryProvider.get());
        injectTabSelectedListener(phoneLaunchActivity, this.tabSelectedListenerProvider.get());
        injectSnackbarProvider(phoneLaunchActivity, this.snackbarProvider.get());
        injectSignInLauncher(phoneLaunchActivity, this.signInLauncherProvider.get());
        injectAbTestEvaluator(phoneLaunchActivity, this.abTestEvaluatorProvider.get());
        injectFeatureSource(phoneLaunchActivity, this.featureSourceProvider.get());
        injectBottomNavHelper(phoneLaunchActivity, this.bottomNavHelperProvider.get());
        injectUserAccountRefresher(phoneLaunchActivity, this.userAccountRefresherProvider.get());
        injectConnectivityManager(phoneLaunchActivity, this.connectivityManagerProvider.get());
        injectNetworkCallback(phoneLaunchActivity, this.networkCallbackProvider.get());
        injectLocationProvider(phoneLaunchActivity, this.locationProvider.get());
        injectStringSource(phoneLaunchActivity, this.stringSourceProvider.get());
        injectBrandNameSource(phoneLaunchActivity, this.brandNameSourceProvider.get());
        injectDirectWordLauncher(phoneLaunchActivity, this.directWordLauncherProvider.get());
        injectBadgeHelper(phoneLaunchActivity, this.badgeHelperProvider.get());
        injectShareUtil(phoneLaunchActivity, this.shareUtilProvider.get());
        injectGeoSoftPromptFlags(phoneLaunchActivity, this.geoSoftPromptFlagsProvider.get());
        injectAffiliateTokenSource(phoneLaunchActivity, this.affiliateTokenSourceProvider.get());
        injectSettingUtilsWrapper(phoneLaunchActivity, this.settingUtilsWrapperProvider.get());
        injectOnboardingController(phoneLaunchActivity, this.onboardingControllerProvider.get());
        injectNetworkConnectivity(phoneLaunchActivity, this.networkConnectivityProvider.get());
        injectUpContextProvider(phoneLaunchActivity, this.upContextProvider.get());
        injectSetUserStateManager(phoneLaunchActivity, this.p0Provider.get());
        injectSetAccountLoyaltySectionTracking(phoneLaunchActivity, this.p0Provider2.get());
    }
}
