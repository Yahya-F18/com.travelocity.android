package com.expedia.packages.udp.dagger;

import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.packages.udp.tracking.PackagesUDPExtensionProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideExtensionProviderFactory implements InterfaceC86007c<ExtensionProvider> {
    private final InterfaceC83974a<PackagesUDPExtensionProviderImpl> implProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideExtensionProviderFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesUDPExtensionProviderImpl> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideExtensionProviderFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesUDPExtensionProviderImpl> interfaceC83974a) {
        return new PackagesUDPModule_ProvideExtensionProviderFactory(packagesUDPModule, interfaceC83974a);
    }

    public static ExtensionProvider provideExtensionProvider(PackagesUDPModule packagesUDPModule, PackagesUDPExtensionProviderImpl packagesUDPExtensionProviderImpl) {
        return (ExtensionProvider) C86010f.m270122e(packagesUDPModule.provideExtensionProvider(packagesUDPExtensionProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ExtensionProvider get() {
        return provideExtensionProvider(this.module, this.implProvider.get());
    }
}
