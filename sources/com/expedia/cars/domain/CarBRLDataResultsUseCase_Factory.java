package com.expedia.cars.domain;

import com.expedia.cars.network.search.CarsSearchRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarBRLDataResultsUseCase_Factory implements InterfaceC86007c<CarBRLDataResultsUseCase> {
    private final InterfaceC83974a<CarsSearchRepository> carSearchRepositoryProvider;

    public CarBRLDataResultsUseCase_Factory(InterfaceC83974a<CarsSearchRepository> interfaceC83974a) {
        this.carSearchRepositoryProvider = interfaceC83974a;
    }

    public static CarBRLDataResultsUseCase_Factory create(InterfaceC83974a<CarsSearchRepository> interfaceC83974a) {
        return new CarBRLDataResultsUseCase_Factory(interfaceC83974a);
    }

    public static CarBRLDataResultsUseCase newInstance(CarsSearchRepository carsSearchRepository) {
        return new CarBRLDataResultsUseCase(carsSearchRepository);
    }

    @Override // xt3.InterfaceC83974a
    public CarBRLDataResultsUseCase get() {
        return newInstance(this.carSearchRepositoryProvider.get());
    }
}
