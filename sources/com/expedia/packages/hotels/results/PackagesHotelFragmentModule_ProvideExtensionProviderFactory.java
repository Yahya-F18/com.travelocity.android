package com.expedia.packages.hotels.results;

import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.packages.hotels.tracking.PackagesHotelResultsExtensionProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelFragmentModule_ProvideExtensionProviderFactory implements InterfaceC86007c<ExtensionProvider> {
    private final InterfaceC83974a<PackagesHotelResultsExtensionProviderImpl> implProvider;
    private final PackagesHotelFragmentModule module;

    public PackagesHotelFragmentModule_ProvideExtensionProviderFactory(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<PackagesHotelResultsExtensionProviderImpl> interfaceC83974a) {
        this.module = packagesHotelFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesHotelFragmentModule_ProvideExtensionProviderFactory create(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<PackagesHotelResultsExtensionProviderImpl> interfaceC83974a) {
        return new PackagesHotelFragmentModule_ProvideExtensionProviderFactory(packagesHotelFragmentModule, interfaceC83974a);
    }

    public static ExtensionProvider provideExtensionProvider(PackagesHotelFragmentModule packagesHotelFragmentModule, PackagesHotelResultsExtensionProviderImpl packagesHotelResultsExtensionProviderImpl) {
        return (ExtensionProvider) C86010f.m270122e(packagesHotelFragmentModule.provideExtensionProvider(packagesHotelResultsExtensionProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ExtensionProvider get() {
        return provideExtensionProvider(this.module, this.implProvider.get());
    }
}
