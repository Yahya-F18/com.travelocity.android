package com.expedia.p125lx.infosite.p126di.overview;

import li1.C44041k;
import li1.InterfaceC44039i;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXOverviewModule_Companion_ProvidesLXPDPOverviewUseCaseFactory implements InterfaceC86007c<C44041k> {
    private final InterfaceC83974a<InterfaceC44039i> lxOverviewRepositoryProvider;

    public LXOverviewModule_Companion_ProvidesLXPDPOverviewUseCaseFactory(InterfaceC83974a<InterfaceC44039i> interfaceC83974a) {
        this.lxOverviewRepositoryProvider = interfaceC83974a;
    }

    public static LXOverviewModule_Companion_ProvidesLXPDPOverviewUseCaseFactory create(InterfaceC83974a<InterfaceC44039i> interfaceC83974a) {
        return new LXOverviewModule_Companion_ProvidesLXPDPOverviewUseCaseFactory(interfaceC83974a);
    }

    public static C44041k providesLXPDPOverviewUseCase(InterfaceC44039i interfaceC44039i) {
        return (C44041k) C86010f.m270122e(LXOverviewModule.INSTANCE.providesLXPDPOverviewUseCase(interfaceC44039i));
    }

    @Override // xt3.InterfaceC83974a
    public C44041k get() {
        return providesLXPDPOverviewUseCase(this.lxOverviewRepositoryProvider.get());
    }
}
