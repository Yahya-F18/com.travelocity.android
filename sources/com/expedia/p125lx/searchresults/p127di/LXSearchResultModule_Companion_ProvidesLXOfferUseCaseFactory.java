package com.expedia.p125lx.searchresults.p127di;

import fj1.C27351k;
import fj1.InterfaceC27350j;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LXSearchResultModule_Companion_ProvidesLXOfferUseCaseFactory implements InterfaceC86007c<C27351k> {
    private final InterfaceC83974a<InterfaceC27350j> lxSearchResultRepositoryProvider;

    public LXSearchResultModule_Companion_ProvidesLXOfferUseCaseFactory(InterfaceC83974a<InterfaceC27350j> interfaceC83974a) {
        this.lxSearchResultRepositoryProvider = interfaceC83974a;
    }

    public static LXSearchResultModule_Companion_ProvidesLXOfferUseCaseFactory create(InterfaceC83974a<InterfaceC27350j> interfaceC83974a) {
        return new LXSearchResultModule_Companion_ProvidesLXOfferUseCaseFactory(interfaceC83974a);
    }

    public static C27351k providesLXOfferUseCase(InterfaceC27350j interfaceC27350j) {
        return (C27351k) C86010f.m270122e(LXSearchResultModule.INSTANCE.providesLXOfferUseCase(interfaceC27350j));
    }

    @Override // xt3.InterfaceC83974a
    public C27351k get() {
        return providesLXOfferUseCase(this.lxSearchResultRepositoryProvider.get());
    }
}
