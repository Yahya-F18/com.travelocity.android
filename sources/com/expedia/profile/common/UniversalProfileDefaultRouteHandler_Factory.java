package com.expedia.profile.common;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.profile.navigation.ProfileDeeplinkIntentFactory;
import com.expedia.profile.utils.UrlUtil;
import com.expedia.profile.webview.WebviewBuilderSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class UniversalProfileDefaultRouteHandler_Factory implements InterfaceC86007c<UniversalProfileDefaultRouteHandler> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<ProfileDeeplinkIntentFactory> deeplinkIntentFactoryProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;
    private final InterfaceC83974a<UrlUtil> urlUtilProvider;
    private final InterfaceC83974a<WebviewBuilderSource> webViewBuilderSourceProvider;

    public UniversalProfileDefaultRouteHandler_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a2, InterfaceC83974a<UrlUtil> interfaceC83974a3, InterfaceC83974a<UriProvider> interfaceC83974a4, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a5, InterfaceC83974a<ProfileDeeplinkIntentFactory> interfaceC83974a6) {
        this.contextProvider = interfaceC83974a;
        this.webViewBuilderSourceProvider = interfaceC83974a2;
        this.urlUtilProvider = interfaceC83974a3;
        this.uriProvider = interfaceC83974a4;
        this.endPointProvider = interfaceC83974a5;
        this.deeplinkIntentFactoryProvider = interfaceC83974a6;
    }

    public static UniversalProfileDefaultRouteHandler_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a2, InterfaceC83974a<UrlUtil> interfaceC83974a3, InterfaceC83974a<UriProvider> interfaceC83974a4, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a5, InterfaceC83974a<ProfileDeeplinkIntentFactory> interfaceC83974a6) {
        return new UniversalProfileDefaultRouteHandler_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static UniversalProfileDefaultRouteHandler newInstance(Context context, WebviewBuilderSource webviewBuilderSource, UrlUtil urlUtil, UriProvider uriProvider, EndpointProviderInterface endpointProviderInterface, ProfileDeeplinkIntentFactory profileDeeplinkIntentFactory) {
        return new UniversalProfileDefaultRouteHandler(context, webviewBuilderSource, urlUtil, uriProvider, endpointProviderInterface, profileDeeplinkIntentFactory);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalProfileDefaultRouteHandler get() {
        return newInstance(this.contextProvider.get(), this.webViewBuilderSourceProvider.get(), this.urlUtilProvider.get(), this.uriProvider.get(), this.endPointProvider.get(), this.deeplinkIntentFactoryProvider.get());
    }
}
