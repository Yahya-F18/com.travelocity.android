package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.trips.TripPlanningFeatureHandler;
import com.expedia.bookings.androidcommon.trips.TripPlanningFeatureHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideTripPlanningFeatureEvaluatorFactory implements InterfaceC86007c<TripPlanningFeatureHandler> {
    private final InterfaceC83974a<TripPlanningFeatureHandlerImpl> implProvider;

    public AppModule_ProvideTripPlanningFeatureEvaluatorFactory(InterfaceC83974a<TripPlanningFeatureHandlerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideTripPlanningFeatureEvaluatorFactory create(InterfaceC83974a<TripPlanningFeatureHandlerImpl> interfaceC83974a) {
        return new AppModule_ProvideTripPlanningFeatureEvaluatorFactory(interfaceC83974a);
    }

    public static TripPlanningFeatureHandler provideTripPlanningFeatureEvaluator(TripPlanningFeatureHandlerImpl tripPlanningFeatureHandlerImpl) {
        return (TripPlanningFeatureHandler) C86010f.m270122e(AppModule.INSTANCE.provideTripPlanningFeatureEvaluator(tripPlanningFeatureHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningFeatureHandler get() {
        return provideTripPlanningFeatureEvaluator(this.implProvider.get());
    }
}
