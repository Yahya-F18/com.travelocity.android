package com.expedia.bookings.dagger;

import com.expedia.bookings.growth.utils.ShareRepo;
import com.expedia.bookings.growth.utils.ShareRepoImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GrowthModule_ShareRepoFactory implements InterfaceC86007c<ShareRepo> {
    private final InterfaceC83974a<ShareRepoImpl> implProvider;
    private final GrowthModule module;

    public GrowthModule_ShareRepoFactory(GrowthModule growthModule, InterfaceC83974a<ShareRepoImpl> interfaceC83974a) {
        this.module = growthModule;
        this.implProvider = interfaceC83974a;
    }

    public static GrowthModule_ShareRepoFactory create(GrowthModule growthModule, InterfaceC83974a<ShareRepoImpl> interfaceC83974a) {
        return new GrowthModule_ShareRepoFactory(growthModule, interfaceC83974a);
    }

    public static ShareRepo shareRepo(GrowthModule growthModule, ShareRepoImpl shareRepoImpl) {
        return (ShareRepo) C86010f.m270122e(growthModule.shareRepo(shareRepoImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ShareRepo get() {
        return shareRepo(this.module, this.implProvider.get());
    }
}
