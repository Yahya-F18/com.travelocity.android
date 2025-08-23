package com.expedia.packages.shared.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.packages.toolbar.PackageToolbarDataProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSharedLibModule_ProviderToolbarDataProviderFactory implements InterfaceC86007c<PackageToolbarDataProvider> {
    private final PackagesSharedLibModule module;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public PackagesSharedLibModule_ProviderToolbarDataProviderFactory(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        this.module = packagesSharedLibModule;
        this.stringSourceProvider = interfaceC83974a;
    }

    public static PackagesSharedLibModule_ProviderToolbarDataProviderFactory create(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        return new PackagesSharedLibModule_ProviderToolbarDataProviderFactory(packagesSharedLibModule, interfaceC83974a);
    }

    public static PackageToolbarDataProvider providerToolbarDataProvider(PackagesSharedLibModule packagesSharedLibModule, StringSource stringSource) {
        return (PackageToolbarDataProvider) C86010f.m270122e(packagesSharedLibModule.providerToolbarDataProvider(stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public PackageToolbarDataProvider get() {
        return providerToolbarDataProvider(this.module, this.stringSourceProvider.get());
    }
}
