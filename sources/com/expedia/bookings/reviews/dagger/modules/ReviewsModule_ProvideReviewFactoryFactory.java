package com.expedia.bookings.reviews.dagger.modules;

import com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel;
import com.expedia.bookings.reviews.recycler.adapter.ReviewsHeaderViewModel;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsFactory;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class ReviewsModule_ProvideReviewFactoryFactory implements InterfaceC86007c<ReviewsFactory> {
    private final InterfaceC83974a<ReviewsHeaderViewModel> headerViewModelProvider;
    private final InterfaceC83974a<EGLayoutInflater> inflaterSourceProvider;
    private final ReviewsModule module;
    private final InterfaceC83974a<ReviewRowViewModel> reviewRowViewModelProvider;

    public ReviewsModule_ProvideReviewFactoryFactory(ReviewsModule reviewsModule, InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<ReviewRowViewModel> interfaceC83974a2, InterfaceC83974a<ReviewsHeaderViewModel> interfaceC83974a3) {
        this.module = reviewsModule;
        this.inflaterSourceProvider = interfaceC83974a;
        this.reviewRowViewModelProvider = interfaceC83974a2;
        this.headerViewModelProvider = interfaceC83974a3;
    }

    public static ReviewsModule_ProvideReviewFactoryFactory create(ReviewsModule reviewsModule, InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<ReviewRowViewModel> interfaceC83974a2, InterfaceC83974a<ReviewsHeaderViewModel> interfaceC83974a3) {
        return new ReviewsModule_ProvideReviewFactoryFactory(reviewsModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ReviewsFactory provideReviewFactory(ReviewsModule reviewsModule, EGLayoutInflater eGLayoutInflater, ReviewRowViewModel reviewRowViewModel, ReviewsHeaderViewModel reviewsHeaderViewModel) {
        return (ReviewsFactory) C86010f.m270122e(reviewsModule.provideReviewFactory(eGLayoutInflater, reviewRowViewModel, reviewsHeaderViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsFactory get() {
        return provideReviewFactory(this.module, this.inflaterSourceProvider.get(), this.reviewRowViewModelProvider.get(), this.headerViewModelProvider.get());
    }
}
