package com.expedia.packages.psr.dagger;

import com.expedia.packages.psr.search.tracking.PackageSearchResultsScreenTracking;
import com.expedia.packages.psr.search.tracking.PackageSearchResultsScreenTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePackageSearchResultsScreenTracking$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16633x2341cadb implements InterfaceC86007c<PackageSearchResultsScreenTracking> {
    private final InterfaceC83974a<PackageSearchResultsScreenTrackingImpl> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16633x2341cadb(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackageSearchResultsScreenTrackingImpl> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16633x2341cadb create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackageSearchResultsScreenTrackingImpl> interfaceC83974a) {
        return new C16633x2341cadb(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static PackageSearchResultsScreenTracking providePackageSearchResultsScreenTracking$packages_release(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PackageSearchResultsScreenTrackingImpl packageSearchResultsScreenTrackingImpl) {
        return (PackageSearchResultsScreenTracking) C86010f.m270122e(packagesSearchResultsFragmentModule.providePackageSearchResultsScreenTracking$packages_release(packageSearchResultsScreenTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PackageSearchResultsScreenTracking get() {
        return providePackageSearchResultsScreenTracking$packages_release(this.module, this.implProvider.get());
    }
}
