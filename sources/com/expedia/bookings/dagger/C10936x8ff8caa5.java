package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.tripstore.ItinRepo;
import com.expedia.bookings.itin.tripstore.ItinRepoInterface;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideItinRepo$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10936x8ff8caa5 implements InterfaceC86007c<ItinRepoInterface> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<ItinRepo> repoProvider;

    public C10936x8ff8caa5(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinRepo> interfaceC83974a) {
        this.module = itinScreenModule;
        this.repoProvider = interfaceC83974a;
    }

    public static C10936x8ff8caa5 create(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinRepo> interfaceC83974a) {
        return new C10936x8ff8caa5(itinScreenModule, interfaceC83974a);
    }

    public static ItinRepoInterface provideItinRepo$project_travelocityRelease(ItinScreenModule itinScreenModule, ItinRepo itinRepo) {
        return (ItinRepoInterface) C86010f.m270122e(itinScreenModule.provideItinRepo$project_travelocityRelease(itinRepo));
    }

    @Override // xt3.InterfaceC83974a
    public ItinRepoInterface get() {
        return provideItinRepo$project_travelocityRelease(this.module, this.repoProvider.get());
    }
}
