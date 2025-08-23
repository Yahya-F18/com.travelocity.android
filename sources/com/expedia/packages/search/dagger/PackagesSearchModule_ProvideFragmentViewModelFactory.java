package com.expedia.packages.search.dagger;

import com.expedia.legacy.search.p123vm.PackageSearchViewModel;
import com.expedia.packages.search.viewModel.PackagesSearchFragmentViewModel;
import com.expedia.packages.shared.PackagesSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSearchModule_ProvideFragmentViewModelFactory implements InterfaceC86007c<PackagesSearchFragmentViewModel> {
    private final PackagesSearchModule module;
    private final InterfaceC83974a<PackageSearchViewModel> packageSearchViewModelProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> pkgSharedViewModelProvider;

    public PackagesSearchModule_ProvideFragmentViewModelFactory(PackagesSearchModule packagesSearchModule, InterfaceC83974a<PackageSearchViewModel> interfaceC83974a, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a2) {
        this.module = packagesSearchModule;
        this.packageSearchViewModelProvider = interfaceC83974a;
        this.pkgSharedViewModelProvider = interfaceC83974a2;
    }

    public static PackagesSearchModule_ProvideFragmentViewModelFactory create(PackagesSearchModule packagesSearchModule, InterfaceC83974a<PackageSearchViewModel> interfaceC83974a, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a2) {
        return new PackagesSearchModule_ProvideFragmentViewModelFactory(packagesSearchModule, interfaceC83974a, interfaceC83974a2);
    }

    public static PackagesSearchFragmentViewModel provideFragmentViewModel(PackagesSearchModule packagesSearchModule, PackageSearchViewModel packageSearchViewModel, PackagesSharedViewModel packagesSharedViewModel) {
        return (PackagesSearchFragmentViewModel) C86010f.m270122e(packagesSearchModule.provideFragmentViewModel(packageSearchViewModel, packagesSharedViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesSearchFragmentViewModel get() {
        return provideFragmentViewModel(this.module, this.packageSearchViewModelProvider.get(), this.pkgSharedViewModelProvider.get());
    }
}
