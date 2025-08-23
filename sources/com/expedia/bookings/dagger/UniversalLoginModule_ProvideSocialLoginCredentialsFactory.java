package com.expedia.bookings.dagger;

import android.content.Context;
import t03.ULSocialLoginCredentials;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideSocialLoginCredentialsFactory implements InterfaceC86007c<ULSocialLoginCredentials> {
    private final InterfaceC83974a<Context> contextProvider;
    private final UniversalLoginModule module;

    public UniversalLoginModule_ProvideSocialLoginCredentialsFactory(UniversalLoginModule universalLoginModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = universalLoginModule;
        this.contextProvider = interfaceC83974a;
    }

    public static UniversalLoginModule_ProvideSocialLoginCredentialsFactory create(UniversalLoginModule universalLoginModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new UniversalLoginModule_ProvideSocialLoginCredentialsFactory(universalLoginModule, interfaceC83974a);
    }

    public static ULSocialLoginCredentials provideSocialLoginCredentials(UniversalLoginModule universalLoginModule, Context context) {
        return (ULSocialLoginCredentials) C86010f.m270122e(universalLoginModule.provideSocialLoginCredentials(context));
    }

    @Override // xt3.InterfaceC83974a
    public ULSocialLoginCredentials get() {
        return provideSocialLoginCredentials(this.module, this.contextProvider.get());
    }
}
