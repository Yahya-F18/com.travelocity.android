package com.expedia.cars.analytics;

import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.cars.utils.CarsExtensionUtil;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarsResultExtensionProviderImpl_Factory implements InterfaceC86007c<CarsResultExtensionProviderImpl> {
    private final InterfaceC83974a<CarsExtensionUtil> extensionUtilProvider;
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> extensionsProvider;

    public CarsResultExtensionProviderImpl_Factory(InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a, InterfaceC83974a<CarsExtensionUtil> interfaceC83974a2) {
        this.extensionsProvider = interfaceC83974a;
        this.extensionUtilProvider = interfaceC83974a2;
    }

    public static CarsResultExtensionProviderImpl_Factory create(InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a, InterfaceC83974a<CarsExtensionUtil> interfaceC83974a2) {
        return new CarsResultExtensionProviderImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CarsResultExtensionProviderImpl newInstance(Map<Component, Map<String, Object>> map, CarsExtensionUtil carsExtensionUtil) {
        return new CarsResultExtensionProviderImpl(map, carsExtensionUtil);
    }

    @Override // xt3.InterfaceC83974a
    public CarsResultExtensionProviderImpl get() {
        return newInstance(this.extensionsProvider.get(), this.extensionUtilProvider.get());
    }
}
