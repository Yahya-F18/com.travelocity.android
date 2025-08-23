package com.expedia.bookings.androidcommon.cookiemanagement;

import com.expedia.bookings.androidcommon.cookiemanagement.util.CookieExpiryGenerator;
import com.expedia.bookings.androidcommon.cookiemanagement.webview.EGWebViewFeature;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.ICookieManager;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PersistentEGCookieStore_Factory implements InterfaceC86007c<PersistentEGCookieStore> {
    private final InterfaceC83974a<CookieDomainNameProvider> cookieDomainNameProvider;
    private final InterfaceC83974a<CookieExpiryGenerator> cookieExpiryGeneratorProvider;
    private final InterfaceC83974a<CookieFactory> cookieFactoryProvider;
    private final InterfaceC83974a<CookieManagementRefactorFeatureController> cookieManagementRefactorFeatureControllerProvider;
    private final InterfaceC83974a<ICookieManager> cookieManagerProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<EndpointProviderInterface> e3EndPointProvider;
    private final InterfaceC83974a<EGCookieManagementLogger> loggerProvider;
    private final InterfaceC83974a<InterfaceC84103o0> mainScopeProvider;
    private final InterfaceC83974a<EGWebViewFeature> webViewFeatureProvider;

    public PersistentEGCookieStore_Factory(InterfaceC83974a<EGCookieManagementLogger> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<CookieDomainNameProvider> interfaceC83974a3, InterfaceC83974a<ICookieManager> interfaceC83974a4, InterfaceC83974a<CookieExpiryGenerator> interfaceC83974a5, InterfaceC83974a<CookieFactory> interfaceC83974a6, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a7, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a8, InterfaceC83974a<EGWebViewFeature> interfaceC83974a9, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a10) {
        this.loggerProvider = interfaceC83974a;
        this.e3EndPointProvider = interfaceC83974a2;
        this.cookieDomainNameProvider = interfaceC83974a3;
        this.cookieManagerProvider = interfaceC83974a4;
        this.cookieExpiryGeneratorProvider = interfaceC83974a5;
        this.cookieFactoryProvider = interfaceC83974a6;
        this.deviceUserAgentIdProvider = interfaceC83974a7;
        this.mainScopeProvider = interfaceC83974a8;
        this.webViewFeatureProvider = interfaceC83974a9;
        this.cookieManagementRefactorFeatureControllerProvider = interfaceC83974a10;
    }

    public static PersistentEGCookieStore_Factory create(InterfaceC83974a<EGCookieManagementLogger> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<CookieDomainNameProvider> interfaceC83974a3, InterfaceC83974a<ICookieManager> interfaceC83974a4, InterfaceC83974a<CookieExpiryGenerator> interfaceC83974a5, InterfaceC83974a<CookieFactory> interfaceC83974a6, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a7, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a8, InterfaceC83974a<EGWebViewFeature> interfaceC83974a9, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a10) {
        return new PersistentEGCookieStore_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static PersistentEGCookieStore newInstance(EGCookieManagementLogger eGCookieManagementLogger, EndpointProviderInterface endpointProviderInterface, CookieDomainNameProvider cookieDomainNameProvider, ICookieManager iCookieManager, CookieExpiryGenerator cookieExpiryGenerator, CookieFactory cookieFactory, DeviceUserAgentIdProvider deviceUserAgentIdProvider, InterfaceC84103o0 interfaceC84103o0, EGWebViewFeature eGWebViewFeature, CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController) {
        return new PersistentEGCookieStore(eGCookieManagementLogger, endpointProviderInterface, cookieDomainNameProvider, iCookieManager, cookieExpiryGenerator, cookieFactory, deviceUserAgentIdProvider, interfaceC84103o0, eGWebViewFeature, cookieManagementRefactorFeatureController);
    }

    @Override // xt3.InterfaceC83974a
    public PersistentEGCookieStore get() {
        return newInstance(this.loggerProvider.get(), this.e3EndPointProvider.get(), this.cookieDomainNameProvider.get(), this.cookieManagerProvider.get(), this.cookieExpiryGeneratorProvider.get(), this.cookieFactoryProvider.get(), this.deviceUserAgentIdProvider.get(), this.mainScopeProvider.get(), this.webViewFeatureProvider.get(), this.cookieManagementRefactorFeatureControllerProvider.get());
    }
}
