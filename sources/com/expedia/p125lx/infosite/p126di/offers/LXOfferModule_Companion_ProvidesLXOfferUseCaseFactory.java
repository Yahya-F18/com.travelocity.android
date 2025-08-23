package com.expedia.p125lx.infosite.p126di.offers;

import ci1.C8235k;
import ci1.InterfaceC8234j;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXOfferModule_Companion_ProvidesLXOfferUseCaseFactory implements InterfaceC86007c<C8235k> {
    private final InterfaceC83974a<InterfaceC8234j> lxOfferRepositoryProvider;

    public LXOfferModule_Companion_ProvidesLXOfferUseCaseFactory(InterfaceC83974a<InterfaceC8234j> interfaceC83974a) {
        this.lxOfferRepositoryProvider = interfaceC83974a;
    }

    public static LXOfferModule_Companion_ProvidesLXOfferUseCaseFactory create(InterfaceC83974a<InterfaceC8234j> interfaceC83974a) {
        return new LXOfferModule_Companion_ProvidesLXOfferUseCaseFactory(interfaceC83974a);
    }

    public static C8235k providesLXOfferUseCase(InterfaceC8234j interfaceC8234j) {
        return (C8235k) C86010f.m270122e(LXOfferModule.INSTANCE.providesLXOfferUseCase(interfaceC8234j));
    }

    @Override // xt3.InterfaceC83974a
    public C8235k get() {
        return providesLXOfferUseCase(this.lxOfferRepositoryProvider.get());
    }
}
