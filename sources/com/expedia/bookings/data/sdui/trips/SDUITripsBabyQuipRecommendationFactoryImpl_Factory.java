package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsBabyQuipRecommendationFactoryImpl_Factory implements InterfaceC86007c<SDUITripsBabyQuipRecommendationFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsBabyQuipRecommendationFactoryImpl_Factory INSTANCE = new SDUITripsBabyQuipRecommendationFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsBabyQuipRecommendationFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsBabyQuipRecommendationFactoryImpl newInstance() {
        return new SDUITripsBabyQuipRecommendationFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsBabyQuipRecommendationFactoryImpl get() {
        return newInstance();
    }
}
