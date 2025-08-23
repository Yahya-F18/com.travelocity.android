package com.expedia.packages.cars.results.dagger;

import com.expedia.cars.domain.CarSearchResultsQueryUseCase;
import com.expedia.cars.network.search.CarsSearchRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.cars.results.dagger.PackagesCarResultsModule_ProvideCarSearchResultsQueryUseCaseFactory */
/* loaded from: classes6.dex */
public final class C16390x9e08c944 implements InterfaceC86007c<CarSearchResultsQueryUseCase> {
    private final InterfaceC83974a<CarsSearchRepository> carsSearchRepositoryProvider;
    private final PackagesCarResultsModule module;

    public C16390x9e08c944(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<CarsSearchRepository> interfaceC83974a) {
        this.module = packagesCarResultsModule;
        this.carsSearchRepositoryProvider = interfaceC83974a;
    }

    public static C16390x9e08c944 create(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<CarsSearchRepository> interfaceC83974a) {
        return new C16390x9e08c944(packagesCarResultsModule, interfaceC83974a);
    }

    public static CarSearchResultsQueryUseCase provideCarSearchResultsQueryUseCase(PackagesCarResultsModule packagesCarResultsModule, CarsSearchRepository carsSearchRepository) {
        return (CarSearchResultsQueryUseCase) C86010f.m270122e(packagesCarResultsModule.provideCarSearchResultsQueryUseCase(carsSearchRepository));
    }

    @Override // xt3.InterfaceC83974a
    public CarSearchResultsQueryUseCase get() {
        return provideCarSearchResultsQueryUseCase(this.module, this.carsSearchRepositoryProvider.get());
    }
}
