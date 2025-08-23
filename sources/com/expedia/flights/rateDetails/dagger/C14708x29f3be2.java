package com.expedia.flights.rateDetails.dagger;

import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideChangeFlightPopUpPrimaryButtonClickFactory */
/* loaded from: classes5.dex */
public final class C14708x29f3be2 implements InterfaceC86007c<C78332b<Integer>> {
    private final FlightsRateDetailsCommonModule module;

    public C14708x29f3be2(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        this.module = flightsRateDetailsCommonModule;
    }

    public static C14708x29f3be2 create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return new C14708x29f3be2(flightsRateDetailsCommonModule);
    }

    public static C78332b<Integer> provideChangeFlightPopUpPrimaryButtonClick(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return (C78332b) C86010f.m270122e(flightsRateDetailsCommonModule.provideChangeFlightPopUpPrimaryButtonClick());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<Integer> get() {
        return provideChangeFlightPopUpPrimaryButtonClick(this.module);
    }
}
