package com.expedia.bookings.utils.navigation;

import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DeepLinkActionHandlerImpl_Factory implements InterfaceC86007c<DeepLinkActionHandlerImpl> {
    private final InterfaceC83974a<DeepLinkIntentFactory> deepLinkIntentFactoryProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;

    public DeepLinkActionHandlerImpl_Factory(InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a, InterfaceC83974a<UriProvider> interfaceC83974a2) {
        this.deepLinkIntentFactoryProvider = interfaceC83974a;
        this.uriProvider = interfaceC83974a2;
    }

    public static DeepLinkActionHandlerImpl_Factory create(InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a, InterfaceC83974a<UriProvider> interfaceC83974a2) {
        return new DeepLinkActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static DeepLinkActionHandlerImpl newInstance(DeepLinkIntentFactory deepLinkIntentFactory, UriProvider uriProvider) {
        return new DeepLinkActionHandlerImpl(deepLinkIntentFactory, uriProvider);
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkActionHandlerImpl get() {
        return newInstance(this.deepLinkIntentFactoryProvider.get(), this.uriProvider.get());
    }
}
