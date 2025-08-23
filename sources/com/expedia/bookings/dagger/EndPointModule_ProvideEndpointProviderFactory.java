package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class EndPointModule_ProvideEndpointProviderFactory implements InterfaceC86007c<EndpointProviderInterface> {
    private final InterfaceC83974a<Context> contextProvider;

    public EndPointModule_ProvideEndpointProviderFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static EndPointModule_ProvideEndpointProviderFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new EndPointModule_ProvideEndpointProviderFactory(interfaceC83974a);
    }

    public static EndpointProviderInterface provideEndpointProvider(Context context) {
        return (EndpointProviderInterface) C86010f.m270122e(EndPointModule.INSTANCE.provideEndpointProvider(context));
    }

    @Override // xt3.InterfaceC83974a
    public EndpointProviderInterface get() {
        return provideEndpointProvider(this.contextProvider.get());
    }
}
