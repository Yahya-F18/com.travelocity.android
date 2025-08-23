package com.expedia.bookings.user;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CookieDomainProviderImpl_Factory implements InterfaceC86007c<CookieDomainProviderImpl> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<EndpointProviderInterface> e3EndpointProviderInterfaceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public CookieDomainProviderImpl_Factory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<BuildConfigProvider> interfaceC83974a3) {
        this.e3EndpointProviderInterfaceProvider = interfaceC83974a;
        this.systemEventLoggerProvider = interfaceC83974a2;
        this.buildConfigProvider = interfaceC83974a3;
    }

    public static CookieDomainProviderImpl_Factory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<BuildConfigProvider> interfaceC83974a3) {
        return new CookieDomainProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CookieDomainProviderImpl newInstance(EndpointProviderInterface endpointProviderInterface, InterfaceC53109a<SystemEventLogger> interfaceC53109a, InterfaceC53109a<BuildConfigProvider> interfaceC53109a2) {
        return new CookieDomainProviderImpl(endpointProviderInterface, interfaceC53109a, interfaceC53109a2);
    }

    @Override // xt3.InterfaceC83974a
    public CookieDomainProviderImpl get() {
        return newInstance(this.e3EndpointProviderInterfaceProvider.get(), C86006b.m270108a(this.systemEventLoggerProvider), C86006b.m270108a(this.buildConfigProvider));
    }
}
