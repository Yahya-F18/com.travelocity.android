package com.expedia.packages.udp.priceSummary;

import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.packages.udp.tracking.PackagesUDPTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesPriceTableViewModelFactoryImpl_Factory implements InterfaceC86007c<PackagesPriceTableViewModelFactoryImpl> {
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<NamedDrawableFinder> namedDrawableFinderProvider;
    private final InterfaceC83974a<PackagesUDPTracking> pkgUDPTrackingProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public PackagesPriceTableViewModelFactoryImpl_Factory(InterfaceC83974a<IFetchResources> interfaceC83974a, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a2, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.fetchResourcesProvider = interfaceC83974a;
        this.namedDrawableFinderProvider = interfaceC83974a2;
        this.pkgUDPTrackingProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
    }

    public static PackagesPriceTableViewModelFactoryImpl_Factory create(InterfaceC83974a<IFetchResources> interfaceC83974a, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a2, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new PackagesPriceTableViewModelFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static PackagesPriceTableViewModelFactoryImpl newInstance(IFetchResources iFetchResources, NamedDrawableFinder namedDrawableFinder, PackagesUDPTracking packagesUDPTracking, TnLEvaluator tnLEvaluator) {
        return new PackagesPriceTableViewModelFactoryImpl(iFetchResources, namedDrawableFinder, packagesUDPTracking, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesPriceTableViewModelFactoryImpl get() {
        return newInstance(this.fetchResourcesProvider.get(), this.namedDrawableFinderProvider.get(), this.pkgUDPTrackingProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
