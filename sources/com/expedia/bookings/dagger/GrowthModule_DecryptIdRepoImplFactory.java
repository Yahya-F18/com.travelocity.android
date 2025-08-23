package com.expedia.bookings.dagger;

import com.expedia.bookings.growth.utils.DecryptIdRepo;
import com.expedia.bookings.growth.utils.DecryptIdRepoImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GrowthModule_DecryptIdRepoImplFactory implements InterfaceC86007c<DecryptIdRepo> {
    private final InterfaceC83974a<DecryptIdRepoImpl> implProvider;
    private final GrowthModule module;

    public GrowthModule_DecryptIdRepoImplFactory(GrowthModule growthModule, InterfaceC83974a<DecryptIdRepoImpl> interfaceC83974a) {
        this.module = growthModule;
        this.implProvider = interfaceC83974a;
    }

    public static GrowthModule_DecryptIdRepoImplFactory create(GrowthModule growthModule, InterfaceC83974a<DecryptIdRepoImpl> interfaceC83974a) {
        return new GrowthModule_DecryptIdRepoImplFactory(growthModule, interfaceC83974a);
    }

    public static DecryptIdRepo decryptIdRepoImpl(GrowthModule growthModule, DecryptIdRepoImpl decryptIdRepoImpl) {
        return (DecryptIdRepo) C86010f.m270122e(growthModule.decryptIdRepoImpl(decryptIdRepoImpl));
    }

    @Override // xt3.InterfaceC83974a
    public DecryptIdRepo get() {
        return decryptIdRepoImpl(this.module, this.implProvider.get());
    }
}
