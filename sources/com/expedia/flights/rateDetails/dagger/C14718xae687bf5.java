package com.expedia.flights.rateDetails.dagger;

import p415lq.FlightsPlacard;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideFreeCancellationCardSubjectFactory */
/* loaded from: classes5.dex */
public final class C14718xae687bf5 implements InterfaceC86007c<C78332b<FlightsPlacard>> {
    private final FlightsRateDetailsCommonModule module;

    public C14718xae687bf5(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        this.module = flightsRateDetailsCommonModule;
    }

    public static C14718xae687bf5 create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return new C14718xae687bf5(flightsRateDetailsCommonModule);
    }

    public static C78332b<FlightsPlacard> provideFreeCancellationCardSubject(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return (C78332b) C86010f.m270122e(flightsRateDetailsCommonModule.provideFreeCancellationCardSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<FlightsPlacard> get() {
        return provideFreeCancellationCardSubject(this.module);
    }
}
