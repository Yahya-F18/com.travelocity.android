package com.expedia.packages.hotels.details;

import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.packages.hotels.tracking.PackagesHotelDetailsExtensionProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.details.PackagesHotelDetailFragmentModule_ProvideExtensionProviderFactory */
/* loaded from: classes6.dex */
public final class C16494xa0c6e1d0 implements InterfaceC86007c<ExtensionProvider> {
    private final InterfaceC83974a<PackagesHotelDetailsExtensionProviderImpl> implProvider;
    private final PackagesHotelDetailFragmentModule module;

    public C16494xa0c6e1d0(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<PackagesHotelDetailsExtensionProviderImpl> interfaceC83974a) {
        this.module = packagesHotelDetailFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16494xa0c6e1d0 create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<PackagesHotelDetailsExtensionProviderImpl> interfaceC83974a) {
        return new C16494xa0c6e1d0(packagesHotelDetailFragmentModule, interfaceC83974a);
    }

    public static ExtensionProvider provideExtensionProvider(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, PackagesHotelDetailsExtensionProviderImpl packagesHotelDetailsExtensionProviderImpl) {
        return (ExtensionProvider) C86010f.m270122e(packagesHotelDetailFragmentModule.provideExtensionProvider(packagesHotelDetailsExtensionProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ExtensionProvider get() {
        return provideExtensionProvider(this.module, this.implProvider.get());
    }
}
