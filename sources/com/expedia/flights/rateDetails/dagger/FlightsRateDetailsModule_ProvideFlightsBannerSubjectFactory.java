package com.expedia.flights.rateDetails.dagger;

import java.util.List;
import p415lq.FlightsPlacard;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvideFlightsBannerSubjectFactory implements InterfaceC86007c<C78332b<List<FlightsPlacard>>> {
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvideFlightsBannerSubjectFactory(FlightsRateDetailsModule flightsRateDetailsModule) {
        this.module = flightsRateDetailsModule;
    }

    public static FlightsRateDetailsModule_ProvideFlightsBannerSubjectFactory create(FlightsRateDetailsModule flightsRateDetailsModule) {
        return new FlightsRateDetailsModule_ProvideFlightsBannerSubjectFactory(flightsRateDetailsModule);
    }

    public static C78332b<List<FlightsPlacard>> provideFlightsBannerSubject(FlightsRateDetailsModule flightsRateDetailsModule) {
        return (C78332b) C86010f.m270122e(flightsRateDetailsModule.provideFlightsBannerSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<List<FlightsPlacard>> get() {
        return provideFlightsBannerSubject(this.module);
    }
}
