package com.expedia.packages.psr.dagger;

import com.expedia.packages.psr.detailsPage.data.PackageDetailsPageSharedStateManager;
import com.expedia.packages.psr.detailsPage.data.PackageDetailsPageSharedStateManagerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePackageDetailsPageSharedStateManagerFactory */
/* loaded from: classes6.dex */
public final class C16631xe603af3f implements InterfaceC86007c<PackageDetailsPageSharedStateManager> {
    private final InterfaceC83974a<PackageDetailsPageSharedStateManagerImpl> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16631xe603af3f(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackageDetailsPageSharedStateManagerImpl> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16631xe603af3f create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackageDetailsPageSharedStateManagerImpl> interfaceC83974a) {
        return new C16631xe603af3f(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static PackageDetailsPageSharedStateManager providePackageDetailsPageSharedStateManager(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PackageDetailsPageSharedStateManagerImpl packageDetailsPageSharedStateManagerImpl) {
        return (PackageDetailsPageSharedStateManager) C86010f.m270122e(packagesSearchResultsFragmentModule.providePackageDetailsPageSharedStateManager(packageDetailsPageSharedStateManagerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PackageDetailsPageSharedStateManager get() {
        return providePackageDetailsPageSharedStateManager(this.module, this.implProvider.get());
    }
}
