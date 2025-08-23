package com.expedia.cars.network.dropoffselection;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.cars.data.dropoff.DropOffMapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarDropOffSearchRepositoryImpl_Factory implements InterfaceC86007c<CarDropOffSearchRepositoryImpl> {
    private final InterfaceC83974a<CarDropOffSearchNetworkSource> carDropOffSearchNetworkSourceProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<DropOffMapper> dropOffMapperProvider;

    public CarDropOffSearchRepositoryImpl_Factory(InterfaceC83974a<CarDropOffSearchNetworkSource> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<DropOffMapper> interfaceC83974a3) {
        this.carDropOffSearchNetworkSourceProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.dropOffMapperProvider = interfaceC83974a3;
    }

    public static CarDropOffSearchRepositoryImpl_Factory create(InterfaceC83974a<CarDropOffSearchNetworkSource> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<DropOffMapper> interfaceC83974a3) {
        return new CarDropOffSearchRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CarDropOffSearchRepositoryImpl newInstance(CarDropOffSearchNetworkSource carDropOffSearchNetworkSource, BexApiContextInputProvider bexApiContextInputProvider, DropOffMapper dropOffMapper) {
        return new CarDropOffSearchRepositoryImpl(carDropOffSearchNetworkSource, bexApiContextInputProvider, dropOffMapper);
    }

    @Override // xt3.InterfaceC83974a
    public CarDropOffSearchRepositoryImpl get() {
        return newInstance(this.carDropOffSearchNetworkSourceProvider.get(), this.contextInputProvider.get(), this.dropOffMapperProvider.get());
    }
}
