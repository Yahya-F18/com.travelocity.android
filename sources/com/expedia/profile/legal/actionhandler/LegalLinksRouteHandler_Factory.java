package com.expedia.profile.legal.actionhandler;

import com.expedia.profile.webview.WebviewBuilderSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LegalLinksRouteHandler_Factory implements InterfaceC86007c<LegalLinksRouteHandler> {
    private final InterfaceC83974a<WebviewBuilderSource> webViewBuilderSourceProvider;

    public LegalLinksRouteHandler_Factory(InterfaceC83974a<WebviewBuilderSource> interfaceC83974a) {
        this.webViewBuilderSourceProvider = interfaceC83974a;
    }

    public static LegalLinksRouteHandler_Factory create(InterfaceC83974a<WebviewBuilderSource> interfaceC83974a) {
        return new LegalLinksRouteHandler_Factory(interfaceC83974a);
    }

    public static LegalLinksRouteHandler newInstance(WebviewBuilderSource webviewBuilderSource) {
        return new LegalLinksRouteHandler(webviewBuilderSource);
    }

    @Override // xt3.InterfaceC83974a
    public LegalLinksRouteHandler get() {
        return newInstance(this.webViewBuilderSourceProvider.get());
    }
}
