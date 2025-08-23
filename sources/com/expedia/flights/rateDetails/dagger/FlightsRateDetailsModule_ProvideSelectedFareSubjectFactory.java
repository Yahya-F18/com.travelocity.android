package com.expedia.flights.rateDetails.dagger;

import vt3.C78331a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvideSelectedFareSubjectFactory implements InterfaceC86007c<C78331a<Integer>> {
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvideSelectedFareSubjectFactory(FlightsRateDetailsModule flightsRateDetailsModule) {
        this.module = flightsRateDetailsModule;
    }

    public static FlightsRateDetailsModule_ProvideSelectedFareSubjectFactory create(FlightsRateDetailsModule flightsRateDetailsModule) {
        return new FlightsRateDetailsModule_ProvideSelectedFareSubjectFactory(flightsRateDetailsModule);
    }

    public static C78331a<Integer> provideSelectedFareSubject(FlightsRateDetailsModule flightsRateDetailsModule) {
        return (C78331a) C86010f.m270122e(flightsRateDetailsModule.provideSelectedFareSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78331a<Integer> get() {
        return provideSelectedFareSubject(this.module);
    }
}
