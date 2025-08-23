package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.account.onetap.OneTapSignInRequestBuilder;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideOneTapSignInRequestBuilderFactory implements InterfaceC86007c<OneTapSignInRequestBuilder> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<BeginSignInRequest.GoogleIdTokenRequestOptions.Builder> googleIdTokenRequestOptionsBuilderProvider;
    private final UserModule module;
    private final InterfaceC83974a<BeginSignInRequest.PasswordRequestOptions.Builder> passwordOptionsBuilderProvider;
    private final InterfaceC83974a<BeginSignInRequest.Builder> signInRequestBuilderProvider;

    public UserModule_ProvideOneTapSignInRequestBuilderFactory(UserModule userModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<BeginSignInRequest.Builder> interfaceC83974a2, InterfaceC83974a<BeginSignInRequest.PasswordRequestOptions.Builder> interfaceC83974a3, InterfaceC83974a<BeginSignInRequest.GoogleIdTokenRequestOptions.Builder> interfaceC83974a4) {
        this.module = userModule;
        this.contextProvider = interfaceC83974a;
        this.signInRequestBuilderProvider = interfaceC83974a2;
        this.passwordOptionsBuilderProvider = interfaceC83974a3;
        this.googleIdTokenRequestOptionsBuilderProvider = interfaceC83974a4;
    }

    public static UserModule_ProvideOneTapSignInRequestBuilderFactory create(UserModule userModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<BeginSignInRequest.Builder> interfaceC83974a2, InterfaceC83974a<BeginSignInRequest.PasswordRequestOptions.Builder> interfaceC83974a3, InterfaceC83974a<BeginSignInRequest.GoogleIdTokenRequestOptions.Builder> interfaceC83974a4) {
        return new UserModule_ProvideOneTapSignInRequestBuilderFactory(userModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static OneTapSignInRequestBuilder provideOneTapSignInRequestBuilder(UserModule userModule, Context context, BeginSignInRequest.Builder builder, BeginSignInRequest.PasswordRequestOptions.Builder builder2, BeginSignInRequest.GoogleIdTokenRequestOptions.Builder builder3) {
        return (OneTapSignInRequestBuilder) C86010f.m270122e(userModule.provideOneTapSignInRequestBuilder(context, builder, builder2, builder3));
    }

    @Override // xt3.InterfaceC83974a
    public OneTapSignInRequestBuilder get() {
        return provideOneTapSignInRequestBuilder(this.module, this.contextProvider.get(), this.signInRequestBuilderProvider.get(), this.passwordOptionsBuilderProvider.get(), this.googleIdTokenRequestOptionsBuilderProvider.get());
    }
}
