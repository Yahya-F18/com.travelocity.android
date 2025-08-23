package com.expedia.p125lx.infosite.reviews.dagger;

import com.expedia.bookings.reviews.repository.ReviewsRepository;
import com.expedia.p125lx.infosite.reviews.services.LXReviewsRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsModule_ProvideReviewsRepositoryFactory implements InterfaceC86007c<ReviewsRepository> {
    private final LXReviewsModule module;
    private final InterfaceC83974a<LXReviewsRepository> reviewsRepositoryImplProvider;

    public LXReviewsModule_ProvideReviewsRepositoryFactory(LXReviewsModule lXReviewsModule, InterfaceC83974a<LXReviewsRepository> interfaceC83974a) {
        this.module = lXReviewsModule;
        this.reviewsRepositoryImplProvider = interfaceC83974a;
    }

    public static LXReviewsModule_ProvideReviewsRepositoryFactory create(LXReviewsModule lXReviewsModule, InterfaceC83974a<LXReviewsRepository> interfaceC83974a) {
        return new LXReviewsModule_ProvideReviewsRepositoryFactory(lXReviewsModule, interfaceC83974a);
    }

    public static ReviewsRepository provideReviewsRepository(LXReviewsModule lXReviewsModule, LXReviewsRepository lXReviewsRepository) {
        return (ReviewsRepository) C86010f.m270122e(lXReviewsModule.provideReviewsRepository(lXReviewsRepository));
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsRepository get() {
        return provideReviewsRepository(this.module, this.reviewsRepositoryImplProvider.get());
    }
}
