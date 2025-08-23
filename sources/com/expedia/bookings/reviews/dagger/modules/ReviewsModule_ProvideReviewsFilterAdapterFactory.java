package com.expedia.bookings.reviews.dagger.modules;

import com.expedia.bookings.androidcommon.filters.adapter.CompositeFilterAdapter;
import com.expedia.bookings.data.hotels.SortAndFilter;
import com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsCompositeFilterAdapter;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class ReviewsModule_ProvideReviewsFilterAdapterFactory implements InterfaceC86007c<CompositeFilterAdapter<SortAndFilter>> {
    private final InterfaceC83974a<ReviewsCompositeFilterAdapter> lxFilterAdapterProvider;
    private final ReviewsModule module;

    public ReviewsModule_ProvideReviewsFilterAdapterFactory(ReviewsModule reviewsModule, InterfaceC83974a<ReviewsCompositeFilterAdapter> interfaceC83974a) {
        this.module = reviewsModule;
        this.lxFilterAdapterProvider = interfaceC83974a;
    }

    public static ReviewsModule_ProvideReviewsFilterAdapterFactory create(ReviewsModule reviewsModule, InterfaceC83974a<ReviewsCompositeFilterAdapter> interfaceC83974a) {
        return new ReviewsModule_ProvideReviewsFilterAdapterFactory(reviewsModule, interfaceC83974a);
    }

    public static CompositeFilterAdapter<SortAndFilter> provideReviewsFilterAdapter(ReviewsModule reviewsModule, ReviewsCompositeFilterAdapter reviewsCompositeFilterAdapter) {
        return (CompositeFilterAdapter) C86010f.m270122e(reviewsModule.provideReviewsFilterAdapter(reviewsCompositeFilterAdapter));
    }

    @Override // xt3.InterfaceC83974a
    public CompositeFilterAdapter<SortAndFilter> get() {
        return provideReviewsFilterAdapter(this.module, this.lxFilterAdapterProvider.get());
    }
}
