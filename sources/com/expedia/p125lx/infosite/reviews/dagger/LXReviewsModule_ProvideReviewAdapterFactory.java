package com.expedia.p125lx.infosite.reviews.dagger;

import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsFactory;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsRecyclerAdapter;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsModule_ProvideReviewAdapterFactory implements InterfaceC86007c<ReviewsRecyclerAdapter> {
    private final InterfaceC83974a<ReviewsFactory> factoryProvider;
    private final LXReviewsModule module;

    public LXReviewsModule_ProvideReviewAdapterFactory(LXReviewsModule lXReviewsModule, InterfaceC83974a<ReviewsFactory> interfaceC83974a) {
        this.module = lXReviewsModule;
        this.factoryProvider = interfaceC83974a;
    }

    public static LXReviewsModule_ProvideReviewAdapterFactory create(LXReviewsModule lXReviewsModule, InterfaceC83974a<ReviewsFactory> interfaceC83974a) {
        return new LXReviewsModule_ProvideReviewAdapterFactory(lXReviewsModule, interfaceC83974a);
    }

    public static ReviewsRecyclerAdapter provideReviewAdapter(LXReviewsModule lXReviewsModule, ReviewsFactory reviewsFactory) {
        return (ReviewsRecyclerAdapter) C86010f.m270122e(lXReviewsModule.provideReviewAdapter(reviewsFactory));
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsRecyclerAdapter get() {
        return provideReviewAdapter(this.module, this.factoryProvider.get());
    }
}
