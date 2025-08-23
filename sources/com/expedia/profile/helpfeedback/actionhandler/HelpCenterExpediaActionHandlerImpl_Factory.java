package com.expedia.profile.helpfeedback.actionhandler;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.profile.utils.UrlUtil;
import com.expedia.profile.webview.WebviewBuilderSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class HelpCenterExpediaActionHandlerImpl_Factory implements InterfaceC86007c<HelpCenterExpediaActionHandlerImpl> {
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<UrlUtil> urlUtilProvider;
    private final InterfaceC83974a<WebviewBuilderSource> webViewBuilderSourceProvider;

    public HelpCenterExpediaActionHandlerImpl_Factory(InterfaceC83974a<UrlUtil> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a3) {
        this.urlUtilProvider = interfaceC83974a;
        this.endPointProvider = interfaceC83974a2;
        this.webViewBuilderSourceProvider = interfaceC83974a3;
    }

    public static HelpCenterExpediaActionHandlerImpl_Factory create(InterfaceC83974a<UrlUtil> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a3) {
        return new HelpCenterExpediaActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HelpCenterExpediaActionHandlerImpl newInstance(UrlUtil urlUtil, EndpointProviderInterface endpointProviderInterface, WebviewBuilderSource webviewBuilderSource) {
        return new HelpCenterExpediaActionHandlerImpl(urlUtil, endpointProviderInterface, webviewBuilderSource);
    }

    @Override // xt3.InterfaceC83974a
    public HelpCenterExpediaActionHandlerImpl get() {
        return newInstance(this.urlUtilProvider.get(), this.endPointProvider.get(), this.webViewBuilderSourceProvider.get());
    }
}
