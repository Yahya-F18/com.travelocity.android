package com.expedia.packages.udp.dagger;

import md0.xx1;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideExpLineOfBusinessFactory implements InterfaceC86007c<xx1> {
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideExpLineOfBusinessFactory(PackagesUDPModule packagesUDPModule) {
        this.module = packagesUDPModule;
    }

    public static PackagesUDPModule_ProvideExpLineOfBusinessFactory create(PackagesUDPModule packagesUDPModule) {
        return new PackagesUDPModule_ProvideExpLineOfBusinessFactory(packagesUDPModule);
    }

    public static xx1 provideExpLineOfBusiness(PackagesUDPModule packagesUDPModule) {
        return (xx1) C86010f.m270122e(packagesUDPModule.provideExpLineOfBusiness());
    }

    @Override // xt3.InterfaceC83974a
    public xx1 get() {
        return provideExpLineOfBusiness(this.module);
    }
}
