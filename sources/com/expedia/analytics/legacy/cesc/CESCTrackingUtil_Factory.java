package com.expedia.analytics.legacy.cesc;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.PersistentCookieManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class CESCTrackingUtil_Factory implements InterfaceC86007c<CESCTrackingUtil> {
    private final InterfaceC83974a<PersistentCookieManager> cookieManagerProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<MatchHandler> matchHandlerProvider;
    private final InterfaceC83974a<CESCPersistenceProvider> persistenceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CESCTrackingUtil_Factory(InterfaceC83974a<CESCPersistenceProvider> interfaceC83974a, InterfaceC83974a<PersistentCookieManager> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<MatchHandler> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5) {
        this.persistenceProvider = interfaceC83974a;
        this.cookieManagerProvider = interfaceC83974a2;
        this.endpointProvider = interfaceC83974a3;
        this.matchHandlerProvider = interfaceC83974a4;
        this.tnLEvaluatorProvider = interfaceC83974a5;
    }

    public static CESCTrackingUtil_Factory create(InterfaceC83974a<CESCPersistenceProvider> interfaceC83974a, InterfaceC83974a<PersistentCookieManager> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<MatchHandler> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5) {
        return new CESCTrackingUtil_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static CESCTrackingUtil newInstance(CESCPersistenceProvider cESCPersistenceProvider, PersistentCookieManager persistentCookieManager, EndpointProviderInterface endpointProviderInterface, MatchHandler matchHandler, TnLEvaluator tnLEvaluator) {
        return new CESCTrackingUtil(cESCPersistenceProvider, persistentCookieManager, endpointProviderInterface, matchHandler, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public CESCTrackingUtil get() {
        return newInstance(this.persistenceProvider.get(), this.cookieManagerProvider.get(), this.endpointProvider.get(), this.matchHandlerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
