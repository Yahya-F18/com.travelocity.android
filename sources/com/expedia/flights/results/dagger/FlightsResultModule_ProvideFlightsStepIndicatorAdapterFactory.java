package com.expedia.flights.results.dagger;

import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideFlightsStepIndicatorAdapterFactory implements InterfaceC86007c<StepIndicatorResponseAdapter> {
    private final FlightsResultModule module;
    private final InterfaceC83974a<NamedDrawableFinder> namedDrawableFinderProvider;

    public FlightsResultModule_ProvideFlightsStepIndicatorAdapterFactory(FlightsResultModule flightsResultModule, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a) {
        this.module = flightsResultModule;
        this.namedDrawableFinderProvider = interfaceC83974a;
    }

    public static FlightsResultModule_ProvideFlightsStepIndicatorAdapterFactory create(FlightsResultModule flightsResultModule, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a) {
        return new FlightsResultModule_ProvideFlightsStepIndicatorAdapterFactory(flightsResultModule, interfaceC83974a);
    }

    public static StepIndicatorResponseAdapter provideFlightsStepIndicatorAdapter(FlightsResultModule flightsResultModule, NamedDrawableFinder namedDrawableFinder) {
        return (StepIndicatorResponseAdapter) C86010f.m270122e(flightsResultModule.provideFlightsStepIndicatorAdapter(namedDrawableFinder));
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorResponseAdapter get() {
        return provideFlightsStepIndicatorAdapter(this.module, this.namedDrawableFinderProvider.get());
    }
}
