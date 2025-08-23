package com.expedia.bookings.p076di;

import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class BexUrlModule_ProvidesGraphQlUrlFactory implements InterfaceC86007c<String> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;

    public BexUrlModule_ProvidesGraphQlUrlFactory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        this.endpointProvider = interfaceC83974a;
    }

    public static BexUrlModule_ProvidesGraphQlUrlFactory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        return new BexUrlModule_ProvidesGraphQlUrlFactory(interfaceC83974a);
    }

    public static String providesGraphQlUrl(EndpointProviderInterface endpointProviderInterface) {
        return (String) C86010f.m270122e(BexUrlModule.INSTANCE.providesGraphQlUrl(endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return providesGraphQlUrl(this.endpointProvider.get());
    }
}
