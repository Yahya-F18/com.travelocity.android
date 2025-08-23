package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class StoriesCacheModule_ProvideAnimationShownFactory implements InterfaceC86007c<Boolean> {
    private final StoriesCacheModule module;
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public StoriesCacheModule_ProvideAnimationShownFactory(StoriesCacheModule storiesCacheModule, InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.module = storiesCacheModule;
        this.persistenceProvider = interfaceC83974a;
    }

    public static StoriesCacheModule_ProvideAnimationShownFactory create(StoriesCacheModule storiesCacheModule, InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new StoriesCacheModule_ProvideAnimationShownFactory(storiesCacheModule, interfaceC83974a);
    }

    public static boolean provideAnimationShown(StoriesCacheModule storiesCacheModule, PersistenceProvider persistenceProvider) {
        return storiesCacheModule.provideAnimationShown(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provideAnimationShown(this.module, this.persistenceProvider.get()));
    }
}
