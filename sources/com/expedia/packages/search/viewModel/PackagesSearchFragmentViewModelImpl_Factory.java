package com.expedia.packages.search.viewModel;

import com.expedia.legacy.search.p123vm.PackageSearchViewModel;
import com.expedia.packages.shared.PackagesSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSearchFragmentViewModelImpl_Factory implements InterfaceC86007c<PackagesSearchFragmentViewModelImpl> {
    private final InterfaceC83974a<PackageSearchViewModel> packageSearchViewModelProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> packagesSharedViewModelProvider;

    public PackagesSearchFragmentViewModelImpl_Factory(InterfaceC83974a<PackageSearchViewModel> interfaceC83974a, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a2) {
        this.packageSearchViewModelProvider = interfaceC83974a;
        this.packagesSharedViewModelProvider = interfaceC83974a2;
    }

    public static PackagesSearchFragmentViewModelImpl_Factory create(InterfaceC83974a<PackageSearchViewModel> interfaceC83974a, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a2) {
        return new PackagesSearchFragmentViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PackagesSearchFragmentViewModelImpl newInstance(PackageSearchViewModel packageSearchViewModel, PackagesSharedViewModel packagesSharedViewModel) {
        return new PackagesSearchFragmentViewModelImpl(packageSearchViewModel, packagesSharedViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesSearchFragmentViewModelImpl get() {
        return newInstance(this.packageSearchViewModelProvider.get(), this.packagesSharedViewModelProvider.get());
    }
}
