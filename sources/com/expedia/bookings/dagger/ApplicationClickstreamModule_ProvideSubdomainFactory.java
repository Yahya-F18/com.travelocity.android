package com.expedia.bookings.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ApplicationClickstreamModule_ProvideSubdomainFactory implements InterfaceC86007c<String> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final ApplicationClickstreamModule module;

    public ApplicationClickstreamModule_ProvideSubdomainFactory(ApplicationClickstreamModule applicationClickstreamModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        this.module = applicationClickstreamModule;
        this.endpointProvider = interfaceC83974a;
    }

    public static ApplicationClickstreamModule_ProvideSubdomainFactory create(ApplicationClickstreamModule applicationClickstreamModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        return new ApplicationClickstreamModule_ProvideSubdomainFactory(applicationClickstreamModule, interfaceC83974a);
    }

    public static String provideSubdomain(ApplicationClickstreamModule applicationClickstreamModule, EndpointProviderInterface endpointProviderInterface) {
        return (String) C86010f.m270122e(applicationClickstreamModule.provideSubdomain(endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideSubdomain(this.module, this.endpointProvider.get());
    }
}
