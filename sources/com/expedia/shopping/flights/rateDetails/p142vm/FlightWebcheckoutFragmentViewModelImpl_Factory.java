package com.expedia.shopping.flights.rateDetails.p142vm;

import com.expedia.account.user.IUserStateManager;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.p148vm.WebViewConfirmationUtils;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightWebcheckoutFragmentViewModelImpl_Factory implements InterfaceC86007c<FlightWebcheckoutFragmentViewModelImpl> {
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateSourceProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<INoOpAccountRefresher> noOpAccountRefresherProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<WebCheckoutCookieManager> webCheckoutCookieManagerProvider;
    private final InterfaceC83974a<WebViewConfirmationUtils> webViewConfirmationUtilsProvider;
    private final InterfaceC83974a<WebViewHeaderProvider> webViewHeaderProvider;

    public FlightWebcheckoutFragmentViewModelImpl_Factory(InterfaceC83974a<INoOpAccountRefresher> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<AppTestingStateSource> interfaceC83974a3, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a4, InterfaceC83974a<StringSource> interfaceC83974a5, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a6, InterfaceC83974a<SystemEventLogger> interfaceC83974a7, InterfaceC83974a<WebViewConfirmationUtils> interfaceC83974a8, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a9, InterfaceC83974a<RemoteLogger> interfaceC83974a10, InterfaceC83974a<WebCheckoutCookieManager> interfaceC83974a11) {
        this.noOpAccountRefresherProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.appTestingStateSourceProvider = interfaceC83974a3;
        this.webViewHeaderProvider = interfaceC83974a4;
        this.stringSourceProvider = interfaceC83974a5;
        this.endpointProvider = interfaceC83974a6;
        this.systemEventLoggerProvider = interfaceC83974a7;
        this.webViewConfirmationUtilsProvider = interfaceC83974a8;
        this.userLoginStateChangeListenerProvider = interfaceC83974a9;
        this.remoteLoggerProvider = interfaceC83974a10;
        this.webCheckoutCookieManagerProvider = interfaceC83974a11;
    }

    public static FlightWebcheckoutFragmentViewModelImpl_Factory create(InterfaceC83974a<INoOpAccountRefresher> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<AppTestingStateSource> interfaceC83974a3, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a4, InterfaceC83974a<StringSource> interfaceC83974a5, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a6, InterfaceC83974a<SystemEventLogger> interfaceC83974a7, InterfaceC83974a<WebViewConfirmationUtils> interfaceC83974a8, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a9, InterfaceC83974a<RemoteLogger> interfaceC83974a10, InterfaceC83974a<WebCheckoutCookieManager> interfaceC83974a11) {
        return new FlightWebcheckoutFragmentViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static FlightWebcheckoutFragmentViewModelImpl newInstance(INoOpAccountRefresher iNoOpAccountRefresher, IUserStateManager iUserStateManager, AppTestingStateSource appTestingStateSource, WebViewHeaderProvider webViewHeaderProvider, StringSource stringSource, EndpointProviderInterface endpointProviderInterface, SystemEventLogger systemEventLogger, WebViewConfirmationUtils webViewConfirmationUtils, UserLoginStateChangeListener userLoginStateChangeListener, RemoteLogger remoteLogger, WebCheckoutCookieManager webCheckoutCookieManager) {
        return new FlightWebcheckoutFragmentViewModelImpl(iNoOpAccountRefresher, iUserStateManager, appTestingStateSource, webViewHeaderProvider, stringSource, endpointProviderInterface, systemEventLogger, webViewConfirmationUtils, userLoginStateChangeListener, remoteLogger, webCheckoutCookieManager);
    }

    @Override // xt3.InterfaceC83974a
    public FlightWebcheckoutFragmentViewModelImpl get() {
        return newInstance(this.noOpAccountRefresherProvider.get(), this.userStateManagerProvider.get(), this.appTestingStateSourceProvider.get(), this.webViewHeaderProvider.get(), this.stringSourceProvider.get(), this.endpointProvider.get(), this.systemEventLoggerProvider.get(), this.webViewConfirmationUtilsProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.remoteLoggerProvider.get(), this.webCheckoutCookieManagerProvider.get());
    }
}
