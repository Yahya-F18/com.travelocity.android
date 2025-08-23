package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.uisPrime.Component;
import java.util.Map;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideExtensionsDataMapFactory implements InterfaceC86007c<Map<Component, Map<String, Object>>> {
    private final HotelModule module;

    public HotelModule_ProvideExtensionsDataMapFactory(HotelModule hotelModule) {
        this.module = hotelModule;
    }

    public static HotelModule_ProvideExtensionsDataMapFactory create(HotelModule hotelModule) {
        return new HotelModule_ProvideExtensionsDataMapFactory(hotelModule);
    }

    public static Map<Component, Map<String, Object>> provideExtensionsDataMap(HotelModule hotelModule) {
        return (Map) C86010f.m270122e(hotelModule.provideExtensionsDataMap());
    }

    @Override // xt3.InterfaceC83974a
    public Map<Component, Map<String, Object>> get() {
        return provideExtensionsDataMap(this.module);
    }
}
