package com.expedia.shopping.flights.activity;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.legacy.data.FlightResultsMapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightActivityViewModel_Factory implements InterfaceC86007c<FlightActivityViewModel> {
    private final InterfaceC83974a<FlightResultsMapper> flightResultsMapperProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public FlightActivityViewModel_Factory(InterfaceC83974a<FlightResultsMapper> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.flightResultsMapperProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static FlightActivityViewModel_Factory create(InterfaceC83974a<FlightResultsMapper> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new FlightActivityViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightActivityViewModel newInstance(FlightResultsMapper flightResultsMapper, TnLEvaluator tnLEvaluator) {
        return new FlightActivityViewModel(flightResultsMapper, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public FlightActivityViewModel get() {
        return newInstance(this.flightResultsMapperProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
