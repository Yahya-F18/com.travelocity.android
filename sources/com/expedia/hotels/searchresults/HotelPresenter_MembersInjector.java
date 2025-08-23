package com.expedia.hotels.searchresults;

import com.expedia.account.user.IUserStateManager;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import com.expedia.hotels.checkout.HotelWebCheckoutViewViewModel;
import com.expedia.hotels.infosite.HotelDetailPresenterViewModel;
import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel;
import com.expedia.hotels.infosite.details.duetSurvey.ToolbarDuetSurveyImpl;
import com.expedia.hotels.infosite.details.map.BaseHotelMapViewModel;
import com.expedia.hotels.main.HotelPresenterViewModel;
import com.expedia.hotels.searchresults.tracking.RecentActivitiesAnalyticsHandler;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.hotels.utils.HotelEventsUtil;
import com.expedia.hotels.utils.HotelExposureInputs;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import com.p063eg.checkout.C8905a;
import mr3.InterfaceC53110b;
import nk0.C55361h;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;

/* loaded from: classes5.dex */
public final class HotelPresenter_MembersInjector implements InterfaceC53110b<HotelPresenter> {
    private final InterfaceC83974a<FeatureSource> p0Provider;
    private final InterfaceC83974a<ABTestEvaluator> p0Provider10;
    private final InterfaceC83974a<InterfaceC84103o0> p0Provider11;
    private final InterfaceC83974a<ScreenshotSharingProviderConfirmation> p0Provider12;
    private final InterfaceC83974a<ShareBannerProvider> p0Provider13;
    private final InterfaceC83974a<BuildConfigProvider> p0Provider14;
    private final InterfaceC83974a<HotelLauncher> p0Provider15;
    private final InterfaceC83974a<UserLoginStateChangeListener> p0Provider16;
    private final InterfaceC83974a<HotelDetailPresenterViewModel> p0Provider17;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> p0Provider18;
    private final InterfaceC83974a<BrandNameSource> p0Provider19;
    private final InterfaceC83974a<HotelPresenterViewModel> p0Provider2;
    private final InterfaceC83974a<ToolbarDuetSurveyImpl> p0Provider20;
    private final InterfaceC83974a<TripsViewDataHandler> p0Provider21;
    private final InterfaceC83974a<QualtricsSurvey> p0Provider22;
    private final InterfaceC83974a<UserState> p0Provider23;
    private final InterfaceC83974a<BaseHotelDetailViewModel> p0Provider24;
    private final InterfaceC83974a<BaseHotelMapViewModel> p0Provider25;
    private final InterfaceC83974a<HotelTracking> p0Provider26;
    private final InterfaceC83974a<RemoteLogger> p0Provider27;
    private final InterfaceC83974a<WebCheckoutCookieManager> p0Provider28;
    private final InterfaceC83974a<HotelResultsViewModel> p0Provider29;
    private final InterfaceC83974a<HotelWebCheckoutViewViewModel> p0Provider3;
    private final InterfaceC83974a<BexApiContextInputProvider> p0Provider30;
    private final InterfaceC83974a<HotelExposureInputs> p0Provider31;
    private final InterfaceC83974a<IUserStateManager> p0Provider32;
    private final InterfaceC83974a<EGWebViewLauncher> p0Provider33;
    private final InterfaceC83974a<RecentActivitiesAnalyticsHandler> p0Provider34;
    private final InterfaceC83974a<SearchFormHelper> p0Provider35;
    private final InterfaceC83974a<SearchFormLogHelper> p0Provider36;
    private final InterfaceC83974a<WebViewHeaderProvider> p0Provider37;
    private final InterfaceC83974a<IPOSInfoProvider> p0Provider38;
    private final InterfaceC83974a<NonFatalLogger> p0Provider39;
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> p0Provider4;
    private final InterfaceC83974a<HotelEventsUtil> p0Provider40;
    private final InterfaceC83974a<EGMapMemoryLogger> p0Provider41;
    private final InterfaceC83974a<AffiliateTokenSource> p0Provider42;
    private final InterfaceC83974a<ItinCheckoutUtil> p0Provider5;
    private final InterfaceC83974a<TnLEvaluator> p0Provider6;
    private final InterfaceC83974a<C8905a> p0Provider7;
    private final InterfaceC83974a<C55361h> p0Provider8;
    private final InterfaceC83974a<InterfaceC72640c0> p0Provider9;

