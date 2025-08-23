package com.expedia.bookings.androidcommon.checkout;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.PersistentCookieManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class WebCheckoutCookieManager_Factory implements InterfaceC86007c<WebCheckoutCookieManager> {
    private final InterfaceC83974a<PersistentCookieManager> cookieManagerProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProviderInterfaceProvider;

    public WebCheckoutCookieManager_Factory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<PersistentCookieManager> interfaceC83974a2) {
        this.endpointProviderInterfaceProvider = interfaceC83974a;
        this.cookieManagerProvider = interfaceC83974a2;
    }

    public static WebCheckoutCookieManager_Factory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<PersistentCookieManager> interfaceC83974a2) {
        return new WebCheckoutCookieManager_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static WebCheckoutCookieManager newInstance(EndpointProviderInterface endpointProviderInterface, PersistentCookieManager persistentCookieManager) {
        return new WebCheckoutCookieManager(endpointProviderInterface, persistentCookieManager);
    }

    @Override // xt3.InterfaceC83974a
    public WebCheckoutCookieManager get() {
        return newInstance(this.endpointProviderInterfaceProvider.get(), this.cookieManagerProvider.get());
    }
}
