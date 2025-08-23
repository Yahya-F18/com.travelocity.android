package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsItemEventRecommendationFactoryImpl_Factory implements InterfaceC86007c<SDUITripsItemEventRecommendationFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsItemEventRecommendationFactoryImpl_Factory INSTANCE = new SDUITripsItemEventRecommendationFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsItemEventRecommendationFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsItemEventRecommendationFactoryImpl newInstance() {
        return new SDUITripsItemEventRecommendationFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsItemEventRecommendationFactoryImpl get() {
        return newInstance();
    }
}
