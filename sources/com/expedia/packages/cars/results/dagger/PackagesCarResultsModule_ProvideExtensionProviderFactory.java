package com.expedia.packages.cars.results.dagger;

import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.packages.cars.results.tracking.PackagesCarsExtensionProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesCarResultsModule_ProvideExtensionProviderFactory implements InterfaceC86007c<ExtensionProvider> {
    private final InterfaceC83974a<PackagesCarsExtensionProviderImpl> implProvider;
    private final PackagesCarResultsModule module;

    public PackagesCarResultsModule_ProvideExtensionProviderFactory(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<PackagesCarsExtensionProviderImpl> interfaceC83974a) {
        this.module = packagesCarResultsModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesCarResultsModule_ProvideExtensionProviderFactory create(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<PackagesCarsExtensionProviderImpl> interfaceC83974a) {
        return new PackagesCarResultsModule_ProvideExtensionProviderFactory(packagesCarResultsModule, interfaceC83974a);
    }

    public static ExtensionProvider provideExtensionProvider(PackagesCarResultsModule packagesCarResultsModule, PackagesCarsExtensionProviderImpl packagesCarsExtensionProviderImpl) {
        return (ExtensionProvider) C86010f.m270122e(packagesCarResultsModule.provideExtensionProvider(packagesCarsExtensionProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ExtensionProvider get() {
        return provideExtensionProvider(this.module, this.implProvider.get());
    }
}
