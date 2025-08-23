package com.expedia.packages.cars.results.dagger;

import com.expedia.packages.cars.results.tracking.PackagesCarPageIdentityProvider;
import com.expedia.packages.cars.results.tracking.PackagesCarPageIdentityProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.cars.results.dagger.PackagesCarResultsModule_ProvidePackagesCarPageIdentityProviderFactory */
/* loaded from: classes6.dex */
public final class C16393x899d33e2 implements InterfaceC86007c<PackagesCarPageIdentityProvider> {
    private final InterfaceC83974a<PackagesCarPageIdentityProviderImpl> implProvider;
    private final PackagesCarResultsModule module;

    public C16393x899d33e2(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<PackagesCarPageIdentityProviderImpl> interfaceC83974a) {
        this.module = packagesCarResultsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16393x899d33e2 create(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<PackagesCarPageIdentityProviderImpl> interfaceC83974a) {
        return new C16393x899d33e2(packagesCarResultsModule, interfaceC83974a);
    }

    public static PackagesCarPageIdentityProvider providePackagesCarPageIdentityProvider(PackagesCarResultsModule packagesCarResultsModule, PackagesCarPageIdentityProviderImpl packagesCarPageIdentityProviderImpl) {
        return (PackagesCarPageIdentityProvider) C86010f.m270122e(packagesCarResultsModule.providePackagesCarPageIdentityProvider(packagesCarPageIdentityProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesCarPageIdentityProvider get() {
        return providePackagesCarPageIdentityProvider(this.module, this.implProvider.get());
    }
}
