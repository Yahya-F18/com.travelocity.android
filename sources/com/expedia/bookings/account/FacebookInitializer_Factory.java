package com.expedia.bookings.account;

import android.content.Context;
import com.expedia.bookings.server.EndpointProviderInterface;
import li3.C44051a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class FacebookInitializer_Factory implements InterfaceC86007c<FacebookInitializer> {
    private final InterfaceC83974a<C44051a.b> completionHandlerProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;

    public FacebookInitializer_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<C44051a.b> interfaceC83974a3) {
        this.contextProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
        this.completionHandlerProvider = interfaceC83974a3;
    }

    public static FacebookInitializer_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<C44051a.b> interfaceC83974a3) {
        return new FacebookInitializer_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FacebookInitializer newInstance(Context context, EndpointProviderInterface endpointProviderInterface, C44051a.b bVar) {
        return new FacebookInitializer(context, endpointProviderInterface, bVar);
    }

    @Override // xt3.InterfaceC83974a
    public FacebookInitializer get() {
        return newInstance(this.contextProvider.get(), this.endpointProvider.get(), this.completionHandlerProvider.get());
    }
}
