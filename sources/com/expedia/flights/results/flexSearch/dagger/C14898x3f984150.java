package com.expedia.flights.results.flexSearch.dagger;

import com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchV2UseCase;
import com.expedia.flights.results.flexSearch.repository.FlightsFlexSearchV2RepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.results.flexSearch.dagger.FlightsFlexSearchV2Module_ProvidesFlexGridUseCase$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C14898x3f984150 implements InterfaceC86007c<FlightsFlexSearchV2UseCase> {
    private final InterfaceC83974a<FlightsFlexSearchV2RepositoryImpl> repositoryProvider;

    public C14898x3f984150(InterfaceC83974a<FlightsFlexSearchV2RepositoryImpl> interfaceC83974a) {
        this.repositoryProvider = interfaceC83974a;
    }

    public static C14898x3f984150 create(InterfaceC83974a<FlightsFlexSearchV2RepositoryImpl> interfaceC83974a) {
        return new C14898x3f984150(interfaceC83974a);
    }

    public static FlightsFlexSearchV2UseCase providesFlexGridUseCase$flights_release(FlightsFlexSearchV2RepositoryImpl flightsFlexSearchV2RepositoryImpl) {
        return (FlightsFlexSearchV2UseCase) C86010f.m270122e(FlightsFlexSearchV2Module.INSTANCE.providesFlexGridUseCase$flights_release(flightsFlexSearchV2RepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsFlexSearchV2UseCase get() {
        return providesFlexGridUseCase$flights_release(this.repositoryProvider.get());
    }
}
