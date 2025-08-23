package com.expedia.bookings.androidcommon.cookiemanagement;

import com.expedia.bookings.androidcommon.cookiemanagement.util.CookieExpiryGenerator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EGCookieHandlerImpl_Factory implements InterfaceC86007c<EGCookieHandlerImpl> {
    private final InterfaceC83974a<CookieDomainNameProvider> cookieDomainNameProvider;
    private final InterfaceC83974a<CookieExpiryGenerator> cookieExpiryGeneratorProvider;
    private final InterfaceC83974a<CookieFactory> cookieFactoryProvider;
    private final InterfaceC83974a<CookieManagementRefactorFeatureController> cookieManagementRefactorFeatureControllerProvider;
    private final InterfaceC83974a<CookieMismatchChecker> cookieMismatchCheckerProvider;
    private final InterfaceC83974a<EGCookieManagementLogger> loggerProvider;
    private final InterfaceC83974a<PersistentEGCookieStore> persistentEGCookieStoreProvider;
    private final InterfaceC83974a<JDKCookieManager> runtimeEGCookieStoreProvider;

    public EGCookieHandlerImpl_Factory(InterfaceC83974a<CookieDomainNameProvider> interfaceC83974a, InterfaceC83974a<CookieFactory> interfaceC83974a2, InterfaceC83974a<CookieExpiryGenerator> interfaceC83974a3, InterfaceC83974a<JDKCookieManager> interfaceC83974a4, InterfaceC83974a<PersistentEGCookieStore> interfaceC83974a5, InterfaceC83974a<EGCookieManagementLogger> interfaceC83974a6, InterfaceC83974a<CookieMismatchChecker> interfaceC83974a7, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a8) {
        this.cookieDomainNameProvider = interfaceC83974a;
        this.cookieFactoryProvider = interfaceC83974a2;
        this.cookieExpiryGeneratorProvider = interfaceC83974a3;
        this.runtimeEGCookieStoreProvider = interfaceC83974a4;
        this.persistentEGCookieStoreProvider = interfaceC83974a5;
        this.loggerProvider = interfaceC83974a6;
        this.cookieMismatchCheckerProvider = interfaceC83974a7;
        this.cookieManagementRefactorFeatureControllerProvider = interfaceC83974a8;
    }

    public static EGCookieHandlerImpl_Factory create(InterfaceC83974a<CookieDomainNameProvider> interfaceC83974a, InterfaceC83974a<CookieFactory> interfaceC83974a2, InterfaceC83974a<CookieExpiryGenerator> interfaceC83974a3, InterfaceC83974a<JDKCookieManager> interfaceC83974a4, InterfaceC83974a<PersistentEGCookieStore> interfaceC83974a5, InterfaceC83974a<EGCookieManagementLogger> interfaceC83974a6, InterfaceC83974a<CookieMismatchChecker> interfaceC83974a7, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a8) {
        return new EGCookieHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static EGCookieHandlerImpl newInstance(CookieDomainNameProvider cookieDomainNameProvider, CookieFactory cookieFactory, CookieExpiryGenerator cookieExpiryGenerator, JDKCookieManager jDKCookieManager, PersistentEGCookieStore persistentEGCookieStore, EGCookieManagementLogger eGCookieManagementLogger, CookieMismatchChecker cookieMismatchChecker, CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController) {
        return new EGCookieHandlerImpl(cookieDomainNameProvider, cookieFactory, cookieExpiryGenerator, jDKCookieManager, persistentEGCookieStore, eGCookieManagementLogger, cookieMismatchChecker, cookieManagementRefactorFeatureController);
    }

    @Override // xt3.InterfaceC83974a
    public EGCookieHandlerImpl get() {
        return newInstance(this.cookieDomainNameProvider.get(), this.cookieFactoryProvider.get(), this.cookieExpiryGeneratorProvider.get(), this.runtimeEGCookieStoreProvider.get(), this.persistentEGCookieStoreProvider.get(), this.loggerProvider.get(), this.cookieMismatchCheckerProvider.get(), this.cookieManagementRefactorFeatureControllerProvider.get());
    }
}
