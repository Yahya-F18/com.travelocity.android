package com.expedia.cars.domain;

import com.expedia.cars.network.dropoffselection.CarDropOffSearchRepository;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DropOffSelectionUseCase_Factory implements InterfaceC86007c<DropOffSelectionUseCase> {
    private final InterfaceC83974a<CarDropOffSearchRepository> carDropOffSearchRepositoryProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;

    public DropOffSelectionUseCase_Factory(InterfaceC83974a<CarDropOffSearchRepository> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        this.carDropOffSearchRepositoryProvider = interfaceC83974a;
        this.ioCoroutineDispatcherProvider = interfaceC83974a2;
    }

    public static DropOffSelectionUseCase_Factory create(InterfaceC83974a<CarDropOffSearchRepository> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        return new DropOffSelectionUseCase_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static DropOffSelectionUseCase newInstance(CarDropOffSearchRepository carDropOffSearchRepository, AbstractC84087k0 abstractC84087k0) {
        return new DropOffSelectionUseCase(carDropOffSearchRepository, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public DropOffSelectionUseCase get() {
        return newInstance(this.carDropOffSearchRepositoryProvider.get(), this.ioCoroutineDispatcherProvider.get());
    }
}
