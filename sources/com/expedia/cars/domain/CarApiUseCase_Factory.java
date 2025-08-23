package com.expedia.cars.domain;

import com.expedia.cars.network.search.CarsSearchRepository;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarApiUseCase_Factory implements InterfaceC86007c<CarApiUseCase> {
    private final InterfaceC83974a<CarsSearchRepository> carRepositoryProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;

    public CarApiUseCase_Factory(InterfaceC83974a<CarsSearchRepository> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        this.carRepositoryProvider = interfaceC83974a;
        this.ioCoroutineDispatcherProvider = interfaceC83974a2;
    }

    public static CarApiUseCase_Factory create(InterfaceC83974a<CarsSearchRepository> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        return new CarApiUseCase_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CarApiUseCase newInstance(CarsSearchRepository carsSearchRepository, AbstractC84087k0 abstractC84087k0) {
        return new CarApiUseCase(carsSearchRepository, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public CarApiUseCase get() {
        return newInstance(this.carRepositoryProvider.get(), this.ioCoroutineDispatcherProvider.get());
    }
}
