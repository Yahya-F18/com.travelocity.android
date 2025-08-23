package com.expedia.packages.cars.results.tracking;

import com.expedia.packages.shared.PackagesSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesCarPageIdentityProviderImpl_Factory implements InterfaceC86007c<PackagesCarPageIdentityProviderImpl> {
    private final InterfaceC83974a<PackagesSharedViewModel> packagesSharedViewModelProvider;

    public PackagesCarPageIdentityProviderImpl_Factory(InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a) {
        this.packagesSharedViewModelProvider = interfaceC83974a;
    }

    public static PackagesCarPageIdentityProviderImpl_Factory create(InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a) {
        return new PackagesCarPageIdentityProviderImpl_Factory(interfaceC83974a);
    }

    public static PackagesCarPageIdentityProviderImpl newInstance(PackagesSharedViewModel packagesSharedViewModel) {
        return new PackagesCarPageIdentityProviderImpl(packagesSharedViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesCarPageIdentityProviderImpl get() {
        return newInstance(this.packagesSharedViewModelProvider.get());
    }
}
