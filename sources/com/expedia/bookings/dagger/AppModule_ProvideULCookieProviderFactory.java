package com.expedia.bookings.dagger;

import com.expedia.bookings.universallogin.ULCookieProviderImpl;
import com.expedia.bookings.universallogin.ULCookiesProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideULCookieProviderFactory implements InterfaceC86007c<ULCookiesProvider> {
    private final InterfaceC83974a<ULCookieProviderImpl> implProvider;

    public AppModule_ProvideULCookieProviderFactory(InterfaceC83974a<ULCookieProviderImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideULCookieProviderFactory create(InterfaceC83974a<ULCookieProviderImpl> interfaceC83974a) {
        return new AppModule_ProvideULCookieProviderFactory(interfaceC83974a);
    }

    public static ULCookiesProvider provideULCookieProvider(ULCookieProviderImpl uLCookieProviderImpl) {
        return (ULCookiesProvider) C86010f.m270122e(AppModule.INSTANCE.provideULCookieProvider(uLCookieProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ULCookiesProvider get() {
        return provideULCookieProvider(this.implProvider.get());
    }
}
