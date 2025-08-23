package com.expedia.bookings.p076di;

import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class BexUrlModule_ProvidesEssUrlFactory implements InterfaceC86007c<String> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;

    public BexUrlModule_ProvidesEssUrlFactory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        this.endpointProvider = interfaceC83974a;
    }

    public static BexUrlModule_ProvidesEssUrlFactory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        return new BexUrlModule_ProvidesEssUrlFactory(interfaceC83974a);
    }

    public static String providesEssUrl(EndpointProviderInterface endpointProviderInterface) {
        return (String) C86010f.m270122e(BexUrlModule.INSTANCE.providesEssUrl(endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return providesEssUrl(this.endpointProvider.get());
    }
}
