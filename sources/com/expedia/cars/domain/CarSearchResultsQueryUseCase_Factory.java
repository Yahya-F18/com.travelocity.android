package com.expedia.cars.domain;

import com.expedia.cars.network.search.CarsSearchRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarSearchResultsQueryUseCase_Factory implements InterfaceC86007c<CarSearchResultsQueryUseCase> {
    private final InterfaceC83974a<CarsSearchRepository> carsSearchRepositoryProvider;

    public CarSearchResultsQueryUseCase_Factory(InterfaceC83974a<CarsSearchRepository> interfaceC83974a) {
        this.carsSearchRepositoryProvider = interfaceC83974a;
    }

    public static CarSearchResultsQueryUseCase_Factory create(InterfaceC83974a<CarsSearchRepository> interfaceC83974a) {
        return new CarSearchResultsQueryUseCase_Factory(interfaceC83974a);
    }

    public static CarSearchResultsQueryUseCase newInstance(CarsSearchRepository carsSearchRepository) {
        return new CarSearchResultsQueryUseCase(carsSearchRepository);
    }

    @Override // xt3.InterfaceC83974a
    public CarSearchResultsQueryUseCase get() {
        return newInstance(this.carsSearchRepositoryProvider.get());
    }
}
