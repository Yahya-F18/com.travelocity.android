package com.expedia.hotels.reviews.recycler.adapter.items.p119vm;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.reviews.repository.ReviewsRepository;
import com.expedia.bookings.reviews.tracking.ReviewsTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelReviewRowViewModelImpl_Factory implements InterfaceC86007c<HotelReviewRowViewModelImpl> {
    private final InterfaceC83974a<ReviewsRepository> reviewsRepositoryProvider;
    private final InterfaceC83974a<ReviewsTracking> reviewsTrackingProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public HotelReviewRowViewModelImpl_Factory(InterfaceC83974a<ReviewsRepository> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<ReviewsTracking> interfaceC83974a3) {
        this.reviewsRepositoryProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.reviewsTrackingProvider = interfaceC83974a3;
    }

    public static HotelReviewRowViewModelImpl_Factory create(InterfaceC83974a<ReviewsRepository> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<ReviewsTracking> interfaceC83974a3) {
        return new HotelReviewRowViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HotelReviewRowViewModelImpl newInstance(ReviewsRepository reviewsRepository, StringSource stringSource, ReviewsTracking reviewsTracking) {
        return new HotelReviewRowViewModelImpl(reviewsRepository, stringSource, reviewsTracking);
    }

    @Override // xt3.InterfaceC83974a
    public HotelReviewRowViewModelImpl get() {
        return newInstance(this.reviewsRepositoryProvider.get(), this.stringSourceProvider.get(), this.reviewsTrackingProvider.get());
    }
}
