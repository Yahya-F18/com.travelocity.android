package com.expedia.bookings.dagger;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.checkout.WebViewViewModel;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LoyaltyPillarModule_ProvideWebViewViewModelFactory implements InterfaceC86007c<WebViewViewModel> {
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateInterfaceProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final LoyaltyPillarModule module;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<WebCheckoutCookieManager> webCheckoutCookieManagerProvider;
    private final InterfaceC83974a<WebViewHeaderProvider> webViewHeaderProvider;

    public LoyaltyPillarModule_ProvideWebViewViewModelFactory(LoyaltyPillarModule loyaltyPillarModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<AppTestingStateSource> interfaceC83974a2, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a3, InterfaceC83974a<RemoteLogger> interfaceC83974a4, InterfaceC83974a<WebCheckoutCookieManager> interfaceC83974a5) {
        this.module = loyaltyPillarModule;
        this.endPointProvider = interfaceC83974a;
        this.appTestingStateInterfaceProvider = interfaceC83974a2;
        this.webViewHeaderProvider = interfaceC83974a3;
        this.remoteLoggerProvider = interfaceC83974a4;
        this.webCheckoutCookieManagerProvider = interfaceC83974a5;
    }

    public static LoyaltyPillarModule_ProvideWebViewViewModelFactory create(LoyaltyPillarModule loyaltyPillarModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<AppTestingStateSource> interfaceC83974a2, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a3, InterfaceC83974a<RemoteLogger> interfaceC83974a4, InterfaceC83974a<WebCheckoutCookieManager> interfaceC83974a5) {
        return new LoyaltyPillarModule_ProvideWebViewViewModelFactory(loyaltyPillarModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static WebViewViewModel provideWebViewViewModel(LoyaltyPillarModule loyaltyPillarModule, EndpointProviderInterface endpointProviderInterface, AppTestingStateSource appTestingStateSource, WebViewHeaderProvider webViewHeaderProvider, RemoteLogger remoteLogger, WebCheckoutCookieManager webCheckoutCookieManager) {
        return (WebViewViewModel) C86010f.m270122e(loyaltyPillarModule.provideWebViewViewModel(endpointProviderInterface, appTestingStateSource, webViewHeaderProvider, remoteLogger, webCheckoutCookieManager));
    }

    @Override // xt3.InterfaceC83974a
    public WebViewViewModel get() {
        return provideWebViewViewModel(this.module, this.endPointProvider.get(), this.appTestingStateInterfaceProvider.get(), this.webViewHeaderProvider.get(), this.remoteLoggerProvider.get(), this.webCheckoutCookieManagerProvider.get());
    }
}
