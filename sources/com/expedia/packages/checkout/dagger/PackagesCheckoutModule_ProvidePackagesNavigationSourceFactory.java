package com.expedia.packages.checkout.dagger;

import com.expedia.packages.shared.PackagesNavigationSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesCheckoutModule_ProvidePackagesNavigationSourceFactory implements InterfaceC86007c<PackagesNavigationSource> {
    private final PackagesCheckoutModule module;

    public PackagesCheckoutModule_ProvidePackagesNavigationSourceFactory(PackagesCheckoutModule packagesCheckoutModule) {
        this.module = packagesCheckoutModule;
    }

    public static PackagesCheckoutModule_ProvidePackagesNavigationSourceFactory create(PackagesCheckoutModule packagesCheckoutModule) {
        return new PackagesCheckoutModule_ProvidePackagesNavigationSourceFactory(packagesCheckoutModule);
    }

    public static PackagesNavigationSource providePackagesNavigationSource(PackagesCheckoutModule packagesCheckoutModule) {
        return (PackagesNavigationSource) C86010f.m270122e(packagesCheckoutModule.providePackagesNavigationSource());
    }

    @Override // xt3.InterfaceC83974a
    public PackagesNavigationSource get() {
        return providePackagesNavigationSource(this.module);
    }
}
