package com.expedia.p125lx.infosite.reviews.dagger;

import com.expedia.p125lx.infosite.reviews.filter.LXReviewsFilterMapper;
import com.expedia.p125lx.infosite.reviews.filter.LXReviewsFilterMapperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsModule_ProvideReviewsFilterMapperFactory implements InterfaceC86007c<LXReviewsFilterMapper> {
    private final InterfaceC83974a<LXReviewsFilterMapperImpl> lxReviewsFilterMapperImplProvider;
    private final LXReviewsModule module;

    public LXReviewsModule_ProvideReviewsFilterMapperFactory(LXReviewsModule lXReviewsModule, InterfaceC83974a<LXReviewsFilterMapperImpl> interfaceC83974a) {
        this.module = lXReviewsModule;
        this.lxReviewsFilterMapperImplProvider = interfaceC83974a;
    }

    public static LXReviewsModule_ProvideReviewsFilterMapperFactory create(LXReviewsModule lXReviewsModule, InterfaceC83974a<LXReviewsFilterMapperImpl> interfaceC83974a) {
        return new LXReviewsModule_ProvideReviewsFilterMapperFactory(lXReviewsModule, interfaceC83974a);
    }

    public static LXReviewsFilterMapper provideReviewsFilterMapper(LXReviewsModule lXReviewsModule, LXReviewsFilterMapperImpl lXReviewsFilterMapperImpl) {
        return (LXReviewsFilterMapper) C86010f.m270122e(lXReviewsModule.provideReviewsFilterMapper(lXReviewsFilterMapperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public LXReviewsFilterMapper get() {
        return provideReviewsFilterMapper(this.module, this.lxReviewsFilterMapperImplProvider.get());
    }
}
