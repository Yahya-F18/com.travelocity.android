package com.expedia.hotels.reviews.dagger.modules;

import com.expedia.bookings.reviews.tracking.ReviewsTracking;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelReviewsTrackingModule_ProvideReviewsTrackingFactory implements InterfaceC86007c<ReviewsTracking> {
    private final HotelReviewsTrackingModule module;

    public HotelReviewsTrackingModule_ProvideReviewsTrackingFactory(HotelReviewsTrackingModule hotelReviewsTrackingModule) {
        this.module = hotelReviewsTrackingModule;
    }

    public static HotelReviewsTrackingModule_ProvideReviewsTrackingFactory create(HotelReviewsTrackingModule hotelReviewsTrackingModule) {
        return new HotelReviewsTrackingModule_ProvideReviewsTrackingFactory(hotelReviewsTrackingModule);
    }

    public static ReviewsTracking provideReviewsTracking(HotelReviewsTrackingModule hotelReviewsTrackingModule) {
        return (ReviewsTracking) C86010f.m270122e(hotelReviewsTrackingModule.provideReviewsTracking());
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsTracking get() {
        return provideReviewsTracking(this.module);
    }
}
