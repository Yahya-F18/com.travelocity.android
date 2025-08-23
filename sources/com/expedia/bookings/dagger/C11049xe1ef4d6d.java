package com.expedia.bookings.dagger;

import com.expedia.bookings.universallogin.UniversalLoginConfigurationProvider;
import com.expedia.bookings.universallogin.UniversalLoginConfigurationSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.UniversalLoginModule_ProvideUniversalLoginConfigurationProviderFactory */
/* loaded from: classes4.dex */
public final class C11049xe1ef4d6d implements InterfaceC86007c<UniversalLoginConfigurationSource> {
    private final InterfaceC83974a<UniversalLoginConfigurationProvider> implProvider;
    private final UniversalLoginModule module;

    public C11049xe1ef4d6d(UniversalLoginModule universalLoginModule, InterfaceC83974a<UniversalLoginConfigurationProvider> interfaceC83974a) {
        this.module = universalLoginModule;
        this.implProvider = interfaceC83974a;
    }

    public static C11049xe1ef4d6d create(UniversalLoginModule universalLoginModule, InterfaceC83974a<UniversalLoginConfigurationProvider> interfaceC83974a) {
        return new C11049xe1ef4d6d(universalLoginModule, interfaceC83974a);
    }

    public static UniversalLoginConfigurationSource provideUniversalLoginConfigurationProvider(UniversalLoginModule universalLoginModule, UniversalLoginConfigurationProvider universalLoginConfigurationProvider) {
        return (UniversalLoginConfigurationSource) C86010f.m270122e(universalLoginModule.provideUniversalLoginConfigurationProvider(universalLoginConfigurationProvider));
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginConfigurationSource get() {
        return provideUniversalLoginConfigurationProvider(this.module, this.implProvider.get());
    }
}
