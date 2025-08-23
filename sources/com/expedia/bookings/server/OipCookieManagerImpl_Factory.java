package com.expedia.bookings.server;

import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.utils.PersistentCookieManager;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class OipCookieManagerImpl_Factory implements InterfaceC86007c<OipCookieManagerImpl> {
    private final InterfaceC83974a<CookieManagementRefactorFeatureController> cookieManagementRefactorFeatureControllerProvider;
    private final InterfaceC83974a<InterfaceC84103o0> coroutineScopeProvider;
    private final InterfaceC83974a<EGCookieHandler> egCookieHandlerProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<PersistentCookieManager> persistentCookieProvider;

    public OipCookieManagerImpl_Factory(InterfaceC83974a<PersistentCookieManager> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a3, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a4, InterfaceC83974a<EGCookieHandler> interfaceC83974a5) {
        this.persistentCookieProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
        this.coroutineScopeProvider = interfaceC83974a3;
        this.cookieManagementRefactorFeatureControllerProvider = interfaceC83974a4;
        this.egCookieHandlerProvider = interfaceC83974a5;
    }

    public static OipCookieManagerImpl_Factory create(InterfaceC83974a<PersistentCookieManager> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a3, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a4, InterfaceC83974a<EGCookieHandler> interfaceC83974a5) {
        return new OipCookieManagerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static OipCookieManagerImpl newInstance(PersistentCookieManager persistentCookieManager, EndpointProviderInterface endpointProviderInterface, InterfaceC84103o0 interfaceC84103o0, CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController, EGCookieHandler eGCookieHandler) {
        return new OipCookieManagerImpl(persistentCookieManager, endpointProviderInterface, interfaceC84103o0, cookieManagementRefactorFeatureController, eGCookieHandler);
    }

    @Override // xt3.InterfaceC83974a
    public OipCookieManagerImpl get() {
        return newInstance(this.persistentCookieProvider.get(), this.endpointProvider.get(), this.coroutineScopeProvider.get(), this.cookieManagementRefactorFeatureControllerProvider.get(), this.egCookieHandlerProvider.get());
    }
}
