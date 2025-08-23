package com.expedia.communications.dagger;

import com.expedia.bookings.androidcommon.utils.AsynchronousPersistenceSource;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationsModule_ProvidePersistenceProvider$communications_releaseFactory */
/* loaded from: classes5.dex */
public final class C14136x8c7b8ae6 implements InterfaceC86007c<PersistenceProvider> {
    private final InterfaceC83974a<AsynchronousPersistenceSource> implProvider;
    private final CommunicationsModule module;

    public C14136x8c7b8ae6(CommunicationsModule communicationsModule, InterfaceC83974a<AsynchronousPersistenceSource> interfaceC83974a) {
        this.module = communicationsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14136x8c7b8ae6 create(CommunicationsModule communicationsModule, InterfaceC83974a<AsynchronousPersistenceSource> interfaceC83974a) {
        return new C14136x8c7b8ae6(communicationsModule, interfaceC83974a);
    }

    public static PersistenceProvider providePersistenceProvider$communications_release(CommunicationsModule communicationsModule, AsynchronousPersistenceSource asynchronousPersistenceSource) {
        return (PersistenceProvider) C86010f.m270122e(communicationsModule.providePersistenceProvider$communications_release(asynchronousPersistenceSource));
    }

    @Override // xt3.InterfaceC83974a
    public PersistenceProvider get() {
        return providePersistenceProvider$communications_release(this.module, this.implProvider.get());
    }
}
