package com.expedia.flights.rateDetails.dagger;

import p573rf.AndroidFlightsRateDetailFlightsDetailLoadedQuery;
import vt3.C78331a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvideDataSubjectFactory implements InterfaceC86007c<C78331a<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data>> {
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvideDataSubjectFactory(FlightsRateDetailsModule flightsRateDetailsModule) {
        this.module = flightsRateDetailsModule;
    }

    public static FlightsRateDetailsModule_ProvideDataSubjectFactory create(FlightsRateDetailsModule flightsRateDetailsModule) {
        return new FlightsRateDetailsModule_ProvideDataSubjectFactory(flightsRateDetailsModule);
    }

    public static C78331a<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data> provideDataSubject(FlightsRateDetailsModule flightsRateDetailsModule) {
        return (C78331a) C86010f.m270122e(flightsRateDetailsModule.provideDataSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78331a<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data> get() {
        return provideDataSubject(this.module);
    }
}
