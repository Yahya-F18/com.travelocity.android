package com.expedia.cars.sortAndFilter;

import com.expedia.cars.shared.CarSearchResultsSharedViewModel;
import com.expedia.cars.sortAndFilter.tracking.CarsSortAndFilterTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarsSortAndFilterSharedUIViewModel_Factory implements InterfaceC86007c<CarsSortAndFilterSharedUIViewModel> {
    private final InterfaceC83974a<CarSearchResultsSharedViewModel> sharedViewModelProvider;
    private final InterfaceC83974a<CarsSortAndFilterTracking> trackingProvider;

    public CarsSortAndFilterSharedUIViewModel_Factory(InterfaceC83974a<CarsSortAndFilterTracking> interfaceC83974a, InterfaceC83974a<CarSearchResultsSharedViewModel> interfaceC83974a2) {
        this.trackingProvider = interfaceC83974a;
        this.sharedViewModelProvider = interfaceC83974a2;
    }

    public static CarsSortAndFilterSharedUIViewModel_Factory create(InterfaceC83974a<CarsSortAndFilterTracking> interfaceC83974a, InterfaceC83974a<CarSearchResultsSharedViewModel> interfaceC83974a2) {
        return new CarsSortAndFilterSharedUIViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CarsSortAndFilterSharedUIViewModel newInstance(CarsSortAndFilterTracking carsSortAndFilterTracking, CarSearchResultsSharedViewModel carSearchResultsSharedViewModel) {
        return new CarsSortAndFilterSharedUIViewModel(carsSortAndFilterTracking, carSearchResultsSharedViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public CarsSortAndFilterSharedUIViewModel get() {
        return newInstance(this.trackingProvider.get(), this.sharedViewModelProvider.get());
    }
}
