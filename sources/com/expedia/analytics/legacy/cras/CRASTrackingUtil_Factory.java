package com.expedia.analytics.legacy.cras;

import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.androidcommon.cookiemanagement.util.CookieExpiryGenerator;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.PersistentCookieManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class CRASTrackingUtil_Factory implements InterfaceC86007c<CRASTrackingUtil> {
    private final InterfaceC83974a<CookieExpiryGenerator> cookieExpiryGeneratorProvider;
    private final InterfaceC83974a<CookieManagementRefactorFeatureController> cookieManagementRefactorFeatureControllerProvider;
    private final InterfaceC83974a<PersistentCookieManager> cookieManagerProvider;
    private final InterfaceC83974a<EGCookieHandler> egCookieHandlerProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;

    public CRASTrackingUtil_Factory(InterfaceC83974a<PersistentCookieManager> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<EGCookieHandler> interfaceC83974a3, InterfaceC83974a<CookieExpiryGenerator> interfaceC83974a4, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a5) {
        this.cookieManagerProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
        this.egCookieHandlerProvider = interfaceC83974a3;
        this.cookieExpiryGeneratorProvider = interfaceC83974a4;
        this.cookieManagementRefactorFeatureControllerProvider = interfaceC83974a5;
    }

    public static CRASTrackingUtil_Factory create(InterfaceC83974a<PersistentCookieManager> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<EGCookieHandler> interfaceC83974a3, InterfaceC83974a<CookieExpiryGenerator> interfaceC83974a4, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a5) {
        return new CRASTrackingUtil_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static CRASTrackingUtil newInstance(PersistentCookieManager persistentCookieManager, EndpointProviderInterface endpointProviderInterface, EGCookieHandler eGCookieHandler, CookieExpiryGenerator cookieExpiryGenerator, CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController) {
        return new CRASTrackingUtil(persistentCookieManager, endpointProviderInterface, eGCookieHandler, cookieExpiryGenerator, cookieManagementRefactorFeatureController);
    }

    @Override // xt3.InterfaceC83974a
    public CRASTrackingUtil get() {
        return newInstance(this.cookieManagerProvider.get(), this.endpointProvider.get(), this.egCookieHandlerProvider.get(), this.cookieExpiryGeneratorProvider.get(), this.cookieManagementRefactorFeatureControllerProvider.get());
    }
}
