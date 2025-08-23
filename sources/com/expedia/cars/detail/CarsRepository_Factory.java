package com.expedia.cars.detail;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarsRepository_Factory implements InterfaceC86007c<CarsRepository> {
    private final InterfaceC83974a<CarsPrepareCheckoutMutationNetworkSource> carsPrepareCheckoutMutationNetworkSourceProvider;

    public CarsRepository_Factory(InterfaceC83974a<CarsPrepareCheckoutMutationNetworkSource> interfaceC83974a) {
        this.carsPrepareCheckoutMutationNetworkSourceProvider = interfaceC83974a;
    }

    public static CarsRepository_Factory create(InterfaceC83974a<CarsPrepareCheckoutMutationNetworkSource> interfaceC83974a) {
        return new CarsRepository_Factory(interfaceC83974a);
    }

    public static CarsRepository newInstance(CarsPrepareCheckoutMutationNetworkSource carsPrepareCheckoutMutationNetworkSource) {
        return new CarsRepository(carsPrepareCheckoutMutationNetworkSource);
    }

    @Override // xt3.InterfaceC83974a
    public CarsRepository get() {
        return newInstance(this.carsPrepareCheckoutMutationNetworkSourceProvider.get());
    }
}
