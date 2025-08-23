package com.expedia.p125lx.infosite.p126di.carousel;

import jh1.C36644k;
import jh1.InterfaceC36642i;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXCarouselModule_Companion_ProvideLXCarouselUseCaseFactory implements InterfaceC86007c<C36644k> {
    private final InterfaceC83974a<InterfaceC36642i> lxCarouselRepositoryProvider;

    public LXCarouselModule_Companion_ProvideLXCarouselUseCaseFactory(InterfaceC83974a<InterfaceC36642i> interfaceC83974a) {
        this.lxCarouselRepositoryProvider = interfaceC83974a;
    }

    public static LXCarouselModule_Companion_ProvideLXCarouselUseCaseFactory create(InterfaceC83974a<InterfaceC36642i> interfaceC83974a) {
        return new LXCarouselModule_Companion_ProvideLXCarouselUseCaseFactory(interfaceC83974a);
    }

    public static C36644k provideLXCarouselUseCase(InterfaceC36642i interfaceC36642i) {
        return (C36644k) C86010f.m270122e(LXCarouselModule.INSTANCE.provideLXCarouselUseCase(interfaceC36642i));
    }

    @Override // xt3.InterfaceC83974a
    public C36644k get() {
        return provideLXCarouselUseCase(this.lxCarouselRepositoryProvider.get());
    }
}
