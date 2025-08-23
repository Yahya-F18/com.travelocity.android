package com.expedia.packages.checkout.dagger;

import com.expedia.account.user.IUserStateManager;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.packages.checkout.PackagesWebCheckoutViewViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.checkout.dagger.PackagesCheckoutModule_ProvidePackagesWebCheckoutViewViewModelFactory */
/* loaded from: classes6.dex */
public final class C16461xf33adf97 implements InterfaceC86007c<PackagesWebCheckoutViewViewModel> {
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateSourceProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final PackagesCheckoutModule module;
    private final InterfaceC83974a<INoOpAccountRefresher> refresherProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<WebCheckoutCookieManager> webCheckoutCookieManagerProvider;
    private final InterfaceC83974a<WebViewConfirmationUtilsSource> webViewConfirmationUtilsProvider;
    private final InterfaceC83974a<WebViewHeaderProvider> webViewHeaderProvider;

    public C16461xf33adf97(PackagesCheckoutModule packagesCheckoutModule, InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<AppTestingStateSource> interfaceC83974a2, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a5, InterfaceC83974a<SystemEventLogger> interfaceC83974a6, InterfaceC83974a<WebViewConfirmationUtilsSource> interfaceC83974a7, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a8, InterfaceC83974a<RemoteLogger> interfaceC83974a9, InterfaceC83974a<INoOpAccountRefresher> interfaceC83974a10, InterfaceC83974a<WebCheckoutCookieManager> interfaceC83974a11) {
        this.module = packagesCheckoutModule;
        this.userStateManagerProvider = interfaceC83974a;
        this.appTestingStateSourceProvider = interfaceC83974a2;
        this.webViewHeaderProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.endpointProvider = interfaceC83974a5;
        this.systemEventLoggerProvider = interfaceC83974a6;
        this.webViewConfirmationUtilsProvider = interfaceC83974a7;
        this.userLoginStateChangeListenerProvider = interfaceC83974a8;
        this.remoteLoggerProvider = interfaceC83974a9;
        this.refresherProvider = interfaceC83974a10;
        this.webCheckoutCookieManagerProvider = interfaceC83974a11;
    }

    public static C16461xf33adf97 create(PackagesCheckoutModule packagesCheckoutModule, InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<AppTestingStateSource> interfaceC83974a2, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a5, InterfaceC83974a<SystemEventLogger> interfaceC83974a6, InterfaceC83974a<WebViewConfirmationUtilsSource> interfaceC83974a7, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a8, InterfaceC83974a<RemoteLogger> interfaceC83974a9, InterfaceC83974a<INoOpAccountRefresher> interfaceC83974a10, InterfaceC83974a<WebCheckoutCookieManager> interfaceC83974a11) {
        return new C16461xf33adf97(packagesCheckoutModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static PackagesWebCheckoutViewViewModel providePackagesWebCheckoutViewViewModel(PackagesCheckoutModule packagesCheckoutModule, IUserStateManager iUserStateManager, AppTestingStateSource appTestingStateSource, WebViewHeaderProvider webViewHeaderProvider, StringSource stringSource, EndpointProviderInterface endpointProviderInterface, SystemEventLogger systemEventLogger, WebViewConfirmationUtilsSource webViewConfirmationUtilsSource, UserLoginStateChangeListener userLoginStateChangeListener, RemoteLogger remoteLogger, INoOpAccountRefresher iNoOpAccountRefresher, WebCheckoutCookieManager webCheckoutCookieManager) {
        return (PackagesWebCheckoutViewViewModel) C86010f.m270122e(packagesCheckoutModule.providePackagesWebCheckoutViewViewModel(iUserStateManager, appTestingStateSource, webViewHeaderProvider, stringSource, endpointProviderInterface, systemEventLogger, webViewConfirmationUtilsSource, userLoginStateChangeListener, remoteLogger, iNoOpAccountRefresher, webCheckoutCookieManager));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesWebCheckoutViewViewModel get() {
        return providePackagesWebCheckoutViewViewModel(this.module, this.userStateManagerProvider.get(), this.appTestingStateSourceProvider.get(), this.webViewHeaderProvider.get(), this.stringSourceProvider.get(), this.endpointProvider.get(), this.systemEventLoggerProvider.get(), this.webViewConfirmationUtilsProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.remoteLoggerProvider.get(), this.refresherProvider.get(), this.webCheckoutCookieManagerProvider.get());
    }
}
