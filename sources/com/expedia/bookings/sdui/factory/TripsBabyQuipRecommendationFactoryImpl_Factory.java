package com.expedia.bookings.sdui.factory;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsBabyQuipRecommendationFactoryImpl_Factory implements InterfaceC86007c<TripsBabyQuipRecommendationFactoryImpl> {

    public static final class InstanceHolder {
        private static final TripsBabyQuipRecommendationFactoryImpl_Factory INSTANCE = new TripsBabyQuipRecommendationFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsBabyQuipRecommendationFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsBabyQuipRecommendationFactoryImpl newInstance() {
        return new TripsBabyQuipRecommendationFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsBabyQuipRecommendationFactoryImpl get() {
        return newInstance();
    }
}
