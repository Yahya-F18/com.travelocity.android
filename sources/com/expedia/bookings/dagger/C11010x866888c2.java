package com.expedia.bookings.dagger;

import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvidePackagesPageIdentityProviderFactory */
/* loaded from: classes4.dex */
public final class C11010x866888c2 implements InterfaceC86007c<PackagesPageIdentityProvider> {
    private final InterfaceC83974a<PackagesSharedViewModel> packagesSharedViewModelProvider;

    public C11010x866888c2(InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a) {
        this.packagesSharedViewModelProvider = interfaceC83974a;
    }

    public static C11010x866888c2 create(InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a) {
        return new C11010x866888c2(interfaceC83974a);
    }

    public static PackagesPageIdentityProvider providePackagesPageIdentityProvider(PackagesSharedViewModel packagesSharedViewModel) {
        return (PackagesPageIdentityProvider) C86010f.m270122e(PackageModuleV2.INSTANCE.providePackagesPageIdentityProvider(packagesSharedViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesPageIdentityProvider get() {
        return providePackagesPageIdentityProvider(this.packagesSharedViewModelProvider.get());
    }
}
