package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripItemEventRecommendationFactoryImpl_Factory implements InterfaceC86007c<TripItemEventRecommendationFactoryImpl> {
    private final InterfaceC83974a<TripsActionHandler> tripsActionHandlerProvider;

    public TripItemEventRecommendationFactoryImpl_Factory(InterfaceC83974a<TripsActionHandler> interfaceC83974a) {
        this.tripsActionHandlerProvider = interfaceC83974a;
    }

    public static TripItemEventRecommendationFactoryImpl_Factory create(InterfaceC83974a<TripsActionHandler> interfaceC83974a) {
        return new TripItemEventRecommendationFactoryImpl_Factory(interfaceC83974a);
    }

    public static TripItemEventRecommendationFactoryImpl newInstance(TripsActionHandler tripsActionHandler) {
        return new TripItemEventRecommendationFactoryImpl(tripsActionHandler);
    }

    @Override // xt3.InterfaceC83974a
    public TripItemEventRecommendationFactoryImpl get() {
        return newInstance(this.tripsActionHandlerProvider.get());
    }
}
