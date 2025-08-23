package com.expedia.flights.rateDetails.dagger;

import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvideSelectedFareButtonSubjectFactory implements InterfaceC86007c<C78332b<Integer>> {
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvideSelectedFareButtonSubjectFactory(FlightsRateDetailsModule flightsRateDetailsModule) {
        this.module = flightsRateDetailsModule;
    }

    public static FlightsRateDetailsModule_ProvideSelectedFareButtonSubjectFactory create(FlightsRateDetailsModule flightsRateDetailsModule) {
        return new FlightsRateDetailsModule_ProvideSelectedFareButtonSubjectFactory(flightsRateDetailsModule);
    }

    public static C78332b<Integer> provideSelectedFareButtonSubject(FlightsRateDetailsModule flightsRateDetailsModule) {
        return (C78332b) C86010f.m270122e(flightsRateDetailsModule.provideSelectedFareButtonSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<Integer> get() {
        return provideSelectedFareButtonSubject(this.module);
    }
}
