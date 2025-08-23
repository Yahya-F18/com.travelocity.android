package com.expedia.packages.udp.dagger;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvidePageIdentityFactory implements InterfaceC86007c<UISPrimeData.PageIdentity> {
    private final InterfaceC83974a<PackagesPageIdentityProvider> implProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvidePageIdentityFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvidePageIdentityFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a) {
        return new PackagesUDPModule_ProvidePageIdentityFactory(packagesUDPModule, interfaceC83974a);
    }

    public static UISPrimeData.PageIdentity providePageIdentity(PackagesUDPModule packagesUDPModule, PackagesPageIdentityProvider packagesPageIdentityProvider) {
        return (UISPrimeData.PageIdentity) C86010f.m270122e(packagesUDPModule.providePageIdentity(packagesPageIdentityProvider));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeData.PageIdentity get() {
        return providePageIdentity(this.module, this.implProvider.get());
    }
}
