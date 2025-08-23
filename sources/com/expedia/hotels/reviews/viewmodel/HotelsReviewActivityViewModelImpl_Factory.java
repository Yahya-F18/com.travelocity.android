package com.expedia.hotels.reviews.viewmodel;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsRecyclerAdapter;
import com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsFilterMapper;
import com.expedia.bookings.reviews.repository.ReviewsRepository;
import com.expedia.bookings.reviews.tracking.ReviewsTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelsReviewActivityViewModelImpl_Factory implements InterfaceC86007c<HotelsReviewActivityViewModelImpl> {
    private final InterfaceC83974a<ReviewsRecyclerAdapter> adapterProvider;
    private final InterfaceC83974a<ReviewsFilterMapper> reviewsFilterMapperProvider;
    private final InterfaceC83974a<ReviewsRepository> reviewsRepositoryProvider;
    private final InterfaceC83974a<ReviewsTracking> reviewsTrackingProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public HotelsReviewActivityViewModelImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<ReviewsRecyclerAdapter> interfaceC83974a2, InterfaceC83974a<ReviewsRepository> interfaceC83974a3, InterfaceC83974a<ReviewsFilterMapper> interfaceC83974a4, InterfaceC83974a<ReviewsTracking> interfaceC83974a5) {
        this.stringSourceProvider = interfaceC83974a;
        this.adapterProvider = interfaceC83974a2;
        this.reviewsRepositoryProvider = interfaceC83974a3;
        this.reviewsFilterMapperProvider = interfaceC83974a4;
        this.reviewsTrackingProvider = interfaceC83974a5;
    }

    public static HotelsReviewActivityViewModelImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<ReviewsRecyclerAdapter> interfaceC83974a2, InterfaceC83974a<ReviewsRepository> interfaceC83974a3, InterfaceC83974a<ReviewsFilterMapper> interfaceC83974a4, InterfaceC83974a<ReviewsTracking> interfaceC83974a5) {
        return new HotelsReviewActivityViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static HotelsReviewActivityViewModelImpl newInstance(StringSource stringSource, ReviewsRecyclerAdapter reviewsRecyclerAdapter, ReviewsRepository reviewsRepository, ReviewsFilterMapper reviewsFilterMapper, ReviewsTracking reviewsTracking) {
        return new HotelsReviewActivityViewModelImpl(stringSource, reviewsRecyclerAdapter, reviewsRepository, reviewsFilterMapper, reviewsTracking);
    }

    @Override // xt3.InterfaceC83974a
    public HotelsReviewActivityViewModelImpl get() {
        return newInstance(this.stringSourceProvider.get(), this.adapterProvider.get(), this.reviewsRepositoryProvider.get(), this.reviewsFilterMapperProvider.get(), this.reviewsTrackingProvider.get());
    }
}
