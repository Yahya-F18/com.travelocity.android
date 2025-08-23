package com.expedia.bookings.dagger;

import com.expedia.bookings.graphql.ContextInputProvider;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ContextInputProviderFactory implements InterfaceC86007c<IContextInputProvider> {
    private final InterfaceC83974a<ContextInputProvider> implProvider;

    public NetworkModule_ContextInputProviderFactory(InterfaceC83974a<ContextInputProvider> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static IContextInputProvider contextInputProvider(ContextInputProvider contextInputProvider) {
        return (IContextInputProvider) C86010f.m270122e(NetworkModule.INSTANCE.contextInputProvider(contextInputProvider));
    }

    public static NetworkModule_ContextInputProviderFactory create(InterfaceC83974a<ContextInputProvider> interfaceC83974a) {
        return new NetworkModule_ContextInputProviderFactory(interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public IContextInputProvider get() {
        return contextInputProvider(this.implProvider.get());
    }
}
