package com.expedia.bookings.car.dagger;

import com.expedia.analytics.tracking.uisPrime.Component;
import java.util.Map;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarsSharedModule_Companion_ProvideExtensionsDataMapFactory implements InterfaceC86007c<Map<Component, Map<String, Object>>> {

    public static final class InstanceHolder {
        private static final CarsSharedModule_Companion_ProvideExtensionsDataMapFactory INSTANCE = new CarsSharedModule_Companion_ProvideExtensionsDataMapFactory();

        private InstanceHolder() {
        }
    }

    public static CarsSharedModule_Companion_ProvideExtensionsDataMapFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Map<Component, Map<String, Object>> provideExtensionsDataMap() {
        return (Map) C86010f.m270122e(CarsSharedModule.INSTANCE.provideExtensionsDataMap());
    }

    @Override // xt3.InterfaceC83974a
    public Map<Component, Map<String, Object>> get() {
        return provideExtensionsDataMap();
    }
}
