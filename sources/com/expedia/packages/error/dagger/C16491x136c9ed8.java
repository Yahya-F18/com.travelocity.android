package com.expedia.packages.error.dagger;

import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.packages.error.tracking.PackagesErrorScreenExtensionProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.error.dagger.PackagesErrorModule_ProvidePackagesErrorScreenExtensionProviderFactory */
/* loaded from: classes6.dex */
public final class C16491x136c9ed8 implements InterfaceC86007c<ExtensionProvider> {
    private final InterfaceC83974a<PackagesErrorScreenExtensionProviderImpl> implProvider;
    private final PackagesErrorModule module;

    public C16491x136c9ed8(PackagesErrorModule packagesErrorModule, InterfaceC83974a<PackagesErrorScreenExtensionProviderImpl> interfaceC83974a) {
        this.module = packagesErrorModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16491x136c9ed8 create(PackagesErrorModule packagesErrorModule, InterfaceC83974a<PackagesErrorScreenExtensionProviderImpl> interfaceC83974a) {
        return new C16491x136c9ed8(packagesErrorModule, interfaceC83974a);
    }

    public static ExtensionProvider providePackagesErrorScreenExtensionProvider(PackagesErrorModule packagesErrorModule, PackagesErrorScreenExtensionProviderImpl packagesErrorScreenExtensionProviderImpl) {
        return (ExtensionProvider) C86010f.m270122e(packagesErrorModule.providePackagesErrorScreenExtensionProvider(packagesErrorScreenExtensionProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ExtensionProvider get() {
        return providePackagesErrorScreenExtensionProvider(this.module, this.implProvider.get());
    }
}
