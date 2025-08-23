package com.expedia.bookings.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesTemplateApiBaseURLFactory implements InterfaceC86007c<String> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;

    public AppModule_ProvidesTemplateApiBaseURLFactory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        this.endpointProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesTemplateApiBaseURLFactory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        return new AppModule_ProvidesTemplateApiBaseURLFactory(interfaceC83974a);
    }

    public static String providesTemplateApiBaseURL(EndpointProviderInterface endpointProviderInterface) {
        return (String) C86010f.m270122e(AppModule.INSTANCE.providesTemplateApiBaseURL(endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return providesTemplateApiBaseURL(this.endpointProvider.get());
    }
}
