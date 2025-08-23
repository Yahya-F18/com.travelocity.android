package com.expedia.bookings.androidcommon.signin;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SignInCardLazyBlockComposer_Factory implements InterfaceC86007c<SignInCardLazyBlockComposer> {
    private final InterfaceC83974a<SignInCardBlockComposer> composerProvider;

    public SignInCardLazyBlockComposer_Factory(InterfaceC83974a<SignInCardBlockComposer> interfaceC83974a) {
        this.composerProvider = interfaceC83974a;
    }

    public static SignInCardLazyBlockComposer_Factory create(InterfaceC83974a<SignInCardBlockComposer> interfaceC83974a) {
        return new SignInCardLazyBlockComposer_Factory(interfaceC83974a);
    }

    public static SignInCardLazyBlockComposer newInstance(SignInCardBlockComposer signInCardBlockComposer) {
        return new SignInCardLazyBlockComposer(signInCardBlockComposer);
    }

    @Override // xt3.InterfaceC83974a
    public SignInCardLazyBlockComposer get() {
        return newInstance(this.composerProvider.get());
    }
}
