package com.expedia.p125lx.infosite.p126di.staticDetails;

import xt3.InterfaceC83974a;
import yi1.C85503l;
import yi1.InterfaceC85502k;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.lx.infosite.di.staticDetails.LXStaticDetailsModule_Companion_ProvidesLXStaticDetailsUseCaseFactory */
/* loaded from: classes5.dex */
public final class C16051x1e0a27cb implements InterfaceC86007c<C85503l> {
    private final InterfaceC83974a<InterfaceC85502k> lxStaticDetailsRepositoryProvider;

    public C16051x1e0a27cb(InterfaceC83974a<InterfaceC85502k> interfaceC83974a) {
        this.lxStaticDetailsRepositoryProvider = interfaceC83974a;
    }

    public static C16051x1e0a27cb create(InterfaceC83974a<InterfaceC85502k> interfaceC83974a) {
        return new C16051x1e0a27cb(interfaceC83974a);
    }

    public static C85503l providesLXStaticDetailsUseCase(InterfaceC85502k interfaceC85502k) {
        return (C85503l) C86010f.m270122e(LXStaticDetailsModule.INSTANCE.providesLXStaticDetailsUseCase(interfaceC85502k));
    }

    @Override // xt3.InterfaceC83974a
    public C85503l get() {
        return providesLXStaticDetailsUseCase(this.lxStaticDetailsRepositoryProvider.get());
    }
}
