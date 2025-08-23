package com.expedia.packages.shared.dagger;

import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.shared.dagger.PackagesSharedLibModule_ProvidePackagesPageIdentityProviderFactory */
/* loaded from: classes6.dex */
public final class C16881x145cc0de implements InterfaceC86007c<PackagesPageIdentityProvider> {
    private final PackagesSharedLibModule module;
    private final InterfaceC83974a<PackagesSharedViewModel> packagesSharedViewModelProvider;

    public C16881x145cc0de(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a) {
        this.module = packagesSharedLibModule;
        this.packagesSharedViewModelProvider = interfaceC83974a;
    }

    public static C16881x145cc0de create(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a) {
        return new C16881x145cc0de(packagesSharedLibModule, interfaceC83974a);
    }

    public static PackagesPageIdentityProvider providePackagesPageIdentityProvider(PackagesSharedLibModule packagesSharedLibModule, PackagesSharedViewModel packagesSharedViewModel) {
        return (PackagesPageIdentityProvider) C86010f.m270122e(packagesSharedLibModule.providePackagesPageIdentityProvider(packagesSharedViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesPageIdentityProvider get() {
        return providePackagesPageIdentityProvider(this.module, this.packagesSharedViewModelProvider.get());
    }
}