    public HotelPresenter_MembersInjector(InterfaceC83974a<FeatureSource> interfaceC83974a, InterfaceC83974a<HotelPresenterViewModel> interfaceC83974a2, InterfaceC83974a<HotelWebCheckoutViewViewModel> interfaceC83974a3, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a4, InterfaceC83974a<ItinCheckoutUtil> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6, InterfaceC83974a<C8905a> interfaceC83974a7, InterfaceC83974a<C55361h> interfaceC83974a8, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a9, InterfaceC83974a<ABTestEvaluator> interfaceC83974a10, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a11, InterfaceC83974a<ScreenshotSharingProviderConfirmation> interfaceC83974a12, InterfaceC83974a<ShareBannerProvider> interfaceC83974a13, InterfaceC83974a<BuildConfigProvider> interfaceC83974a14, InterfaceC83974a<HotelLauncher> interfaceC83974a15, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a16, InterfaceC83974a<HotelDetailPresenterViewModel> interfaceC83974a17, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a18, InterfaceC83974a<BrandNameSource> interfaceC83974a19, InterfaceC83974a<ToolbarDuetSurveyImpl> interfaceC83974a20, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a21, InterfaceC83974a<QualtricsSurvey> interfaceC83974a22, InterfaceC83974a<UserState> interfaceC83974a23, InterfaceC83974a<BaseHotelDetailViewModel> interfaceC83974a24, InterfaceC83974a<BaseHotelMapViewModel> interfaceC83974a25, InterfaceC83974a<HotelTracking> interfaceC83974a26, InterfaceC83974a<RemoteLogger> interfaceC83974a27, InterfaceC83974a<WebCheckoutCookieManager> interfaceC83974a28, InterfaceC83974a<HotelResultsViewModel> interfaceC83974a29, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a30, InterfaceC83974a<HotelExposureInputs> interfaceC83974a31, InterfaceC83974a<IUserStateManager> interfaceC83974a32, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a33, InterfaceC83974a<RecentActivitiesAnalyticsHandler> interfaceC83974a34, InterfaceC83974a<SearchFormHelper> interfaceC83974a35, InterfaceC83974a<SearchFormLogHelper> interfaceC83974a36, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a37, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a38, InterfaceC83974a<NonFatalLogger> interfaceC83974a39, InterfaceC83974a<HotelEventsUtil> interfaceC83974a40, InterfaceC83974a<EGMapMemoryLogger> interfaceC83974a41, InterfaceC83974a<AffiliateTokenSource> interfaceC83974a42) {
        this.p0Provider = interfaceC83974a;
        this.p0Provider2 = interfaceC83974a2;
        this.p0Provider3 = interfaceC83974a3;
        this.p0Provider4 = interfaceC83974a4;
        this.p0Provider5 = interfaceC83974a5;
        this.p0Provider6 = interfaceC83974a6;
        this.p0Provider7 = interfaceC83974a7;
        this.p0Provider8 = interfaceC83974a8;
        this.p0Provider9 = interfaceC83974a9;
        this.p0Provider10 = interfaceC83974a10;
        this.p0Provider11 = interfaceC83974a11;
        this.p0Provider12 = interfaceC83974a12;
        this.p0Provider13 = interfaceC83974a13;
        this.p0Provider14 = interfaceC83974a14;
        this.p0Provider15 = interfaceC83974a15;
        this.p0Provider16 = interfaceC83974a16;
        this.p0Provider17 = interfaceC83974a17;
        this.p0Provider18 = interfaceC83974a18;
        this.p0Provider19 = interfaceC83974a19;
        this.p0Provider20 = interfaceC83974a20;
        this.p0Provider21 = interfaceC83974a21;
        this.p0Provider22 = interfaceC83974a22;
        this.p0Provider23 = interfaceC83974a23;
        this.p0Provider24 = interfaceC83974a24;
        this.p0Provider25 = interfaceC83974a25;
        this.p0Provider26 = interfaceC83974a26;
        this.p0Provider27 = interfaceC83974a27;
        this.p0Provider28 = interfaceC83974a28;
        this.p0Provider29 = interfaceC83974a29;
        this.p0Provider30 = interfaceC83974a30;
        this.p0Provider31 = interfaceC83974a31;
        this.p0Provider32 = interfaceC83974a32;
        this.p0Provider33 = interfaceC83974a33;
        this.p0Provider34 = interfaceC83974a34;
        this.p0Provider35 = interfaceC83974a35;
        this.p0Provider36 = interfaceC83974a36;
        this.p0Provider37 = interfaceC83974a37;
        this.p0Provider38 = interfaceC83974a38;
        this.p0Provider39 = interfaceC83974a39;
        this.p0Provider40 = interfaceC83974a40;
        this.p0Provider41 = interfaceC83974a41;
        this.p0Provider42 = interfaceC83974a42;
    }

