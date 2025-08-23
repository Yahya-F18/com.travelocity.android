package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsReviewCarouselFactoryImpl_Factory implements InterfaceC86007c<SDUITripsReviewCarouselFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsReviewCarouselFactoryImpl_Factory INSTANCE = new SDUITripsReviewCarouselFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsReviewCarouselFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsReviewCarouselFactoryImpl newInstance() {
        return new SDUITripsReviewCarouselFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsReviewCarouselFactoryImpl get() {
        return newInstance();
    }
}
