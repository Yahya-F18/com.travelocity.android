package com.expedia.profile.profilebase;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.profile.webview.WebviewBuilderSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TravelerInfoActionHandlerImpl_Factory implements InterfaceC86007c<TravelerInfoActionHandlerImpl> {
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<WebviewBuilderSource> webviewBuilderSourceProvider;

    public TravelerInfoActionHandlerImpl_Factory(InterfaceC83974a<WebviewBuilderSource> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2) {
        this.webviewBuilderSourceProvider = interfaceC83974a;
        this.endPointProvider = interfaceC83974a2;
    }

    public static TravelerInfoActionHandlerImpl_Factory create(InterfaceC83974a<WebviewBuilderSource> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2) {
        return new TravelerInfoActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TravelerInfoActionHandlerImpl newInstance(WebviewBuilderSource webviewBuilderSource, EndpointProviderInterface endpointProviderInterface) {
        return new TravelerInfoActionHandlerImpl(webviewBuilderSource, endpointProviderInterface);
    }

    @Override // xt3.InterfaceC83974a
    public TravelerInfoActionHandlerImpl get() {
        return newInstance(this.webviewBuilderSourceProvider.get(), this.endPointProvider.get());
    }
}
