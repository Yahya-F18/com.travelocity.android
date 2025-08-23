package com.expedia.bookings.launch.reviewcollection;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RecentTripsReviewCollectionItemFactoryImpl_Factory implements InterfaceC86007c<RecentTripsReviewCollectionItemFactoryImpl> {

    public static final class InstanceHolder {
        private static final RecentTripsReviewCollectionItemFactoryImpl_Factory INSTANCE = new RecentTripsReviewCollectionItemFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static RecentTripsReviewCollectionItemFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecentTripsReviewCollectionItemFactoryImpl newInstance() {
        return new RecentTripsReviewCollectionItemFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public RecentTripsReviewCollectionItemFactoryImpl get() {
        return newInstance();
    }
}
