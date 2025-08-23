package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.packages.hotels.tracking.PackagesHotelResultsExtensionProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideExtensionProviderFactory implements InterfaceC86007c<ExtensionProvider> {
    private final InterfaceC83974a<PackagesHotelResultsExtensionProviderImpl> implProvider;
    private final HotelModule module;

    public HotelModule_ProvideExtensionProviderFactory(HotelModule hotelModule, InterfaceC83974a<PackagesHotelResultsExtensionProviderImpl> interfaceC83974a) {
        this.module = hotelModule;
        this.implProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideExtensionProviderFactory create(HotelModule hotelModule, InterfaceC83974a<PackagesHotelResultsExtensionProviderImpl> interfaceC83974a) {
        return new HotelModule_ProvideExtensionProviderFactory(hotelModule, interfaceC83974a);
    }

    public static ExtensionProvider provideExtensionProvider(HotelModule hotelModule, PackagesHotelResultsExtensionProviderImpl packagesHotelResultsExtensionProviderImpl) {
        return (ExtensionProvider) C86010f.m270122e(hotelModule.provideExtensionProvider(packagesHotelResultsExtensionProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ExtensionProvider get() {
        return provideExtensionProvider(this.module, this.implProvider.get());
    }
}
