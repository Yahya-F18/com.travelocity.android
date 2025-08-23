package com.expedia.bookings.car.p072vm;

import com.expedia.bookings.car.dependency.CarDependencySource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarWebViewActivityViewModel_Factory implements InterfaceC86007c<CarWebViewActivityViewModel> {
    private final InterfaceC83974a<CarDependencySource> carDependencySourceProvider;

    public CarWebViewActivityViewModel_Factory(InterfaceC83974a<CarDependencySource> interfaceC83974a) {
        this.carDependencySourceProvider = interfaceC83974a;
    }

    public static CarWebViewActivityViewModel_Factory create(InterfaceC83974a<CarDependencySource> interfaceC83974a) {
        return new CarWebViewActivityViewModel_Factory(interfaceC83974a);
    }

    public static CarWebViewActivityViewModel newInstance(CarDependencySource carDependencySource) {
        return new CarWebViewActivityViewModel(carDependencySource);
    }

    @Override // xt3.InterfaceC83974a
    public CarWebViewActivityViewModel get() {
        return newInstance(this.carDependencySourceProvider.get());
    }
}
