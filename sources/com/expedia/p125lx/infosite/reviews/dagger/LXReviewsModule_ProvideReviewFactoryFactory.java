package com.expedia.p125lx.infosite.reviews.dagger;

import com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsFactory;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expedia.p125lx.infosite.reviews.viewmodel.LXReviewsHeaderViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsModule_ProvideReviewFactoryFactory implements InterfaceC86007c<ReviewsFactory> {
    private final InterfaceC83974a<LXReviewsHeaderViewModel> headerViewModelProvider;
    private final InterfaceC83974a<EGLayoutInflater> inflaterSourceProvider;
    private final LXReviewsModule module;
    private final InterfaceC83974a<ReviewRowViewModel> reviewRowViewModelProvider;

    public LXReviewsModule_ProvideReviewFactoryFactory(LXReviewsModule lXReviewsModule, InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<ReviewRowViewModel> interfaceC83974a2, InterfaceC83974a<LXReviewsHeaderViewModel> interfaceC83974a3) {
        this.module = lXReviewsModule;
        this.inflaterSourceProvider = interfaceC83974a;
        this.reviewRowViewModelProvider = interfaceC83974a2;
        this.headerViewModelProvider = interfaceC83974a3;
    }

    public static LXReviewsModule_ProvideReviewFactoryFactory create(LXReviewsModule lXReviewsModule, InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<ReviewRowViewModel> interfaceC83974a2, InterfaceC83974a<LXReviewsHeaderViewModel> interfaceC83974a3) {
        return new LXReviewsModule_ProvideReviewFactoryFactory(lXReviewsModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ReviewsFactory provideReviewFactory(LXReviewsModule lXReviewsModule, EGLayoutInflater eGLayoutInflater, ReviewRowViewModel reviewRowViewModel, LXReviewsHeaderViewModel lXReviewsHeaderViewModel) {
        return (ReviewsFactory) C86010f.m270122e(lXReviewsModule.provideReviewFactory(eGLayoutInflater, reviewRowViewModel, lXReviewsHeaderViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsFactory get() {
        return provideReviewFactory(this.module, this.inflaterSourceProvider.get(), this.reviewRowViewModelProvider.get(), this.headerViewModelProvider.get());
    }
}
