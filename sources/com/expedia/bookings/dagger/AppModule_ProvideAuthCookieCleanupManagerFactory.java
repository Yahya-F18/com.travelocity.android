package com.expedia.bookings.dagger;

import com.expedia.bookings.cookiemanagement.AuthCookieCleanupManager;
import com.expedia.bookings.cookiemanagement.AuthCookieCleanupManagerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAuthCookieCleanupManagerFactory implements InterfaceC86007c<AuthCookieCleanupManager> {
    private final InterfaceC83974a<AuthCookieCleanupManagerImpl> implProvider;

    public AppModule_ProvideAuthCookieCleanupManagerFactory(InterfaceC83974a<AuthCookieCleanupManagerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideAuthCookieCleanupManagerFactory create(InterfaceC83974a<AuthCookieCleanupManagerImpl> interfaceC83974a) {
        return new AppModule_ProvideAuthCookieCleanupManagerFactory(interfaceC83974a);
    }

    public static AuthCookieCleanupManager provideAuthCookieCleanupManager(AuthCookieCleanupManagerImpl authCookieCleanupManagerImpl) {
        return (AuthCookieCleanupManager) C86010f.m270122e(AppModule.INSTANCE.provideAuthCookieCleanupManager(authCookieCleanupManagerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AuthCookieCleanupManager get() {
        return provideAuthCookieCleanupManager(this.implProvider.get());
    }
}
