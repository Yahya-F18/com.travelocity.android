package com.expedia.bookings.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.CurrentDomainSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideCurrentDomainSourceFactory implements InterfaceC86007c<CurrentDomainSource> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;

    public AppModule_ProvideCurrentDomainSourceFactory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        this.endpointProvider = interfaceC83974a;
    }

    public static AppModule_ProvideCurrentDomainSourceFactory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        return new AppModule_ProvideCurrentDomainSourceFactory(interfaceC83974a);
    }

    public static CurrentDomainSource provideCurrentDomainSource(EndpointProviderInterface endpointProviderInterface) {
        return (CurrentDomainSource) C86010f.m270122e(AppModule.INSTANCE.provideCurrentDomainSource(endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public CurrentDomainSource get() {
        return provideCurrentDomainSource(this.endpointProvider.get());
    }
}
