package com.expedia.bookings.car.p072vm;

import com.expedia.bookings.car.dependency.CarDependencySource;
import com.expedia.bookings.car.performance.CarLaunchKeyComponents;
import com.expedia.search.utils.SearchFormHelper;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarSearchViewModel_Factory implements InterfaceC86007c<CarSearchViewModel> {
    private final InterfaceC83974a<CarDependencySource> carDependencySourceProvider;
    private final InterfaceC83974a<CarLaunchKeyComponents> carLaunchKeyComponentsProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;

    public CarSearchViewModel_Factory(InterfaceC83974a<CarDependencySource> interfaceC83974a, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a2, InterfaceC83974a<CarLaunchKeyComponents> interfaceC83974a3, InterfaceC83974a<SearchFormHelper> interfaceC83974a4) {
        this.carDependencySourceProvider = interfaceC83974a;
        this.rumTrackerProvider = interfaceC83974a2;
        this.carLaunchKeyComponentsProvider = interfaceC83974a3;
        this.searchFormHelperProvider = interfaceC83974a4;
    }

    public static CarSearchViewModel_Factory create(InterfaceC83974a<CarDependencySource> interfaceC83974a, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a2, InterfaceC83974a<CarLaunchKeyComponents> interfaceC83974a3, InterfaceC83974a<SearchFormHelper> interfaceC83974a4) {
        return new CarSearchViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static CarSearchViewModel newInstance(CarDependencySource carDependencySource, InterfaceC72640c0 interfaceC72640c0, CarLaunchKeyComponents carLaunchKeyComponents, SearchFormHelper searchFormHelper) {
        return new CarSearchViewModel(carDependencySource, interfaceC72640c0, carLaunchKeyComponents, searchFormHelper);
    }

    @Override // xt3.InterfaceC83974a
    public CarSearchViewModel get() {
        return newInstance(this.carDependencySourceProvider.get(), this.rumTrackerProvider.get(), this.carLaunchKeyComponentsProvider.get(), this.searchFormHelperProvider.get());
    }
}
