package com.expedia.flights.rateDetails.dagger;

import md0.xx1;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvideExpLineOfBusinessFactory implements InterfaceC86007c<xx1> {
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvideExpLineOfBusinessFactory(FlightsRateDetailsModule flightsRateDetailsModule) {
        this.module = flightsRateDetailsModule;
    }

    public static FlightsRateDetailsModule_ProvideExpLineOfBusinessFactory create(FlightsRateDetailsModule flightsRateDetailsModule) {
        return new FlightsRateDetailsModule_ProvideExpLineOfBusinessFactory(flightsRateDetailsModule);
    }

    public static xx1 provideExpLineOfBusiness(FlightsRateDetailsModule flightsRateDetailsModule) {
        return (xx1) C86010f.m270122e(flightsRateDetailsModule.provideExpLineOfBusiness());
    }

    @Override // xt3.InterfaceC83974a
    public xx1 get() {
        return provideExpLineOfBusiness(this.module);
    }
}