    public static InterfaceC53110b<HotelPresenter> create(InterfaceC83974a<FeatureSource> interfaceC83974a, InterfaceC83974a<HotelPresenterViewModel> interfaceC83974a2, InterfaceC83974a<HotelWebCheckoutViewViewModel> interfaceC83974a3, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a4, InterfaceC83974a<ItinCheckoutUtil> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6, InterfaceC83974a<C8905a> interfaceC83974a7, InterfaceC83974a<C55361h> interfaceC83974a8, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a9, InterfaceC83974a<ABTestEvaluator> interfaceC83974a10, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a11, InterfaceC83974a<ScreenshotSharingProviderConfirmation> interfaceC83974a12, InterfaceC83974a<ShareBannerProvider> interfaceC83974a13, InterfaceC83974a<BuildConfigProvider> interfaceC83974a14, InterfaceC83974a<HotelLauncher> interfaceC83974a15, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a16, InterfaceC83974a<HotelDetailPresenterViewModel> interfaceC83974a17, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a18, InterfaceC83974a<BrandNameSource> interfaceC83974a19, InterfaceC83974a<ToolbarDuetSurveyImpl> interfaceC83974a20, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a21, InterfaceC83974a<QualtricsSurvey> interfaceC83974a22, InterfaceC83974a<UserState> interfaceC83974a23, InterfaceC83974a<BaseHotelDetailViewModel> interfaceC83974a24, InterfaceC83974a<BaseHotelMapViewModel> interfaceC83974a25, InterfaceC83974a<HotelTracking> interfaceC83974a26, InterfaceC83974a<RemoteLogger> interfaceC83974a27, InterfaceC83974a<WebCheckoutCookieManager> interfaceC83974a28, InterfaceC83974a<HotelResultsViewModel> interfaceC83974a29, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a30, InterfaceC83974a<HotelExposureInputs> interfaceC83974a31, InterfaceC83974a<IUserStateManager> interfaceC83974a32, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a33, InterfaceC83974a<RecentActivitiesAnalyticsHandler> interfaceC83974a34, InterfaceC83974a<SearchFormHelper> interfaceC83974a35, InterfaceC83974a<SearchFormLogHelper> interfaceC83974a36, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a37, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a38, InterfaceC83974a<NonFatalLogger> interfaceC83974a39, InterfaceC83974a<HotelEventsUtil> interfaceC83974a40, InterfaceC83974a<EGMapMemoryLogger> interfaceC83974a41, InterfaceC83974a<AffiliateTokenSource> interfaceC83974a42) {
        return new HotelPresenter_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29, interfaceC83974a30, interfaceC83974a31, interfaceC83974a32, interfaceC83974a33, interfaceC83974a34, interfaceC83974a35, interfaceC83974a36, interfaceC83974a37, interfaceC83974a38, interfaceC83974a39, interfaceC83974a40, interfaceC83974a41, interfaceC83974a42);
    }

    public static void injectSetAbTestEvaluator(HotelPresenter hotelPresenter, ABTestEvaluator aBTestEvaluator) {
        hotelPresenter.setAbTestEvaluator(aBTestEvaluator);
    }

    public static void injectSetAffiliateTokenSource(HotelPresenter hotelPresenter, AffiliateTokenSource affiliateTokenSource) {
        hotelPresenter.setAffiliateTokenSource(affiliateTokenSource);
    }

    public static void injectSetBaseHotelDetailViewModel(HotelPresenter hotelPresenter, BaseHotelDetailViewModel baseHotelDetailViewModel) {
        hotelPresenter.setBaseHotelDetailViewModel(baseHotelDetailViewModel);
    }

    public static void injectSetBrandNameSource(HotelPresenter hotelPresenter, BrandNameSource brandNameSource) {
        hotelPresenter.setBrandNameSource(brandNameSource);
    }

    public static void injectSetBuildConfigProvider(HotelPresenter hotelPresenter, BuildConfigProvider buildConfigProvider) {
        hotelPresenter.setBuildConfigProvider(buildConfigProvider);
    }

    public static void injectSetCheckoutNavigator(HotelPresenter hotelPresenter, C8905a c8905a) {
        hotelPresenter.setCheckoutNavigator(c8905a);
    }

    public static void injectSetContextInputProvider(HotelPresenter hotelPresenter, BexApiContextInputProvider bexApiContextInputProvider) {
        hotelPresenter.setContextInputProvider(bexApiContextInputProvider);
    }

    public static void injectSetCoroutineScope(HotelPresenter hotelPresenter, InterfaceC84103o0 interfaceC84103o0) {
        hotelPresenter.setCoroutineScope(interfaceC84103o0);
    }

    public static void injectSetEgMapMemoryLogger(HotelPresenter hotelPresenter, EGMapMemoryLogger eGMapMemoryLogger) {
        hotelPresenter.setEgMapMemoryLogger(eGMapMemoryLogger);
    }

    public static void injectSetEgWebViewLauncher(HotelPresenter hotelPresenter, EGWebViewLauncher eGWebViewLauncher) {
        hotelPresenter.setEgWebViewLauncher(eGWebViewLauncher);
    }

    public static void injectSetFeatureSource(HotelPresenter hotelPresenter, FeatureSource featureSource) {
        hotelPresenter.setFeatureSource(featureSource);
    }

    public static void injectSetHotelDetailPresenterViewModel(HotelPresenter hotelPresenter, HotelDetailPresenterViewModel hotelDetailPresenterViewModel) {
        hotelPresenter.setHotelDetailPresenterViewModel(hotelDetailPresenterViewModel);
    }

    public static void injectSetHotelEventUtil(HotelPresenter hotelPresenter, HotelEventsUtil hotelEventsUtil) {
        hotelPresenter.setHotelEventUtil(hotelEventsUtil);
    }

    public static void injectSetHotelExposureInputs(HotelPresenter hotelPresenter, HotelExposureInputs hotelExposureInputs) {
        hotelPresenter.setHotelExposureInputs(hotelExposureInputs);
    }

    public static void injectSetHotelLauncher(HotelPresenter hotelPresenter, HotelLauncher hotelLauncher) {
        hotelPresenter.setHotelLauncher(hotelLauncher);
    }

    public static void injectSetHotelMapViewModel(HotelPresenter hotelPresenter, BaseHotelMapViewModel baseHotelMapViewModel) {
        hotelPresenter.setHotelMapViewModel(baseHotelMapViewModel);
    }

    public static void injectSetHotelPresenterViewModel(HotelPresenter hotelPresenter, HotelPresenterViewModel hotelPresenterViewModel) {
        hotelPresenter.setHotelPresenterViewModel(hotelPresenterViewModel);
    }

    public static void injectSetHotelResultsViewModel(HotelPresenter hotelPresenter, HotelResultsViewModel hotelResultsViewModel) {
        hotelPresenter.setHotelResultsViewModel(hotelResultsViewModel);
    }

    public static void injectSetHotelTracking(HotelPresenter hotelPresenter, HotelTracking hotelTracking) {
        hotelPresenter.setHotelTracking(hotelTracking);
    }

    public static void injectSetHotelWebCheckoutViewViewModel(HotelPresenter hotelPresenter, HotelWebCheckoutViewViewModel hotelWebCheckoutViewViewModel) {
        hotelPresenter.setHotelWebCheckoutViewViewModel(hotelWebCheckoutViewViewModel);
    }

    public static void injectSetItinCheckoutUtil(HotelPresenter hotelPresenter, ItinCheckoutUtil itinCheckoutUtil) {
        hotelPresenter.setItinCheckoutUtil(itinCheckoutUtil);
    }

    public static void injectSetLogger(HotelPresenter hotelPresenter, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        hotelPresenter.setLogger(firebaseCrashlyticsLogger);
    }

    public static void injectSetNonFatalLogger(HotelPresenter hotelPresenter, NonFatalLogger nonFatalLogger) {
        hotelPresenter.setNonFatalLogger(nonFatalLogger);
    }

    public static void injectSetPosProvider(HotelPresenter hotelPresenter, IPOSInfoProvider iPOSInfoProvider) {
        hotelPresenter.setPosProvider(iPOSInfoProvider);
    }

    public static void injectSetProductFlavourFeatureConfig(HotelPresenter hotelPresenter, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        hotelPresenter.setProductFlavourFeatureConfig(productFlavourFeatureConfig);
    }

    public static void injectSetPublishInteractionUseCase(HotelPresenter hotelPresenter, C55361h c55361h) {
        hotelPresenter.setPublishInteractionUseCase(c55361h);
    }

    public static void injectSetQualtrics(HotelPresenter hotelPresenter, QualtricsSurvey qualtricsSurvey) {
        hotelPresenter.setQualtrics(qualtricsSurvey);
    }

    public static void injectSetRecentActivitiesAnalyticsHandler(HotelPresenter hotelPresenter, RecentActivitiesAnalyticsHandler recentActivitiesAnalyticsHandler) {
        hotelPresenter.setRecentActivitiesAnalyticsHandler(recentActivitiesAnalyticsHandler);
    }

    public static void injectSetRemoteLogger(HotelPresenter hotelPresenter, RemoteLogger remoteLogger) {
        hotelPresenter.setRemoteLogger(remoteLogger);
    }

    public static void injectSetRumTrackerProvider(HotelPresenter hotelPresenter, InterfaceC72640c0 interfaceC72640c0) {
        hotelPresenter.setRumTrackerProvider(interfaceC72640c0);
    }

    public static void injectSetScreenshotSharingProviderConfirmation(HotelPresenter hotelPresenter, ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation) {
        hotelPresenter.setScreenshotSharingProviderConfirmation(screenshotSharingProviderConfirmation);
    }

    public static void injectSetSearchFormHelper(HotelPresenter hotelPresenter, SearchFormHelper searchFormHelper) {
        hotelPresenter.setSearchFormHelper(searchFormHelper);
    }

    public static void injectSetSearchFormLogHelper(HotelPresenter hotelPresenter, SearchFormLogHelper searchFormLogHelper) {
        hotelPresenter.setSearchFormLogHelper(searchFormLogHelper);
    }

    public static void injectSetShareBannerProvider(HotelPresenter hotelPresenter, ShareBannerProvider shareBannerProvider) {
        hotelPresenter.setShareBannerProvider(shareBannerProvider);
    }

    public static void injectSetTnLEvaluator(HotelPresenter hotelPresenter, TnLEvaluator tnLEvaluator) {
        hotelPresenter.setTnLEvaluator(tnLEvaluator);
    }

    public static void injectSetToolbarDuetSurveyImpl(HotelPresenter hotelPresenter, ToolbarDuetSurveyImpl toolbarDuetSurveyImpl) {
        hotelPresenter.setToolbarDuetSurveyImpl(toolbarDuetSurveyImpl);
    }

    public static void injectSetTripsViewDataHandler(HotelPresenter hotelPresenter, TripsViewDataHandler tripsViewDataHandler) {
        hotelPresenter.setTripsViewDataHandler(tripsViewDataHandler);
    }

    public static void injectSetUserLoginStateChangeListener(HotelPresenter hotelPresenter, UserLoginStateChangeListener userLoginStateChangeListener) {
        hotelPresenter.setUserLoginStateChangeListener(userLoginStateChangeListener);
    }

    public static void injectSetUserState(HotelPresenter hotelPresenter, UserState userState) {
        hotelPresenter.setUserState(userState);
    }

    public static void injectSetUserStateManager(HotelPresenter hotelPresenter, IUserStateManager iUserStateManager) {
        hotelPresenter.setUserStateManager(iUserStateManager);
    }

    public static void injectSetWebCheckoutCookieManager(HotelPresenter hotelPresenter, WebCheckoutCookieManager webCheckoutCookieManager) {
        hotelPresenter.setWebCheckoutCookieManager(webCheckoutCookieManager);
    }

    public static void injectSetWebViewHeaderProvider(HotelPresenter hotelPresenter, WebViewHeaderProvider webViewHeaderProvider) {
        hotelPresenter.setWebViewHeaderProvider(webViewHeaderProvider);
    }

    public void injectMembers(HotelPresenter hotelPresenter) {
        injectSetFeatureSource(hotelPresenter, this.p0Provider.get());
        injectSetHotelPresenterViewModel(hotelPresenter, this.p0Provider2.get());
        injectSetHotelWebCheckoutViewViewModel(hotelPresenter, this.p0Provider3.get());
        injectSetLogger(hotelPresenter, this.p0Provider4.get());
        injectSetItinCheckoutUtil(hotelPresenter, this.p0Provider5.get());
        injectSetTnLEvaluator(hotelPresenter, this.p0Provider6.get());
        injectSetCheckoutNavigator(hotelPresenter, this.p0Provider7.get());
        injectSetPublishInteractionUseCase(hotelPresenter, this.p0Provider8.get());
        injectSetRumTrackerProvider(hotelPresenter, this.p0Provider9.get());
        injectSetAbTestEvaluator(hotelPresenter, this.p0Provider10.get());
        injectSetCoroutineScope(hotelPresenter, this.p0Provider11.get());
        injectSetScreenshotSharingProviderConfirmation(hotelPresenter, this.p0Provider12.get());
        injectSetShareBannerProvider(hotelPresenter, this.p0Provider13.get());
        injectSetBuildConfigProvider(hotelPresenter, this.p0Provider14.get());
        injectSetHotelLauncher(hotelPresenter, this.p0Provider15.get());
        injectSetUserLoginStateChangeListener(hotelPresenter, this.p0Provider16.get());
        injectSetHotelDetailPresenterViewModel(hotelPresenter, this.p0Provider17.get());
        injectSetProductFlavourFeatureConfig(hotelPresenter, this.p0Provider18.get());
        injectSetBrandNameSource(hotelPresenter, this.p0Provider19.get());
        injectSetToolbarDuetSurveyImpl(hotelPresenter, this.p0Provider20.get());
        injectSetTripsViewDataHandler(hotelPresenter, this.p0Provider21.get());
        injectSetQualtrics(hotelPresenter, this.p0Provider22.get());
        injectSetUserState(hotelPresenter, this.p0Provider23.get());
        injectSetBaseHotelDetailViewModel(hotelPresenter, this.p0Provider24.get());
        injectSetHotelMapViewModel(hotelPresenter, this.p0Provider25.get());
        injectSetHotelTracking(hotelPresenter, this.p0Provider26.get());
        injectSetRemoteLogger(hotelPresenter, this.p0Provider27.get());
        injectSetWebCheckoutCookieManager(hotelPresenter, this.p0Provider28.get());
        injectSetHotelResultsViewModel(hotelPresenter, this.p0Provider29.get());
        injectSetContextInputProvider(hotelPresenter, this.p0Provider30.get());
        injectSetHotelExposureInputs(hotelPresenter, this.p0Provider31.get());
        injectSetUserStateManager(hotelPresenter, this.p0Provider32.get());
        injectSetEgWebViewLauncher(hotelPresenter, this.p0Provider33.get());
        injectSetRecentActivitiesAnalyticsHandler(hotelPresenter, this.p0Provider34.get());
        injectSetSearchFormHelper(hotelPresenter, this.p0Provider35.get());
        injectSetSearchFormLogHelper(hotelPresenter, this.p0Provider36.get());
        injectSetWebViewHeaderProvider(hotelPresenter, this.p0Provider37.get());
        injectSetPosProvider(hotelPresenter, this.p0Provider38.get());
        injectSetNonFatalLogger(hotelPresenter, this.p0Provider39.get());
        injectSetHotelEventUtil(hotelPresenter, this.p0Provider40.get());
        injectSetEgMapMemoryLogger(hotelPresenter, this.p0Provider41.get());
        injectSetAffiliateTokenSource(hotelPresenter, this.p0Provider42.get());
    }
}
