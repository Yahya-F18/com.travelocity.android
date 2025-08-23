package com.expedia.bookings.androidcommon.cookiemanagement;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class JDKCookieManager_Factory implements InterfaceC86007c<JDKCookieManager> {
    private final InterfaceC83974a<JDKCookieManagerWrapper> cookieManagerProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;

    public JDKCookieManager_Factory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<JDKCookieManagerWrapper> interfaceC83974a2, InterfaceC83974a<DateTimeSource> interfaceC83974a3) {
        this.endpointProvider = interfaceC83974a;
        this.cookieManagerProvider = interfaceC83974a2;
        this.dateTimeSourceProvider = interfaceC83974a3;
    }

    public static JDKCookieManager_Factory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<JDKCookieManagerWrapper> interfaceC83974a2, InterfaceC83974a<DateTimeSource> interfaceC83974a3) {
        return new JDKCookieManager_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static JDKCookieManager newInstance(EndpointProviderInterface endpointProviderInterface, JDKCookieManagerWrapper jDKCookieManagerWrapper, DateTimeSource dateTimeSource) {
        return new JDKCookieManager(endpointProviderInterface, jDKCookieManagerWrapper, dateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public JDKCookieManager get() {
        return newInstance(this.endpointProvider.get(), this.cookieManagerProvider.get(), this.dateTimeSourceProvider.get());
    }
}
