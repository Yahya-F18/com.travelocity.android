package com.expedia.bookings.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.universallogin.ExperienceApiConfigurationSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideExperienceApiConfigProviderFactory implements InterfaceC86007c<ExperienceApiConfigurationSource> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProviderInterfaceProvider;
    private final UniversalLoginModule module;

    public UniversalLoginModule_ProvideExperienceApiConfigProviderFactory(UniversalLoginModule universalLoginModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        this.module = universalLoginModule;
        this.endpointProviderInterfaceProvider = interfaceC83974a;
    }

    public static UniversalLoginModule_ProvideExperienceApiConfigProviderFactory create(UniversalLoginModule universalLoginModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        return new UniversalLoginModule_ProvideExperienceApiConfigProviderFactory(universalLoginModule, interfaceC83974a);
    }

    public static ExperienceApiConfigurationSource provideExperienceApiConfigProvider(UniversalLoginModule universalLoginModule, EndpointProviderInterface endpointProviderInterface) {
        return (ExperienceApiConfigurationSource) C86010f.m270122e(universalLoginModule.provideExperienceApiConfigProvider(endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public ExperienceApiConfigurationSource get() {
        return provideExperienceApiConfigProvider(this.module, this.endpointProviderInterfaceProvider.get());
    }
}
