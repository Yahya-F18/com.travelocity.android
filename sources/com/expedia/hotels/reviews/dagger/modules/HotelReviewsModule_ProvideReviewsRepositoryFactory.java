package com.expedia.hotels.reviews.dagger.modules;

import com.expedia.bookings.reviews.repository.ReviewsRepository;
import com.expedia.hotels.reviews.repository.ReviewsRepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelReviewsModule_ProvideReviewsRepositoryFactory implements InterfaceC86007c<ReviewsRepository> {
    private final HotelReviewsModule module;
    private final InterfaceC83974a<ReviewsRepositoryImpl> reviewsRepositoryImplProvider;

    public HotelReviewsModule_ProvideReviewsRepositoryFactory(HotelReviewsModule hotelReviewsModule, InterfaceC83974a<ReviewsRepositoryImpl> interfaceC83974a) {
        this.module = hotelReviewsModule;
        this.reviewsRepositoryImplProvider = interfaceC83974a;
    }

    public static HotelReviewsModule_ProvideReviewsRepositoryFactory create(HotelReviewsModule hotelReviewsModule, InterfaceC83974a<ReviewsRepositoryImpl> interfaceC83974a) {
        return new HotelReviewsModule_ProvideReviewsRepositoryFactory(hotelReviewsModule, interfaceC83974a);
    }

    public static ReviewsRepository provideReviewsRepository(HotelReviewsModule hotelReviewsModule, ReviewsRepositoryImpl reviewsRepositoryImpl) {
        return (ReviewsRepository) C86010f.m270122e(hotelReviewsModule.provideReviewsRepository(reviewsRepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsRepository get() {
        return provideReviewsRepository(this.module, this.reviewsRepositoryImplProvider.get());
    }
}
