package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.AsynchronousPersistenceSource;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvidePersistenceProvider$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10945x54744e1f implements InterfaceC86007c<PersistenceProvider> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<AsynchronousPersistenceSource> sourceProvider;

    public C10945x54744e1f(ItinScreenModule itinScreenModule, InterfaceC83974a<AsynchronousPersistenceSource> interfaceC83974a) {
        this.module = itinScreenModule;
        this.sourceProvider = interfaceC83974a;
    }

    public static C10945x54744e1f create(ItinScreenModule itinScreenModule, InterfaceC83974a<AsynchronousPersistenceSource> interfaceC83974a) {
        return new C10945x54744e1f(itinScreenModule, interfaceC83974a);
    }

    public static PersistenceProvider providePersistenceProvider$project_travelocityRelease(ItinScreenModule itinScreenModule, AsynchronousPersistenceSource asynchronousPersistenceSource) {
        return (PersistenceProvider) C86010f.m270122e(itinScreenModule.providePersistenceProvider$project_travelocityRelease(asynchronousPersistenceSource));
    }

    @Override // xt3.InterfaceC83974a
    public PersistenceProvider get() {
        return providePersistenceProvider$project_travelocityRelease(this.module, this.sourceProvider.get());
    }
}
