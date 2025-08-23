package com.expedia.bookings.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideE3Endpoint$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10915xc6a984e6 implements InterfaceC86007c<String> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final ItinScreenModule module;

    public C10915xc6a984e6(ItinScreenModule itinScreenModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        this.module = itinScreenModule;
        this.endpointProvider = interfaceC83974a;
    }

    public static C10915xc6a984e6 create(ItinScreenModule itinScreenModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        return new C10915xc6a984e6(itinScreenModule, interfaceC83974a);
    }

    public static String provideE3Endpoint$project_travelocityRelease(ItinScreenModule itinScreenModule, EndpointProviderInterface endpointProviderInterface) {
        return (String) C86010f.m270122e(itinScreenModule.provideE3Endpoint$project_travelocityRelease(endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideE3Endpoint$project_travelocityRelease(this.module, this.endpointProvider.get());
    }
}
