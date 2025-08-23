package com.expedia.profile.dagger;

import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.dashboard.UniversalProfileContextProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class UPContextModule_ProvideUniversalProfileContextProviderFactory implements InterfaceC86007c<UniversalProfileContextProvider> {
    private final UPContextModule module;
    private final InterfaceC83974a<UniversalProfileContextProviderImpl> universalProfileContextProvider;

    public UPContextModule_ProvideUniversalProfileContextProviderFactory(UPContextModule uPContextModule, InterfaceC83974a<UniversalProfileContextProviderImpl> interfaceC83974a) {
        this.module = uPContextModule;
        this.universalProfileContextProvider = interfaceC83974a;
    }

    public static UPContextModule_ProvideUniversalProfileContextProviderFactory create(UPContextModule uPContextModule, InterfaceC83974a<UniversalProfileContextProviderImpl> interfaceC83974a) {
        return new UPContextModule_ProvideUniversalProfileContextProviderFactory(uPContextModule, interfaceC83974a);
    }

    public static UniversalProfileContextProvider provideUniversalProfileContextProvider(UPContextModule uPContextModule, UniversalProfileContextProviderImpl universalProfileContextProviderImpl) {
        return (UniversalProfileContextProvider) C86010f.m270122e(uPContextModule.provideUniversalProfileContextProvider(universalProfileContextProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public UniversalProfileContextProvider get() {
        return provideUniversalProfileContextProvider(this.module, this.universalProfileContextProvider.get());
    }
}
