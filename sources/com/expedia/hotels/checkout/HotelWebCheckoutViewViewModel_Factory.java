package com.expedia.hotels.checkout;

import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.carnival.CarnivalTracking;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.androidcommon.utils.WebViewCookieHandler;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.deeplink.MarketingDeepLinkData;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelWebCheckoutViewViewModel_Factory implements InterfaceC86007c<HotelWebCheckoutViewViewModel> {
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateSourceProvider;
    private final InterfaceC83974a<CarnivalTracking> carnivalTrackingProvider;
    private final InterfaceC83974a<MarketingDeepLinkData> couponDeepLinkDataProvider;
    private final InterfaceC83974a<EGCookieHandler> egCookieHandlerProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<INoOpAccountRefresher> noOpAccountRefresherProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<WebCheckoutCookieManager> webCheckoutCookieManagerProvider;
    private final InterfaceC83974a<WebViewConfirmationUtilsSource> webViewConfirmationUtilsProvider;
    private final InterfaceC83974a<WebViewCookieHandler> webViewCookieHandlerProvider;
    private final InterfaceC83974a<WebViewHeaderProvider> webViewHeaderProvider;

    public HotelWebCheckoutViewViewModel_Factory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<AppTestingStateSource> interfaceC83974a2, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a3, InterfaceC83974a<CarnivalTracking> interfaceC83974a4, InterfaceC83974a<INoOpAccountRefresher> interfaceC83974a5, InterfaceC83974a<IUserStateManager> interfaceC83974a6, InterfaceC83974a<StringSource> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<WebViewConfirmationUtilsSource> interfaceC83974a9, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a10, InterfaceC83974a<TnLEvaluator> interfaceC83974a11, InterfaceC83974a<WebViewCookieHandler> interfaceC83974a12, InterfaceC83974a<RemoteLogger> interfaceC83974a13, InterfaceC83974a<MarketingDeepLinkData> interfaceC83974a14, InterfaceC83974a<EGCookieHandler> interfaceC83974a15, InterfaceC83974a<WebCheckoutCookieManager> interfaceC83974a16) {
        this.endpointProvider = interfaceC83974a;
        this.appTestingStateSourceProvider = interfaceC83974a2;
        this.webViewHeaderProvider = interfaceC83974a3;
        this.carnivalTrackingProvider = interfaceC83974a4;
        this.noOpAccountRefresherProvider = interfaceC83974a5;
        this.userStateManagerProvider = interfaceC83974a6;
        this.stringSourceProvider = interfaceC83974a7;
        this.systemEventLoggerProvider = interfaceC83974a8;
        this.webViewConfirmationUtilsProvider = interfaceC83974a9;
        this.userLoginStateChangeListenerProvider = interfaceC83974a10;
        this.tnLEvaluatorProvider = interfaceC83974a11;
        this.webViewCookieHandlerProvider = interfaceC83974a12;
        this.remoteLoggerProvider = interfaceC83974a13;
        this.couponDeepLinkDataProvider = interfaceC83974a14;
        this.egCookieHandlerProvider = interfaceC83974a15;
        this.webCheckoutCookieManagerProvider = interfaceC83974a16;
    }

    public static HotelWebCheckoutViewViewModel_Factory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<AppTestingStateSource> interfaceC83974a2, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a3, InterfaceC83974a<CarnivalTracking> interfaceC83974a4, InterfaceC83974a<INoOpAccountRefresher> interfaceC83974a5, InterfaceC83974a<IUserStateManager> interfaceC83974a6, InterfaceC83974a<StringSource> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<WebViewConfirmationUtilsSource> interfaceC83974a9, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a10, InterfaceC83974a<TnLEvaluator> interfaceC83974a11, InterfaceC83974a<WebViewCookieHandler> interfaceC83974a12, InterfaceC83974a<RemoteLogger> interfaceC83974a13, InterfaceC83974a<MarketingDeepLinkData> interfaceC83974a14, InterfaceC83974a<EGCookieHandler> interfaceC83974a15, InterfaceC83974a<WebCheckoutCookieManager> interfaceC83974a16) {
        return new HotelWebCheckoutViewViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16);
    }

    public static HotelWebCheckoutViewViewModel newInstance(EndpointProviderInterface endpointProviderInterface, AppTestingStateSource appTestingStateSource, WebViewHeaderProvider webViewHeaderProvider, CarnivalTracking carnivalTracking, INoOpAccountRefresher iNoOpAccountRefresher, IUserStateManager iUserStateManager, StringSource stringSource, SystemEventLogger systemEventLogger, WebViewConfirmationUtilsSource webViewConfirmationUtilsSource, UserLoginStateChangeListener userLoginStateChangeListener, TnLEvaluator tnLEvaluator, WebViewCookieHandler webViewCookieHandler, RemoteLogger remoteLogger, MarketingDeepLinkData marketingDeepLinkData, EGCookieHandler eGCookieHandler, WebCheckoutCookieManager webCheckoutCookieManager) {
        return new HotelWebCheckoutViewViewModel(endpointProviderInterface, appTestingStateSource, webViewHeaderProvider, carnivalTracking, iNoOpAccountRefresher, iUserStateManager, stringSource, systemEventLogger, webViewConfirmationUtilsSource, userLoginStateChangeListener, tnLEvaluator, webViewCookieHandler, remoteLogger, marketingDeepLinkData, eGCookieHandler, webCheckoutCookieManager);
    }

    @Override // xt3.InterfaceC83974a
    public HotelWebCheckoutViewViewModel get() {
        return newInstance(this.endpointProvider.get(), this.appTestingStateSourceProvider.get(), this.webViewHeaderProvider.get(), this.carnivalTrackingProvider.get(), this.noOpAccountRefresherProvider.get(), this.userStateManagerProvider.get(), this.stringSourceProvider.get(), this.systemEventLoggerProvider.get(), this.webViewConfirmationUtilsProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.tnLEvaluatorProvider.get(), this.webViewCookieHandlerProvider.get(), this.remoteLoggerProvider.get(), this.couponDeepLinkDataProvider.get(), this.egCookieHandlerProvider.get(), this.webCheckoutCookieManagerProvider.get());
    }
}
