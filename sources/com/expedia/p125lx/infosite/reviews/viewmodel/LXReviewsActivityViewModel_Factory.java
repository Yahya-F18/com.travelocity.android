package com.expedia.p125lx.infosite.reviews.viewmodel;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsRecyclerAdapter;
import com.expedia.bookings.reviews.repository.ReviewsRepository;
import com.expedia.p125lx.infosite.reviews.filter.LXReviewsFilterMapper;
import com.expedia.p125lx.infosite.reviews.tracking.LXReviewsTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsActivityViewModel_Factory implements InterfaceC86007c<LXReviewsActivityViewModel> {
    private final InterfaceC83974a<ReviewsRecyclerAdapter> adapterProvider;
    private final InterfaceC83974a<LXReviewsFilterMapper> reviewsFilterMapperProvider;
    private final InterfaceC83974a<ReviewsRepository> reviewsRepositoryProvider;
    private final InterfaceC83974a<LXReviewsTracking> reviewsTrackingProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public LXReviewsActivityViewModel_Factory(InterfaceC83974a<ReviewsRecyclerAdapter> interfaceC83974a, InterfaceC83974a<ReviewsRepository> interfaceC83974a2, InterfaceC83974a<LXReviewsFilterMapper> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<LXReviewsTracking> interfaceC83974a5) {
        this.adapterProvider = interfaceC83974a;
        this.reviewsRepositoryProvider = interfaceC83974a2;
        this.reviewsFilterMapperProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.reviewsTrackingProvider = interfaceC83974a5;
    }

    public static LXReviewsActivityViewModel_Factory create(InterfaceC83974a<ReviewsRecyclerAdapter> interfaceC83974a, InterfaceC83974a<ReviewsRepository> interfaceC83974a2, InterfaceC83974a<LXReviewsFilterMapper> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<LXReviewsTracking> interfaceC83974a5) {
        return new LXReviewsActivityViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static LXReviewsActivityViewModel newInstance(ReviewsRecyclerAdapter reviewsRecyclerAdapter, ReviewsRepository reviewsRepository, LXReviewsFilterMapper lXReviewsFilterMapper, StringSource stringSource, LXReviewsTracking lXReviewsTracking) {
        return new LXReviewsActivityViewModel(reviewsRecyclerAdapter, reviewsRepository, lXReviewsFilterMapper, stringSource, lXReviewsTracking);
    }

    @Override // xt3.InterfaceC83974a
    public LXReviewsActivityViewModel get() {
        return newInstance(this.adapterProvider.get(), this.reviewsRepositoryProvider.get(), this.reviewsFilterMapperProvider.get(), this.stringSourceProvider.get(), this.reviewsTrackingProvider.get());
    }
}
