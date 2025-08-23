package com.expedia.packages.cars.results.dagger;

import com.expedia.cars.sortAndFilter.tracking.CarsSortAndFilterTracking;
import com.expedia.packages.cars.sortAndFilter.tracking.PackagesCarsSortAndFilterTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.cars.results.dagger.PackagesCarResultsModule_ProvidePackagesCarsSortAndFilterTrackingFactory */
/* loaded from: classes6.dex */
public final class C16395x912cccb implements InterfaceC86007c<CarsSortAndFilterTracking> {
    private final InterfaceC83974a<PackagesCarsSortAndFilterTrackingImpl> implProvider;
    private final PackagesCarResultsModule module;

    public C16395x912cccb(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<PackagesCarsSortAndFilterTrackingImpl> interfaceC83974a) {
        this.module = packagesCarResultsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16395x912cccb create(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<PackagesCarsSortAndFilterTrackingImpl> interfaceC83974a) {
        return new C16395x912cccb(packagesCarResultsModule, interfaceC83974a);
    }

    public static CarsSortAndFilterTracking providePackagesCarsSortAndFilterTracking(PackagesCarResultsModule packagesCarResultsModule, PackagesCarsSortAndFilterTrackingImpl packagesCarsSortAndFilterTrackingImpl) {
        return (CarsSortAndFilterTracking) C86010f.m270122e(packagesCarResultsModule.providePackagesCarsSortAndFilterTracking(packagesCarsSortAndFilterTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CarsSortAndFilterTracking get() {
        return providePackagesCarsSortAndFilterTracking(this.module, this.implProvider.get());
    }
}
