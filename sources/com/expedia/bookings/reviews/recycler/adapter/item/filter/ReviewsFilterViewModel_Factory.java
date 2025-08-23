package com.expedia.bookings.reviews.recycler.adapter.item.filter;

import com.expedia.bookings.androidcommon.filters.adapter.CompositeFilterAdapter;
import com.expedia.bookings.data.hotels.SortAndFilter;
import com.expedia.bookings.reviews.tracking.ReviewsTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class ReviewsFilterViewModel_Factory implements InterfaceC86007c<ReviewsFilterViewModel> {
    private final InterfaceC83974a<CompositeFilterAdapter<SortAndFilter>> adapterProvider;
    private final InterfaceC83974a<ReviewsFilterMapper> reviewsFilterMapperProvider;
    private final InterfaceC83974a<ReviewsTracking> reviewsTrackingProvider;

    public ReviewsFilterViewModel_Factory(InterfaceC83974a<CompositeFilterAdapter<SortAndFilter>> interfaceC83974a, InterfaceC83974a<ReviewsFilterMapper> interfaceC83974a2, InterfaceC83974a<ReviewsTracking> interfaceC83974a3) {
        this.adapterProvider = interfaceC83974a;
        this.reviewsFilterMapperProvider = interfaceC83974a2;
        this.reviewsTrackingProvider = interfaceC83974a3;
    }

    public static ReviewsFilterViewModel_Factory create(InterfaceC83974a<CompositeFilterAdapter<SortAndFilter>> interfaceC83974a, InterfaceC83974a<ReviewsFilterMapper> interfaceC83974a2, InterfaceC83974a<ReviewsTracking> interfaceC83974a3) {
        return new ReviewsFilterViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ReviewsFilterViewModel newInstance(CompositeFilterAdapter<SortAndFilter> compositeFilterAdapter, ReviewsFilterMapper reviewsFilterMapper, ReviewsTracking reviewsTracking) {
        return new ReviewsFilterViewModel(compositeFilterAdapter, reviewsFilterMapper, reviewsTracking);
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsFilterViewModel get() {
        return newInstance(this.adapterProvider.get(), this.reviewsFilterMapperProvider.get(), this.reviewsTrackingProvider.get());
    }
}
