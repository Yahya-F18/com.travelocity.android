package com.expedia.packages.cars.sortAndFilter;

import com.expedia.cars.shared.CarSearchResultsSharedViewModel;
import com.expedia.cars.sortAndFilter.tracking.CarsSortAndFilterTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesCarsSortAndFilterSharedUIViewModel_Factory implements InterfaceC86007c<PackagesCarsSortAndFilterSharedUIViewModel> {
    private final InterfaceC83974a<CarSearchResultsSharedViewModel> sharedViewModelProvider;
    private final InterfaceC83974a<CarsSortAndFilterTracking> trackingProvider;

    public PackagesCarsSortAndFilterSharedUIViewModel_Factory(InterfaceC83974a<CarsSortAndFilterTracking> interfaceC83974a, InterfaceC83974a<CarSearchResultsSharedViewModel> interfaceC83974a2) {
        this.trackingProvider = interfaceC83974a;
        this.sharedViewModelProvider = interfaceC83974a2;
    }

    public static PackagesCarsSortAndFilterSharedUIViewModel_Factory create(InterfaceC83974a<CarsSortAndFilterTracking> interfaceC83974a, InterfaceC83974a<CarSearchResultsSharedViewModel> interfaceC83974a2) {
        return new PackagesCarsSortAndFilterSharedUIViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PackagesCarsSortAndFilterSharedUIViewModel newInstance(CarsSortAndFilterTracking carsSortAndFilterTracking, CarSearchResultsSharedViewModel carSearchResultsSharedViewModel) {
        return new PackagesCarsSortAndFilterSharedUIViewModel(carsSortAndFilterTracking, carSearchResultsSharedViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesCarsSortAndFilterSharedUIViewModel get() {
        return newInstance(this.trackingProvider.get(), this.sharedViewModelProvider.get());
    }
}
