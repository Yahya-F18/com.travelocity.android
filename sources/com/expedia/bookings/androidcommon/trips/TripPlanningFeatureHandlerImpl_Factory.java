package com.expedia.bookings.androidcommon.trips;

import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripPlanningFeatureHandlerImpl_Factory implements InterfaceC86007c<TripPlanningFeatureHandlerImpl> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<TripsViewDataHandler> tripsViewDataHandlerProvider;

    public TripPlanningFeatureHandlerImpl_Factory(InterfaceC83974a<ABTestEvaluator> interfaceC83974a, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a2) {
        this.abTestEvaluatorProvider = interfaceC83974a;
        this.tripsViewDataHandlerProvider = interfaceC83974a2;
    }

    public static TripPlanningFeatureHandlerImpl_Factory create(InterfaceC83974a<ABTestEvaluator> interfaceC83974a, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a2) {
        return new TripPlanningFeatureHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripPlanningFeatureHandlerImpl newInstance(ABTestEvaluator aBTestEvaluator, TripsViewDataHandler tripsViewDataHandler) {
        return new TripPlanningFeatureHandlerImpl(aBTestEvaluator, tripsViewDataHandler);
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningFeatureHandlerImpl get() {
        return newInstance(this.abTestEvaluatorProvider.get(), this.tripsViewDataHandlerProvider.get());
    }
}
