package com.expedia.flights.results.dagger;

import com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchUseCase;
import com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchUseCaseImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideFlightsFlexSearchUseCaseFactory implements InterfaceC86007c<FlightsFlexSearchUseCase> {
    private final InterfaceC83974a<FlightsFlexSearchUseCaseImpl> flightsFlexSearchUseCaseImplProvider;
    private final FlightsResultModule module;

    public FlightsResultModule_ProvideFlightsFlexSearchUseCaseFactory(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsFlexSearchUseCaseImpl> interfaceC83974a) {
        this.module = flightsResultModule;
        this.flightsFlexSearchUseCaseImplProvider = interfaceC83974a;
    }

    public static FlightsResultModule_ProvideFlightsFlexSearchUseCaseFactory create(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsFlexSearchUseCaseImpl> interfaceC83974a) {
        return new FlightsResultModule_ProvideFlightsFlexSearchUseCaseFactory(flightsResultModule, interfaceC83974a);
    }

    public static FlightsFlexSearchUseCase provideFlightsFlexSearchUseCase(FlightsResultModule flightsResultModule, FlightsFlexSearchUseCaseImpl flightsFlexSearchUseCaseImpl) {
        return (FlightsFlexSearchUseCase) C86010f.m270122e(flightsResultModule.provideFlightsFlexSearchUseCase(flightsFlexSearchUseCaseImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsFlexSearchUseCase get() {
        return provideFlightsFlexSearchUseCase(this.module, this.flightsFlexSearchUseCaseImplProvider.get());
    }
}
