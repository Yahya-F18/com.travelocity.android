package com.expedia.bookings.privacy.gdpr;

import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.server.OipCookieManager;
import com.expedia.bookings.utils.PersistentCookieManager;
import com.expedia.bookings.utils.WaitForTrackingInitialized;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AdTrackingController_Factory implements InterfaceC86007c<AdTrackingController> {
    private final InterfaceC83974a<CookieManagementRefactorFeatureController> cookieManagementRefactorFeatureControllerProvider;
    private final InterfaceC83974a<EGCookieHandler> egCookieHandlerProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<GdprConsentManager> gdprConsentManagerProvider;
    private final InterfaceC83974a<OipCookieManager> oipCookieManagerProvider;
    private final InterfaceC83974a<PersistentCookieManager> persistentCookieManagerProvider;
    private final InterfaceC83974a<InterfaceC84103o0> scopeProvider;
    private final InterfaceC83974a<WaitForTrackingInitialized> waitForTrackingInitializedProvider;

    public AdTrackingController_Factory(InterfaceC83974a<WaitForTrackingInitialized> interfaceC83974a, InterfaceC83974a<OipCookieManager> interfaceC83974a2, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a3, InterfaceC83974a<GdprConsentManager> interfaceC83974a4, InterfaceC83974a<PersistentCookieManager> interfaceC83974a5, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a6, InterfaceC83974a<EGCookieHandler> interfaceC83974a7, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a8) {
        this.waitForTrackingInitializedProvider = interfaceC83974a;
        this.oipCookieManagerProvider = interfaceC83974a2;
        this.scopeProvider = interfaceC83974a3;
        this.gdprConsentManagerProvider = interfaceC83974a4;
        this.persistentCookieManagerProvider = interfaceC83974a5;
        this.endpointProvider = interfaceC83974a6;
        this.egCookieHandlerProvider = interfaceC83974a7;
        this.cookieManagementRefactorFeatureControllerProvider = interfaceC83974a8;
    }

    public static AdTrackingController_Factory create(InterfaceC83974a<WaitForTrackingInitialized> interfaceC83974a, InterfaceC83974a<OipCookieManager> interfaceC83974a2, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a3, InterfaceC83974a<GdprConsentManager> interfaceC83974a4, InterfaceC83974a<PersistentCookieManager> interfaceC83974a5, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a6, InterfaceC83974a<EGCookieHandler> interfaceC83974a7, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a8) {
        return new AdTrackingController_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static AdTrackingController newInstance(WaitForTrackingInitialized waitForTrackingInitialized, OipCookieManager oipCookieManager, InterfaceC84103o0 interfaceC84103o0, GdprConsentManager gdprConsentManager, PersistentCookieManager persistentCookieManager, EndpointProviderInterface endpointProviderInterface, EGCookieHandler eGCookieHandler, CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController) {
        return new AdTrackingController(waitForTrackingInitialized, oipCookieManager, interfaceC84103o0, gdprConsentManager, persistentCookieManager, endpointProviderInterface, eGCookieHandler, cookieManagementRefactorFeatureController);
    }

    @Override // xt3.InterfaceC83974a
    public AdTrackingController get() {
        return newInstance(this.waitForTrackingInitializedProvider.get(), this.oipCookieManagerProvider.get(), this.scopeProvider.get(), this.gdprConsentManagerProvider.get(), this.persistentCookieManagerProvider.get(), this.endpointProvider.get(), this.egCookieHandlerProvider.get(), this.cookieManagementRefactorFeatureControllerProvider.get());
    }
}
