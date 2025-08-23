package com.expedia.shopping.flights.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_E3EndpointUrl$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17879xd3e305cf implements InterfaceC86007c<String> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;

    public C17879xd3e305cf(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        this.endpointProvider = interfaceC83974a;
    }

    public static C17879xd3e305cf create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        return new C17879xd3e305cf(interfaceC83974a);
    }

    public static String e3EndpointUrl$project_travelocityRelease(EndpointProviderInterface endpointProviderInterface) {
        return (String) C86010f.m270122e(FlightModule.INSTANCE.e3EndpointUrl$project_travelocityRelease(endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return e3EndpointUrl$project_travelocityRelease(this.endpointProvider.get());
    }
}
