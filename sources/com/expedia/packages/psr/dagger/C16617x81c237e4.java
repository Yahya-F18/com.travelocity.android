package com.expedia.packages.psr.dagger;

import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageFragmentViewModel;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageFragmentViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePSRDetailsPageFragmentViewModel$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16617x81c237e4 implements InterfaceC86007c<PackageDetailsPageFragmentViewModel> {
    private final InterfaceC83974a<PackageDetailsPageFragmentViewModelImpl> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16617x81c237e4(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackageDetailsPageFragmentViewModelImpl> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16617x81c237e4 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackageDetailsPageFragmentViewModelImpl> interfaceC83974a) {
        return new C16617x81c237e4(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static PackageDetailsPageFragmentViewModel providePSRDetailsPageFragmentViewModel$packages_release(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PackageDetailsPageFragmentViewModelImpl packageDetailsPageFragmentViewModelImpl) {
        return (PackageDetailsPageFragmentViewModel) C86010f.m270122e(packagesSearchResultsFragmentModule.providePSRDetailsPageFragmentViewModel$packages_release(packageDetailsPageFragmentViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PackageDetailsPageFragmentViewModel get() {
        return providePSRDetailsPageFragmentViewModel$packages_release(this.module, this.implProvider.get());
    }
}
