package com.expedia.packages.hotels.tracking;

import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.flights.shared.tracking.ExtensionUtil;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelResultsExtensionProviderImpl_Factory implements InterfaceC86007c<PackagesHotelResultsExtensionProviderImpl> {
    private final InterfaceC83974a<ExtensionUtil> extensionUtilProvider;
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> extensionsProvider;

    public PackagesHotelResultsExtensionProviderImpl_Factory(InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a, InterfaceC83974a<ExtensionUtil> interfaceC83974a2) {
        this.extensionsProvider = interfaceC83974a;
        this.extensionUtilProvider = interfaceC83974a2;
    }

    public static PackagesHotelResultsExtensionProviderImpl_Factory create(InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a, InterfaceC83974a<ExtensionUtil> interfaceC83974a2) {
        return new PackagesHotelResultsExtensionProviderImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PackagesHotelResultsExtensionProviderImpl newInstance(Map<Component, Map<String, Object>> map, ExtensionUtil extensionUtil) {
        return new PackagesHotelResultsExtensionProviderImpl(map, extensionUtil);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesHotelResultsExtensionProviderImpl get() {
        return newInstance(this.extensionsProvider.get(), this.extensionUtilProvider.get());
    }
}
