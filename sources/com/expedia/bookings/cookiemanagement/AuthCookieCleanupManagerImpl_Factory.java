package com.expedia.bookings.cookiemanagement;

import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.androidcommon.cookiemanagement.vac.VirtualAgentCookieHandler;
import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AuthCookieCleanupManagerImpl_Factory implements InterfaceC86007c<AuthCookieCleanupManagerImpl> {
    private final InterfaceC83974a<EGCookieHandler> cookieHandlerProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<VirtualAgentCookieHandler> virtualAgentCookieHandlerProvider;

    public AuthCookieCleanupManagerImpl_Factory(InterfaceC83974a<EGCookieHandler> interfaceC83974a, InterfaceC83974a<VirtualAgentCookieHandler> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3) {
        this.cookieHandlerProvider = interfaceC83974a;
        this.virtualAgentCookieHandlerProvider = interfaceC83974a2;
        this.endpointProvider = interfaceC83974a3;
    }

    public static AuthCookieCleanupManagerImpl_Factory create(InterfaceC83974a<EGCookieHandler> interfaceC83974a, InterfaceC83974a<VirtualAgentCookieHandler> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3) {
        return new AuthCookieCleanupManagerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static AuthCookieCleanupManagerImpl newInstance(EGCookieHandler eGCookieHandler, VirtualAgentCookieHandler virtualAgentCookieHandler, EndpointProviderInterface endpointProviderInterface) {
        return new AuthCookieCleanupManagerImpl(eGCookieHandler, virtualAgentCookieHandler, endpointProviderInterface);
    }

    @Override // xt3.InterfaceC83974a
    public AuthCookieCleanupManagerImpl get() {
        return newInstance(this.cookieHandlerProvider.get(), this.virtualAgentCookieHandlerProvider.get(), this.endpointProvider.get());
    }
}
