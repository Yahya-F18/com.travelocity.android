package com.expedia.bookings.dagger;

import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.UserModule_ProvideBeginSignInRequestGoogleIdTokenRequestOptionsBuilderFactory */
/* loaded from: classes4.dex */
public final class C11053xb9b4a586 implements InterfaceC86007c<BeginSignInRequest.GoogleIdTokenRequestOptions.Builder> {
    private final UserModule module;

    public C11053xb9b4a586(UserModule userModule) {
        this.module = userModule;
    }

    public static C11053xb9b4a586 create(UserModule userModule) {
        return new C11053xb9b4a586(userModule);
    }

    public static BeginSignInRequest.GoogleIdTokenRequestOptions.Builder provideBeginSignInRequestGoogleIdTokenRequestOptionsBuilder(UserModule userModule) {
        return (BeginSignInRequest.GoogleIdTokenRequestOptions.Builder) C86010f.m270122e(userModule.provideBeginSignInRequestGoogleIdTokenRequestOptionsBuilder());
    }

    @Override // xt3.InterfaceC83974a
    public BeginSignInRequest.GoogleIdTokenRequestOptions.Builder get() {
        return provideBeginSignInRequestGoogleIdTokenRequestOptionsBuilder(this.module);
    }
}
