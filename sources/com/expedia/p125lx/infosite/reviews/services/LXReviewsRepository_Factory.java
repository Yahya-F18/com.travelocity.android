package com.expedia.p125lx.infosite.reviews.services;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsRepository_Factory implements InterfaceC86007c<LXReviewsRepository> {
    private final InterfaceC83974a<LXReviewsNetworkDataSource> networkDataSourceProvider;

    public LXReviewsRepository_Factory(InterfaceC83974a<LXReviewsNetworkDataSource> interfaceC83974a) {
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static LXReviewsRepository_Factory create(InterfaceC83974a<LXReviewsNetworkDataSource> interfaceC83974a) {
        return new LXReviewsRepository_Factory(interfaceC83974a);
    }

    public static LXReviewsRepository newInstance(LXReviewsNetworkDataSource lXReviewsNetworkDataSource) {
        return new LXReviewsRepository(lXReviewsNetworkDataSource);
    }

    @Override // xt3.InterfaceC83974a
    public LXReviewsRepository get() {
        return newInstance(this.networkDataSourceProvider.get());
    }
}
