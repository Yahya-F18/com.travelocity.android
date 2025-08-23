package com.expedia.packages.search.dagger;

import com.expedia.packages.shared.PackagesNavigationSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSearchModule_ProvideNavSource$packages_releaseFactory implements InterfaceC86007c<PackagesNavigationSource> {
    private final PackagesSearchModule module;

    public PackagesSearchModule_ProvideNavSource$packages_releaseFactory(PackagesSearchModule packagesSearchModule) {
        this.module = packagesSearchModule;
    }

    public static PackagesSearchModule_ProvideNavSource$packages_releaseFactory create(PackagesSearchModule packagesSearchModule) {
        return new PackagesSearchModule_ProvideNavSource$packages_releaseFactory(packagesSearchModule);
    }

    public static PackagesNavigationSource provideNavSource$packages_release(PackagesSearchModule packagesSearchModule) {
        return (PackagesNavigationSource) C86010f.m270122e(packagesSearchModule.getPkgNavigationSource());
    }

    @Override // xt3.InterfaceC83974a
    public PackagesNavigationSource get() {
        return provideNavSource$packages_release(this.module);
    }
}
