package com.expedia.p125lx.infosite.p126di.gallery;

import xt3.InterfaceC83974a;
import yh1.C85440h;
import yh1.InterfaceC85439g;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXGalleryModule_Companion_ProvidesLXGalleryUseCaseFactory implements InterfaceC86007c<C85440h> {
    private final InterfaceC83974a<InterfaceC85439g> lxGalleryRepositoryProvider;

    public LXGalleryModule_Companion_ProvidesLXGalleryUseCaseFactory(InterfaceC83974a<InterfaceC85439g> interfaceC83974a) {
        this.lxGalleryRepositoryProvider = interfaceC83974a;
    }

    public static LXGalleryModule_Companion_ProvidesLXGalleryUseCaseFactory create(InterfaceC83974a<InterfaceC85439g> interfaceC83974a) {
        return new LXGalleryModule_Companion_ProvidesLXGalleryUseCaseFactory(interfaceC83974a);
    }

    public static C85440h providesLXGalleryUseCase(InterfaceC85439g interfaceC85439g) {
        return (C85440h) C86010f.m270122e(LXGalleryModule.INSTANCE.providesLXGalleryUseCase(interfaceC85439g));
    }

    @Override // xt3.InterfaceC83974a
    public C85440h get() {
        return providesLXGalleryUseCase(this.lxGalleryRepositoryProvider.get());
    }
}
