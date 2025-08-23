package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.packages.hotels.tracking.PackagesHotelResultsExtensionProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackageModuleV2_Companion_ProvideExtensionProviderFactory implements InterfaceC86007c<ExtensionProvider> {
    private final InterfaceC83974a<PackagesHotelResultsExtensionProviderImpl> implProvider;

    public PackageModuleV2_Companion_ProvideExtensionProviderFactory(InterfaceC83974a<PackagesHotelResultsExtensionProviderImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static PackageModuleV2_Companion_ProvideExtensionProviderFactory create(InterfaceC83974a<PackagesHotelResultsExtensionProviderImpl> interfaceC83974a) {
        return new PackageModuleV2_Companion_ProvideExtensionProviderFactory(interfaceC83974a);
    }

    public static ExtensionProvider provideExtensionProvider(PackagesHotelResultsExtensionProviderImpl packagesHotelResultsExtensionProviderImpl) {
        return (ExtensionProvider) C86010f.m270122e(PackageModuleV2.INSTANCE.provideExtensionProvider(packagesHotelResultsExtensionProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ExtensionProvider get() {
        return provideExtensionProvider(this.implProvider.get());
    }
}
