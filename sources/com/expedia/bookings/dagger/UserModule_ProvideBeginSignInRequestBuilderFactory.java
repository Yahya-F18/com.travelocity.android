package com.expedia.bookings.dagger;

import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideBeginSignInRequestBuilderFactory implements InterfaceC86007c<BeginSignInRequest.Builder> {
    private final UserModule module;

    public UserModule_ProvideBeginSignInRequestBuilderFactory(UserModule userModule) {
        this.module = userModule;
    }

    public static UserModule_ProvideBeginSignInRequestBuilderFactory create(UserModule userModule) {
        return new UserModule_ProvideBeginSignInRequestBuilderFactory(userModule);
    }

    public static BeginSignInRequest.Builder provideBeginSignInRequestBuilder(UserModule userModule) {
        return (BeginSignInRequest.Builder) C86010f.m270122e(userModule.provideBeginSignInRequestBuilder());
    }

    @Override // xt3.InterfaceC83974a
    public BeginSignInRequest.Builder get() {
        return provideBeginSignInRequestBuilder(this.module);
    }
}
