package com.expedia.bookings.webview;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationLauncher;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tracking.CarWebViewTracking;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.bookings.utils.DebugInfoUtilsWrapper;
import com.expedia.bookings.utils.SocialUtilsWrapper;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.expedia.p148vm.WebViewConfirmationUtils;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class WebViewClientViewModelFactoryImpl_Factory implements InterfaceC86007c<WebViewClientViewModelFactoryImpl> {
    private final InterfaceC83974a<CarWebViewTracking> carWebViewTrackingProvider;
    private final InterfaceC83974a<DebugInfoUtilsWrapper> debugInfoUtilsWrapperProvider;
    private final InterfaceC83974a<ItinConfirmationLauncher> itinConfirmationLauncherProvider;
    private final InterfaceC83974a<NavUtilsWrapper> navUtilsWrapperProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<SocialUtilsWrapper> socialUtilsWrapperProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UniversalLoginWebViewClientViewModel> universalLoginWebViewClientViewModelProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<WebViewConfirmationUtils> webViewConfirmationUtilsProvider;

    public WebViewClientViewModelFactoryImpl_Factory(InterfaceC83974a<SocialUtilsWrapper> interfaceC83974a, InterfaceC83974a<DebugInfoUtilsWrapper> interfaceC83974a2, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<WebViewConfirmationUtils> interfaceC83974a5, InterfaceC83974a<UriProvider> interfaceC83974a6, InterfaceC83974a<ItinConfirmationLauncher> interfaceC83974a7, InterfaceC83974a<PointOfSaleSource> interfaceC83974a8, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a9, InterfaceC83974a<IUserStateManager> interfaceC83974a10, InterfaceC83974a<TnLEvaluator> interfaceC83974a11, InterfaceC83974a<CarWebViewTracking> interfaceC83974a12, InterfaceC83974a<SystemEventLogger> interfaceC83974a13, InterfaceC83974a<UniversalLoginWebViewClientViewModel> interfaceC83974a14, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a15) {
        this.socialUtilsWrapperProvider = interfaceC83974a;
        this.debugInfoUtilsWrapperProvider = interfaceC83974a2;
        this.navUtilsWrapperProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.webViewConfirmationUtilsProvider = interfaceC83974a5;
        this.uriProvider = interfaceC83974a6;
        this.itinConfirmationLauncherProvider = interfaceC83974a7;
        this.pointOfSaleSourceProvider = interfaceC83974a8;
        this.productFlavourFeatureConfigProvider = interfaceC83974a9;
        this.userStateManagerProvider = interfaceC83974a10;
        this.tnLEvaluatorProvider = interfaceC83974a11;
        this.carWebViewTrackingProvider = interfaceC83974a12;
        this.systemEventLoggerProvider = interfaceC83974a13;
        this.universalLoginWebViewClientViewModelProvider = interfaceC83974a14;
        this.rumTrackerProvider = interfaceC83974a15;
    }

    public static WebViewClientViewModelFactoryImpl_Factory create(InterfaceC83974a<SocialUtilsWrapper> interfaceC83974a, InterfaceC83974a<DebugInfoUtilsWrapper> interfaceC83974a2, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<WebViewConfirmationUtils> interfaceC83974a5, InterfaceC83974a<UriProvider> interfaceC83974a6, InterfaceC83974a<ItinConfirmationLauncher> interfaceC83974a7, InterfaceC83974a<PointOfSaleSource> interfaceC83974a8, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a9, InterfaceC83974a<IUserStateManager> interfaceC83974a10, InterfaceC83974a<TnLEvaluator> interfaceC83974a11, InterfaceC83974a<CarWebViewTracking> interfaceC83974a12, InterfaceC83974a<SystemEventLogger> interfaceC83974a13, InterfaceC83974a<UniversalLoginWebViewClientViewModel> interfaceC83974a14, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a15) {
        return new WebViewClientViewModelFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15);
    }

    public static WebViewClientViewModelFactoryImpl newInstance(SocialUtilsWrapper socialUtilsWrapper, DebugInfoUtilsWrapper debugInfoUtilsWrapper, NavUtilsWrapper navUtilsWrapper, StringSource stringSource, WebViewConfirmationUtils webViewConfirmationUtils, UriProvider uriProvider, ItinConfirmationLauncher itinConfirmationLauncher, PointOfSaleSource pointOfSaleSource, ProductFlavourFeatureConfig productFlavourFeatureConfig, IUserStateManager iUserStateManager, TnLEvaluator tnLEvaluator, CarWebViewTracking carWebViewTracking, SystemEventLogger systemEventLogger, InterfaceC83974a<UniversalLoginWebViewClientViewModel> interfaceC83974a, InterfaceC72640c0 interfaceC72640c0) {
        return new WebViewClientViewModelFactoryImpl(socialUtilsWrapper, debugInfoUtilsWrapper, navUtilsWrapper, stringSource, webViewConfirmationUtils, uriProvider, itinConfirmationLauncher, pointOfSaleSource, productFlavourFeatureConfig, iUserStateManager, tnLEvaluator, carWebViewTracking, systemEventLogger, interfaceC83974a, interfaceC72640c0);
    }

    @Override // xt3.InterfaceC83974a
    public WebViewClientViewModelFactoryImpl get() {
        return newInstance(this.socialUtilsWrapperProvider.get(), this.debugInfoUtilsWrapperProvider.get(), this.navUtilsWrapperProvider.get(), this.stringSourceProvider.get(), this.webViewConfirmationUtilsProvider.get(), this.uriProvider.get(), this.itinConfirmationLauncherProvider.get(), this.pointOfSaleSourceProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.userStateManagerProvider.get(), this.tnLEvaluatorProvider.get(), this.carWebViewTrackingProvider.get(), this.systemEventLoggerProvider.get(), this.universalLoginWebViewClientViewModelProvider, this.rumTrackerProvider.get());
    }
}
