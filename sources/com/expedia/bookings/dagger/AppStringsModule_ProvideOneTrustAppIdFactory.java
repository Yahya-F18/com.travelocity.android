package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppStringsModule_ProvideOneTrustAppIdFactory implements InterfaceC86007c<String> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public AppStringsModule_ProvideOneTrustAppIdFactory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static AppStringsModule_ProvideOneTrustAppIdFactory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new AppStringsModule_ProvideOneTrustAppIdFactory(interfaceC83974a);
    }

    public static String provideOneTrustAppId(StringSource stringSource) {
        return (String) C86010f.m270122e(AppStringsModule.INSTANCE.provideOneTrustAppId(stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideOneTrustAppId(this.stringSourceProvider.get());
    }
}
