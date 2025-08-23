package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.rateDetails.detailsAndFares.DetailsAndFaresRateDetailsVM;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvidesDetailsAndFaresViewModelFactory */
/* loaded from: classes5.dex */
public final class C14723x39ac315b implements InterfaceC86007c<DetailsAndFaresRateDetailsVM> {
    private final FlightsRateDetailsCommonModule module;

    public C14723x39ac315b(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        this.module = flightsRateDetailsCommonModule;
    }

    public static C14723x39ac315b create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return new C14723x39ac315b(flightsRateDetailsCommonModule);
    }

    public static DetailsAndFaresRateDetailsVM providesDetailsAndFaresViewModel(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return (DetailsAndFaresRateDetailsVM) C86010f.m270122e(flightsRateDetailsCommonModule.providesDetailsAndFaresViewModel());
    }

    @Override // xt3.InterfaceC83974a
    public DetailsAndFaresRateDetailsVM get() {
        return providesDetailsAndFaresViewModel(this.module);
    }
}
