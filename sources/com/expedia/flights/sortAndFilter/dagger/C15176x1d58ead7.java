package com.expedia.flights.sortAndFilter.dagger;

import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.sortAndFilter.dagger.FlightsSortAndFilterModule_ProvideFlightsStepIndicatorTrackingFactory */
/* loaded from: classes5.dex */
public final class C15176x1d58ead7 implements InterfaceC86007c<StepIndicatorTracking> {
    private final InterfaceC83974a<StepIndicatorTrackingImpl> implProvider;
    private final FlightsSortAndFilterModule module;

    public C15176x1d58ead7(FlightsSortAndFilterModule flightsSortAndFilterModule, InterfaceC83974a<StepIndicatorTrackingImpl> interfaceC83974a) {
        this.module = flightsSortAndFilterModule;
        this.implProvider = interfaceC83974a;
    }

    public static C15176x1d58ead7 create(FlightsSortAndFilterModule flightsSortAndFilterModule, InterfaceC83974a<StepIndicatorTrackingImpl> interfaceC83974a) {
        return new C15176x1d58ead7(flightsSortAndFilterModule, interfaceC83974a);
    }

    public static StepIndicatorTracking provideFlightsStepIndicatorTracking(FlightsSortAndFilterModule flightsSortAndFilterModule, StepIndicatorTrackingImpl stepIndicatorTrackingImpl) {
        return (StepIndicatorTracking) C86010f.m270122e(flightsSortAndFilterModule.provideFlightsStepIndicatorTracking(stepIndicatorTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorTracking get() {
        return provideFlightsStepIndicatorTracking(this.module, this.implProvider.get());
    }
}
