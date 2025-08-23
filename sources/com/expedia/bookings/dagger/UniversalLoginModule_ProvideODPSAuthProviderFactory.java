package com.expedia.bookings.dagger;

import android.content.Context;
import t82.C71890g;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideODPSAuthProviderFactory implements InterfaceC86007c<C71890g> {
    private final InterfaceC83974a<Context> contextProvider;
    private final UniversalLoginModule module;

    public UniversalLoginModule_ProvideODPSAuthProviderFactory(UniversalLoginModule universalLoginModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = universalLoginModule;
        this.contextProvider = interfaceC83974a;
    }

    public static UniversalLoginModule_ProvideODPSAuthProviderFactory create(UniversalLoginModule universalLoginModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new UniversalLoginModule_ProvideODPSAuthProviderFactory(universalLoginModule, interfaceC83974a);
    }

    public static C71890g provideODPSAuthProvider(UniversalLoginModule universalLoginModule, Context context) {
        return (C71890g) C86010f.m270122e(universalLoginModule.provideODPSAuthProvider(context));
    }

    @Override // xt3.InterfaceC83974a
    public C71890g get() {
        return provideODPSAuthProvider(this.module, this.contextProvider.get());
    }
}
