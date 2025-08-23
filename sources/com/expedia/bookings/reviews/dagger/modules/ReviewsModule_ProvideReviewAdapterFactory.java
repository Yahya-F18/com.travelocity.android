package com.expedia.bookings.reviews.dagger.modules;

import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsFactory;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsRecyclerAdapter;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class ReviewsModule_ProvideReviewAdapterFactory implements InterfaceC86007c<ReviewsRecyclerAdapter> {
    private final InterfaceC83974a<ReviewsFactory> factoryProvider;
    private final ReviewsModule module;

    public ReviewsModule_ProvideReviewAdapterFactory(ReviewsModule reviewsModule, InterfaceC83974a<ReviewsFactory> interfaceC83974a) {
        this.module = reviewsModule;
        this.factoryProvider = interfaceC83974a;
    }

    public static ReviewsModule_ProvideReviewAdapterFactory create(ReviewsModule reviewsModule, InterfaceC83974a<ReviewsFactory> interfaceC83974a) {
        return new ReviewsModule_ProvideReviewAdapterFactory(reviewsModule, interfaceC83974a);
    }

    public static ReviewsRecyclerAdapter provideReviewAdapter(ReviewsModule reviewsModule, ReviewsFactory reviewsFactory) {
        return (ReviewsRecyclerAdapter) C86010f.m270122e(reviewsModule.provideReviewAdapter(reviewsFactory));
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsRecyclerAdapter get() {
        return provideReviewAdapter(this.module, this.factoryProvider.get());
    }
}
