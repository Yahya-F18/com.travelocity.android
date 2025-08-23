package com.expedia.bookings.reviews.dagger.modules;

import com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsFilterMapper;
import com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsFilterMapperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class ReviewsModule_ProvideReviewsFilterMapperFactory implements InterfaceC86007c<ReviewsFilterMapper> {
    private final InterfaceC83974a<ReviewsFilterMapperImpl> lxFilterAdapterProvider;
    private final ReviewsModule module;

    public ReviewsModule_ProvideReviewsFilterMapperFactory(ReviewsModule reviewsModule, InterfaceC83974a<ReviewsFilterMapperImpl> interfaceC83974a) {
        this.module = reviewsModule;
        this.lxFilterAdapterProvider = interfaceC83974a;
    }

    public static ReviewsModule_ProvideReviewsFilterMapperFactory create(ReviewsModule reviewsModule, InterfaceC83974a<ReviewsFilterMapperImpl> interfaceC83974a) {
        return new ReviewsModule_ProvideReviewsFilterMapperFactory(reviewsModule, interfaceC83974a);
    }

    public static ReviewsFilterMapper provideReviewsFilterMapper(ReviewsModule reviewsModule, ReviewsFilterMapperImpl reviewsFilterMapperImpl) {
        return (ReviewsFilterMapper) C86010f.m270122e(reviewsModule.provideReviewsFilterMapper(reviewsFilterMapperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsFilterMapper get() {
        return provideReviewsFilterMapper(this.module, this.lxFilterAdapterProvider.get());
    }
}
