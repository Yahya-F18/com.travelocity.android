package com.expedia.packages.psr.dagger;

import com.expedia.packages.psr.detailsPage.tracking.PackageDetailsPageTracking;
import com.expedia.packages.psr.detailsPage.tracking.PackageDetailsPageTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePackageDetailsPageTracking$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16632xe56d1c92 implements InterfaceC86007c<PackageDetailsPageTracking> {
    private final InterfaceC83974a<PackageDetailsPageTrackingImpl> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16632xe56d1c92(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackageDetailsPageTrackingImpl> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16632xe56d1c92 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackageDetailsPageTrackingImpl> interfaceC83974a) {
        return new C16632xe56d1c92(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static PackageDetailsPageTracking providePackageDetailsPageTracking$packages_release(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PackageDetailsPageTrackingImpl packageDetailsPageTrackingImpl) {
        return (PackageDetailsPageTracking) C86010f.m270122e(packagesSearchResultsFragmentModule.providePackageDetailsPageTracking$packages_release(packageDetailsPageTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PackageDetailsPageTracking get() {
        return providePackageDetailsPageTracking$packages_release(this.module, this.implProvider.get());
    }
}
