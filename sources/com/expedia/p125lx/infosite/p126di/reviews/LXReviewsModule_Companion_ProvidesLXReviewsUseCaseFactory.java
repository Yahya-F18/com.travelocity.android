package com.expedia.p125lx.infosite.p126di.reviews;

import ri1.C65478d;
import ri1.InterfaceC65477c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsModule_Companion_ProvidesLXReviewsUseCaseFactory implements InterfaceC86007c<C65478d> {
    private final InterfaceC83974a<InterfaceC65477c> lxReviewsRepositoryProvider;

    public LXReviewsModule_Companion_ProvidesLXReviewsUseCaseFactory(InterfaceC83974a<InterfaceC65477c> interfaceC83974a) {
        this.lxReviewsRepositoryProvider = interfaceC83974a;
    }

    public static LXReviewsModule_Companion_ProvidesLXReviewsUseCaseFactory create(InterfaceC83974a<InterfaceC65477c> interfaceC83974a) {
        return new LXReviewsModule_Companion_ProvidesLXReviewsUseCaseFactory(interfaceC83974a);
    }

    public static C65478d providesLXReviewsUseCase(InterfaceC65477c interfaceC65477c) {
        return (C65478d) C86010f.m270122e(LXReviewsModule.INSTANCE.providesLXReviewsUseCase(interfaceC65477c));
    }

    @Override // xt3.InterfaceC83974a
    public C65478d get() {
        return providesLXReviewsUseCase(this.lxReviewsRepositoryProvider.get());
    }
}
