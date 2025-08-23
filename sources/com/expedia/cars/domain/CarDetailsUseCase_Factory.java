package com.expedia.cars.domain;

import com.expedia.cars.network.detail.CarDetailRepository;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarDetailsUseCase_Factory implements InterfaceC86007c<CarDetailsUseCase> {
    private final InterfaceC83974a<CarDetailRepository> carDetailRepositoryProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;

    public CarDetailsUseCase_Factory(InterfaceC83974a<CarDetailRepository> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        this.carDetailRepositoryProvider = interfaceC83974a;
        this.ioCoroutineDispatcherProvider = interfaceC83974a2;
    }

    public static CarDetailsUseCase_Factory create(InterfaceC83974a<CarDetailRepository> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        return new CarDetailsUseCase_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CarDetailsUseCase newInstance(CarDetailRepository carDetailRepository, AbstractC84087k0 abstractC84087k0) {
        return new CarDetailsUseCase(carDetailRepository, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public CarDetailsUseCase get() {
        return newInstance(this.carDetailRepositoryProvider.get(), this.ioCoroutineDispatcherProvider.get());
    }
}
