package com.expedia.bookings.dagger;

import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.UserModule_ProvideBeginSignInRequestPasswordOptionsBuilderFactory */
/* loaded from: classes4.dex */
public final class C11054x379c51b5 implements InterfaceC86007c<BeginSignInRequest.PasswordRequestOptions.Builder> {
    private final UserModule module;

    public C11054x379c51b5(UserModule userModule) {
        this.module = userModule;
    }

    public static C11054x379c51b5 create(UserModule userModule) {
        return new C11054x379c51b5(userModule);
    }

    public static BeginSignInRequest.PasswordRequestOptions.Builder provideBeginSignInRequestPasswordOptionsBuilder(UserModule userModule) {
        return (BeginSignInRequest.PasswordRequestOptions.Builder) C86010f.m270122e(userModule.provideBeginSignInRequestPasswordOptionsBuilder());
    }

    @Override // xt3.InterfaceC83974a
    public BeginSignInRequest.PasswordRequestOptions.Builder get() {
        return provideBeginSignInRequestPasswordOptionsBuilder(this.module);
    }
}
