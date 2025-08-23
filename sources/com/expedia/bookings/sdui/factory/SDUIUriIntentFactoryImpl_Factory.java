package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SDUIUriIntentFactoryImpl_Factory implements InterfaceC86007c<SDUIUriIntentFactoryImpl> {
    private final InterfaceC83974a<DeepLinkIntentFactory> deepLinkIntentFactoryProvider;

    public SDUIUriIntentFactoryImpl_Factory(InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a) {
        this.deepLinkIntentFactoryProvider = interfaceC83974a;
    }

    public static SDUIUriIntentFactoryImpl_Factory create(InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a) {
        return new SDUIUriIntentFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUIUriIntentFactoryImpl newInstance(DeepLinkIntentFactory deepLinkIntentFactory) {
        return new SDUIUriIntentFactoryImpl(deepLinkIntentFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUIUriIntentFactoryImpl get() {
        return newInstance(this.deepLinkIntentFactoryProvider.get());
    }
}
