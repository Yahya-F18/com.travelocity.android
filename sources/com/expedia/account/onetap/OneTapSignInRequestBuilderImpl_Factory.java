package com.expedia.account.onetap;

import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class OneTapSignInRequestBuilderImpl_Factory implements InterfaceC86007c<OneTapSignInRequestBuilderImpl> {
    private final InterfaceC83974a<BeginSignInRequest.GoogleIdTokenRequestOptions.Builder> beginSignInRequestGoogleIdTokenRequestOptionsBuilderProvider;
    private final InterfaceC83974a<BeginSignInRequest.PasswordRequestOptions.Builder> beginSignInRequestPasswordOptionsBuilderProvider;
    private final InterfaceC83974a<BeginSignInRequest.Builder> beginSignRequestBuilderProvider;
    private final InterfaceC83974a<String> googleClientIdProvider;

    public OneTapSignInRequestBuilderImpl_Factory(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<BeginSignInRequest.Builder> interfaceC83974a2, InterfaceC83974a<BeginSignInRequest.PasswordRequestOptions.Builder> interfaceC83974a3, InterfaceC83974a<BeginSignInRequest.GoogleIdTokenRequestOptions.Builder> interfaceC83974a4) {
        this.googleClientIdProvider = interfaceC83974a;
        this.beginSignRequestBuilderProvider = interfaceC83974a2;
        this.beginSignInRequestPasswordOptionsBuilderProvider = interfaceC83974a3;
        this.beginSignInRequestGoogleIdTokenRequestOptionsBuilderProvider = interfaceC83974a4;
    }

    public static OneTapSignInRequestBuilderImpl_Factory create(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<BeginSignInRequest.Builder> interfaceC83974a2, InterfaceC83974a<BeginSignInRequest.PasswordRequestOptions.Builder> interfaceC83974a3, InterfaceC83974a<BeginSignInRequest.GoogleIdTokenRequestOptions.Builder> interfaceC83974a4) {
        return new OneTapSignInRequestBuilderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static OneTapSignInRequestBuilderImpl newInstance(String str, BeginSignInRequest.Builder builder, BeginSignInRequest.PasswordRequestOptions.Builder builder2, BeginSignInRequest.GoogleIdTokenRequestOptions.Builder builder3) {
        return new OneTapSignInRequestBuilderImpl(str, builder, builder2, builder3);
    }

    @Override // xt3.InterfaceC83974a
    public OneTapSignInRequestBuilderImpl get() {
        return newInstance(this.googleClientIdProvider.get(), this.beginSignRequestBuilderProvider.get(), this.beginSignInRequestPasswordOptionsBuilderProvider.get(), this.beginSignInRequestGoogleIdTokenRequestOptionsBuilderProvider.get());
    }
}
