package com.expedia.bookings.reviews.dagger.modules;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsFilterViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class ReviewsModule_ProvideReviewsFilterViewModelFactory implements InterfaceC86007c<FilterViewModel> {
    private final InterfaceC83974a<ReviewsFilterViewModel> lxFilterViewModelProvider;
    private final ReviewsModule module;

    public ReviewsModule_ProvideReviewsFilterViewModelFactory(ReviewsModule reviewsModule, InterfaceC83974a<ReviewsFilterViewModel> interfaceC83974a) {
        this.module = reviewsModule;
        this.lxFilterViewModelProvider = interfaceC83974a;
    }

    public static ReviewsModule_ProvideReviewsFilterViewModelFactory create(ReviewsModule reviewsModule, InterfaceC83974a<ReviewsFilterViewModel> interfaceC83974a) {
        return new ReviewsModule_ProvideReviewsFilterViewModelFactory(reviewsModule, interfaceC83974a);
    }

    public static FilterViewModel provideReviewsFilterViewModel(ReviewsModule reviewsModule, ReviewsFilterViewModel reviewsFilterViewModel) {
        return (FilterViewModel) C86010f.m270122e(reviewsModule.provideReviewsFilterViewModel(reviewsFilterViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public FilterViewModel get() {
        return provideReviewsFilterViewModel(this.module, this.lxFilterViewModelProvider.get());
    }
}
