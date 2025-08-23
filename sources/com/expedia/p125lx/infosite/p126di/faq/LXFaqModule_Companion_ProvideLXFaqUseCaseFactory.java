package com.expedia.p125lx.infosite.p126di.faq;

import th1.C72571d;
import th1.InterfaceC72570c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXFaqModule_Companion_ProvideLXFaqUseCaseFactory implements InterfaceC86007c<C72571d> {
    private final InterfaceC83974a<InterfaceC72570c> lxFaqRepositoryProvider;

    public LXFaqModule_Companion_ProvideLXFaqUseCaseFactory(InterfaceC83974a<InterfaceC72570c> interfaceC83974a) {
        this.lxFaqRepositoryProvider = interfaceC83974a;
    }

    public static LXFaqModule_Companion_ProvideLXFaqUseCaseFactory create(InterfaceC83974a<InterfaceC72570c> interfaceC83974a) {
        return new LXFaqModule_Companion_ProvideLXFaqUseCaseFactory(interfaceC83974a);
    }

    public static C72571d provideLXFaqUseCase(InterfaceC72570c interfaceC72570c) {
        return (C72571d) C86010f.m270122e(LXFaqModule.INSTANCE.provideLXFaqUseCase(interfaceC72570c));
    }

    @Override // xt3.InterfaceC83974a
    public C72571d get() {
        return provideLXFaqUseCase(this.lxFaqRepositoryProvider.get());
    }
}
