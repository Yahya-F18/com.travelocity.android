package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.utils.WebViewCookieHandler;
import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideWebViewCookieHandlerFactory implements InterfaceC86007c<WebViewCookieHandler> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;

    public NetworkModule_ProvideWebViewCookieHandlerFactory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a2) {
        this.endpointProvider = interfaceC83974a;
        this.productFlavourFeatureConfigProvider = interfaceC83974a2;
    }

    public static NetworkModule_ProvideWebViewCookieHandlerFactory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a2) {
        return new NetworkModule_ProvideWebViewCookieHandlerFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static WebViewCookieHandler provideWebViewCookieHandler(EndpointProviderInterface endpointProviderInterface, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return (WebViewCookieHandler) C86010f.m270122e(NetworkModule.INSTANCE.provideWebViewCookieHandler(endpointProviderInterface, productFlavourFeatureConfig));
    }

    @Override // xt3.InterfaceC83974a
    public WebViewCookieHandler get() {
        return provideWebViewCookieHandler(this.endpointProvider.get(), this.productFlavourFeatureConfigProvider.get());
    }
}
