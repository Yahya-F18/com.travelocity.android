package com.expedia.bookings.androidcommon.cookiemanagement;

import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class CookieDomainNameProviderImpl_Factory implements InterfaceC86007c<CookieDomainNameProviderImpl> {
    private final InterfaceC83974a<EndpointProviderInterface> e3EndPointProvider;

    public CookieDomainNameProviderImpl_Factory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        this.e3EndPointProvider = interfaceC83974a;
    }

    public static CookieDomainNameProviderImpl_Factory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        return new CookieDomainNameProviderImpl_Factory(interfaceC83974a);
    }

    public static CookieDomainNameProviderImpl newInstance(EndpointProviderInterface endpointProviderInterface) {
        return new CookieDomainNameProviderImpl(endpointProviderInterface);
    }

    @Override // xt3.InterfaceC83974a
    public CookieDomainNameProviderImpl get() {
        return newInstance(this.e3EndPointProvider.get());
    }
}
