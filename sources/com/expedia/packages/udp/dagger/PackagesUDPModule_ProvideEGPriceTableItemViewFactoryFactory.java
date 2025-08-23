package com.expedia.packages.udp.dagger;

import e43.C23948c;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideEGPriceTableItemViewFactoryFactory implements InterfaceC86007c<C23948c> {
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideEGPriceTableItemViewFactoryFactory(PackagesUDPModule packagesUDPModule) {
        this.module = packagesUDPModule;
    }

    public static PackagesUDPModule_ProvideEGPriceTableItemViewFactoryFactory create(PackagesUDPModule packagesUDPModule) {
        return new PackagesUDPModule_ProvideEGPriceTableItemViewFactoryFactory(packagesUDPModule);
    }

    public static C23948c provideEGPriceTableItemViewFactory(PackagesUDPModule packagesUDPModule) {
        return (C23948c) C86010f.m270122e(packagesUDPModule.provideEGPriceTableItemViewFactory());
    }

    @Override // xt3.InterfaceC83974a
    public C23948c get() {
        return provideEGPriceTableItemViewFactory(this.module);
    }
}
