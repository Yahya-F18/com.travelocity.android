package com.expedia.bookings.cookiecleanup;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.ICookieManager;
import com.expedia.bookings.utils.PersistentCookieManager;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CookieCleanupManagerImpl_Factory implements InterfaceC86007c<CookieCleanupManagerImpl> {
    private final InterfaceC83974a<ICookieManager> cookieManagerProvider;
    private final InterfaceC83974a<EndpointProviderInterface> e3EndpointProviderInterfaceProvider;
    private final InterfaceC83974a<InterfaceC84103o0> ioScopeProvider;
    private final InterfaceC83974a<SystemEventLogger> loggerProvider;
    private final InterfaceC83974a<PersistentCookieManager> persistentCookieManagerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CookieCleanupManagerImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<PersistentCookieManager> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<ICookieManager> interfaceC83974a4, InterfaceC83974a<SystemEventLogger> interfaceC83974a5, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a6) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.persistentCookieManagerProvider = interfaceC83974a2;
        this.e3EndpointProviderInterfaceProvider = interfaceC83974a3;
        this.cookieManagerProvider = interfaceC83974a4;
        this.loggerProvider = interfaceC83974a5;
        this.ioScopeProvider = interfaceC83974a6;
    }

    public static CookieCleanupManagerImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<PersistentCookieManager> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<ICookieManager> interfaceC83974a4, InterfaceC83974a<SystemEventLogger> interfaceC83974a5, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a6) {
        return new CookieCleanupManagerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static CookieCleanupManagerImpl newInstance(TnLEvaluator tnLEvaluator, PersistentCookieManager persistentCookieManager, EndpointProviderInterface endpointProviderInterface, ICookieManager iCookieManager, SystemEventLogger systemEventLogger, InterfaceC84103o0 interfaceC84103o0) {
        return new CookieCleanupManagerImpl(tnLEvaluator, persistentCookieManager, endpointProviderInterface, iCookieManager, systemEventLogger, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public CookieCleanupManagerImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.persistentCookieManagerProvider.get(), this.e3EndpointProviderInterfaceProvider.get(), this.cookieManagerProvider.get(), this.loggerProvider.get(), this.ioScopeProvider.get());
    }
}
