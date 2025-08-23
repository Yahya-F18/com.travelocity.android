package com.expedia.cars.network.detail;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.cars.data.details.CarDetailMapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarDetailRepositoryImpl_Factory implements InterfaceC86007c<CarDetailRepositoryImpl> {
    private final InterfaceC83974a<CarDetailMapper> carDetailMapperProvider;
    private final InterfaceC83974a<CarDetailNetworkSource> carDetailNetworkSourceProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;

    public CarDetailRepositoryImpl_Factory(InterfaceC83974a<CarDetailNetworkSource> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<CarDetailMapper> interfaceC83974a3) {
        this.carDetailNetworkSourceProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.carDetailMapperProvider = interfaceC83974a3;
    }

    public static CarDetailRepositoryImpl_Factory create(InterfaceC83974a<CarDetailNetworkSource> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<CarDetailMapper> interfaceC83974a3) {
        return new CarDetailRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CarDetailRepositoryImpl newInstance(CarDetailNetworkSource carDetailNetworkSource, BexApiContextInputProvider bexApiContextInputProvider, CarDetailMapper carDetailMapper) {
        return new CarDetailRepositoryImpl(carDetailNetworkSource, bexApiContextInputProvider, carDetailMapper);
    }

    @Override // xt3.InterfaceC83974a
    public CarDetailRepositoryImpl get() {
        return newInstance(this.carDetailNetworkSourceProvider.get(), this.contextInputProvider.get(), this.carDetailMapperProvider.get());
    }
}
