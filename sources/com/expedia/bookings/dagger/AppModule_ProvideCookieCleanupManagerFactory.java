package com.expedia.bookings.dagger;

import com.expedia.bookings.cookiecleanup.CookieCleanupManager;
import com.expedia.bookings.cookiecleanup.CookieCleanupManagerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideCookieCleanupManagerFactory implements InterfaceC86007c<CookieCleanupManager> {
    private final InterfaceC83974a<CookieCleanupManagerImpl> cookieCleanupManagerProvider;

    public AppModule_ProvideCookieCleanupManagerFactory(InterfaceC83974a<CookieCleanupManagerImpl> interfaceC83974a) {
        this.cookieCleanupManagerProvider = interfaceC83974a;
    }

    public static AppModule_ProvideCookieCleanupManagerFactory create(InterfaceC83974a<CookieCleanupManagerImpl> interfaceC83974a) {
        return new AppModule_ProvideCookieCleanupManagerFactory(interfaceC83974a);
    }

    public static CookieCleanupManager provideCookieCleanupManager(CookieCleanupManagerImpl cookieCleanupManagerImpl) {
        return (CookieCleanupManager) C86010f.m270122e(AppModule.INSTANCE.provideCookieCleanupManager(cookieCleanupManagerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CookieCleanupManager get() {
        return provideCookieCleanupManager(this.cookieCleanupManagerProvider.get());
    }
}
