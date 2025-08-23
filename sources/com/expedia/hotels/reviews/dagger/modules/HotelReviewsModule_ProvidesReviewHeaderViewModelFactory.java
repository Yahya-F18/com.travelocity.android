package com.expedia.hotels.reviews.dagger.modules;

import com.expedia.bookings.reviews.recycler.adapter.ReviewsHeaderViewModel;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelReviewsModule_ProvidesReviewHeaderViewModelFactory implements InterfaceC86007c<ReviewsHeaderViewModel> {
    private final HotelReviewsModule module;

    public HotelReviewsModule_ProvidesReviewHeaderViewModelFactory(HotelReviewsModule hotelReviewsModule) {
        this.module = hotelReviewsModule;
    }

    public static HotelReviewsModule_ProvidesReviewHeaderViewModelFactory create(HotelReviewsModule hotelReviewsModule) {
        return new HotelReviewsModule_ProvidesReviewHeaderViewModelFactory(hotelReviewsModule);
    }

    public static ReviewsHeaderViewModel providesReviewHeaderViewModel(HotelReviewsModule hotelReviewsModule) {
        return (ReviewsHeaderViewModel) C86010f.m270122e(hotelReviewsModule.providesReviewHeaderViewModel());
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsHeaderViewModel get() {
        return providesReviewHeaderViewModel(this.module);
    }
}
