package com.expedia.packages.udp.dagger;

import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.packages.udp.priceSummary.PackagesPriceTableViewModelFactory;
import com.expedia.packages.udp.tracking.PackagesUDPTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.udp.dagger.PackagesUDPModule_ProvidePackagesPriceTableViewModelFactoryFactory */
/* loaded from: classes6.dex */
public final class C16976xeceb5df0 implements InterfaceC86007c<PackagesPriceTableViewModelFactory> {
    private final InterfaceC83974a<NamedDrawableFinder> drawableFinderProvider;
    private final PackagesUDPModule module;
    private final InterfaceC83974a<PackagesUDPTracking> pkgUDPTrackingProvider;
    private final InterfaceC83974a<IFetchResources> resourceSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public C16976xeceb5df0(PackagesUDPModule packagesUDPModule, InterfaceC83974a<IFetchResources> interfaceC83974a, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a2, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.module = packagesUDPModule;
        this.resourceSourceProvider = interfaceC83974a;
        this.drawableFinderProvider = interfaceC83974a2;
        this.pkgUDPTrackingProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
    }

    public static C16976xeceb5df0 create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<IFetchResources> interfaceC83974a, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a2, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new C16976xeceb5df0(packagesUDPModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static PackagesPriceTableViewModelFactory providePackagesPriceTableViewModelFactory(PackagesUDPModule packagesUDPModule, IFetchResources iFetchResources, NamedDrawableFinder namedDrawableFinder, PackagesUDPTracking packagesUDPTracking, TnLEvaluator tnLEvaluator) {
        return (PackagesPriceTableViewModelFactory) C86010f.m270122e(packagesUDPModule.providePackagesPriceTableViewModelFactory(iFetchResources, namedDrawableFinder, packagesUDPTracking, tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesPriceTableViewModelFactory get() {
        return providePackagesPriceTableViewModelFactory(this.module, this.resourceSourceProvider.get(), this.drawableFinderProvider.get(), this.pkgUDPTrackingProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
