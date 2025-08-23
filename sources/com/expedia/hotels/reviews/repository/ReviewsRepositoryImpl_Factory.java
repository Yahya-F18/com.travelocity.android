package com.expedia.hotels.reviews.repository;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ReviewsRepositoryImpl_Factory implements InterfaceC86007c<ReviewsRepositoryImpl> {
    private final InterfaceC83974a<ReviewsNetworkDataSource> reviewsNetworkDataSourceProvider;

    public ReviewsRepositoryImpl_Factory(InterfaceC83974a<ReviewsNetworkDataSource> interfaceC83974a) {
        this.reviewsNetworkDataSourceProvider = interfaceC83974a;
    }

    public static ReviewsRepositoryImpl_Factory create(InterfaceC83974a<ReviewsNetworkDataSource> interfaceC83974a) {
        return new ReviewsRepositoryImpl_Factory(interfaceC83974a);
    }

    public static ReviewsRepositoryImpl newInstance(ReviewsNetworkDataSource reviewsNetworkDataSource) {
        return new ReviewsRepositoryImpl(reviewsNetworkDataSource);
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsRepositoryImpl get() {
        return newInstance(this.reviewsNetworkDataSourceProvider.get());
    }
}
