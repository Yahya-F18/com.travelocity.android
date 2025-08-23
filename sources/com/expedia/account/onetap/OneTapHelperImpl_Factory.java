package com.expedia.account.onetap;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class OneTapHelperImpl_Factory implements InterfaceC86007c<OneTapHelperImpl> {
    private final InterfaceC83974a<GMSIdentityHelper> gmsIdentityHelperProvider;
    private final InterfaceC83974a<OneTapSignInRequestBuilder> oneTapSignInRequestBuilderProvider;

    public OneTapHelperImpl_Factory(InterfaceC83974a<GMSIdentityHelper> interfaceC83974a, InterfaceC83974a<OneTapSignInRequestBuilder> interfaceC83974a2) {
        this.gmsIdentityHelperProvider = interfaceC83974a;
        this.oneTapSignInRequestBuilderProvider = interfaceC83974a2;
    }

    public static OneTapHelperImpl_Factory create(InterfaceC83974a<GMSIdentityHelper> interfaceC83974a, InterfaceC83974a<OneTapSignInRequestBuilder> interfaceC83974a2) {
        return new OneTapHelperImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static OneTapHelperImpl newInstance(GMSIdentityHelper gMSIdentityHelper, OneTapSignInRequestBuilder oneTapSignInRequestBuilder) {
        return new OneTapHelperImpl(gMSIdentityHelper, oneTapSignInRequestBuilder);
    }

    @Override // xt3.InterfaceC83974a
    public OneTapHelperImpl get() {
        return newInstance(this.gmsIdentityHelperProvider.get(), this.oneTapSignInRequestBuilderProvider.get());
    }
}
