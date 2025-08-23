package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryManager;
import com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryManagerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvideBottomPriceSummaryManagerFactory implements InterfaceC86007c<FlightsRateDetailsBottomPriceSummaryManager> {
    private final InterfaceC83974a<FlightsRateDetailsBottomPriceSummaryManagerImpl> implProvider;
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvideBottomPriceSummaryManagerFactory(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsRateDetailsBottomPriceSummaryManagerImpl> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightsRateDetailsModule_ProvideBottomPriceSummaryManagerFactory create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsRateDetailsBottomPriceSummaryManagerImpl> interfaceC83974a) {
        return new FlightsRateDetailsModule_ProvideBottomPriceSummaryManagerFactory(flightsRateDetailsModule, interfaceC83974a);
    }

    public static FlightsRateDetailsBottomPriceSummaryManager provideBottomPriceSummaryManager(FlightsRateDetailsModule flightsRateDetailsModule, FlightsRateDetailsBottomPriceSummaryManagerImpl flightsRateDetailsBottomPriceSummaryManagerImpl) {
        return (FlightsRateDetailsBottomPriceSummaryManager) C86010f.m270122e(flightsRateDetailsModule.provideBottomPriceSummaryManager(flightsRateDetailsBottomPriceSummaryManagerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsRateDetailsBottomPriceSummaryManager get() {
        return provideBottomPriceSummaryManager(this.module, this.implProvider.get());
    }
}
