package com.expedia.bookings.androidcommon.onetrust;

import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class OneTrustModule_ProvideOneTrustSdkLoaderFactory implements InterfaceC86007c<OneTrustSdkLoader> {
    private final InterfaceC83974a<OneTrustSdkLoaderImpl> implProvider;
    private final OneTrustModule module;

    public OneTrustModule_ProvideOneTrustSdkLoaderFactory(OneTrustModule oneTrustModule, InterfaceC83974a<OneTrustSdkLoaderImpl> interfaceC83974a) {
        this.module = oneTrustModule;
        this.implProvider = interfaceC83974a;
    }

    public static OneTrustModule_ProvideOneTrustSdkLoaderFactory create(OneTrustModule oneTrustModule, InterfaceC83974a<OneTrustSdkLoaderImpl> interfaceC83974a) {
        return new OneTrustModule_ProvideOneTrustSdkLoaderFactory(oneTrustModule, interfaceC83974a);
    }

    public static OneTrustSdkLoader provideOneTrustSdkLoader(OneTrustModule oneTrustModule, OneTrustSdkLoaderImpl oneTrustSdkLoaderImpl) {
        return (OneTrustSdkLoader) C86010f.m270122e(oneTrustModule.provideOneTrustSdkLoader(oneTrustSdkLoaderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public OneTrustSdkLoader get() {
        return provideOneTrustSdkLoader(this.module, this.implProvider.get());
    }
}
