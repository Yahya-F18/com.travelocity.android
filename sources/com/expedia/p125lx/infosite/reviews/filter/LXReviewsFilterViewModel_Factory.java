package com.expedia.p125lx.infosite.reviews.filter;

import com.expedia.bookings.androidcommon.filters.adapter.CompositeFilterAdapter;
import com.expedia.bookings.data.p075lx.LXReviewsSortAndFilter;
import com.expedia.p125lx.infosite.reviews.tracking.LXReviewsTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsFilterViewModel_Factory implements InterfaceC86007c<LXReviewsFilterViewModel> {
    private final InterfaceC83974a<CompositeFilterAdapter<LXReviewsSortAndFilter>> adapterProvider;
    private final InterfaceC83974a<LXReviewsFilterMapper> reviewsMapperProvider;
    private final InterfaceC83974a<LXReviewsTracking> reviewsTrackingProvider;

    public LXReviewsFilterViewModel_Factory(InterfaceC83974a<CompositeFilterAdapter<LXReviewsSortAndFilter>> interfaceC83974a, InterfaceC83974a<LXReviewsFilterMapper> interfaceC83974a2, InterfaceC83974a<LXReviewsTracking> interfaceC83974a3) {
        this.adapterProvider = interfaceC83974a;
        this.reviewsMapperProvider = interfaceC83974a2;
        this.reviewsTrackingProvider = interfaceC83974a3;
    }

    public static LXReviewsFilterViewModel_Factory create(InterfaceC83974a<CompositeFilterAdapter<LXReviewsSortAndFilter>> interfaceC83974a, InterfaceC83974a<LXReviewsFilterMapper> interfaceC83974a2, InterfaceC83974a<LXReviewsTracking> interfaceC83974a3) {
        return new LXReviewsFilterViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static LXReviewsFilterViewModel newInstance(CompositeFilterAdapter<LXReviewsSortAndFilter> compositeFilterAdapter, LXReviewsFilterMapper lXReviewsFilterMapper, LXReviewsTracking lXReviewsTracking) {
        return new LXReviewsFilterViewModel(compositeFilterAdapter, lXReviewsFilterMapper, lXReviewsTracking);
    }

    @Override // xt3.InterfaceC83974a
    public LXReviewsFilterViewModel get() {
        return newInstance(this.adapterProvider.get(), this.reviewsMapperProvider.get(), this.reviewsTrackingProvider.get());
    }
}
