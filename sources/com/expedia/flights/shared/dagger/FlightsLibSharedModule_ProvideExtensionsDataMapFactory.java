package com.expedia.flights.shared.dagger;

import com.expedia.analytics.tracking.uisPrime.Component;
import java.util.Map;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsLibSharedModule_ProvideExtensionsDataMapFactory implements InterfaceC86007c<Map<Component, Map<String, Object>>> {
    private final FlightsLibSharedModule module;

    public FlightsLibSharedModule_ProvideExtensionsDataMapFactory(FlightsLibSharedModule flightsLibSharedModule) {
        this.module = flightsLibSharedModule;
    }

    public static FlightsLibSharedModule_ProvideExtensionsDataMapFactory create(FlightsLibSharedModule flightsLibSharedModule) {
        return new FlightsLibSharedModule_ProvideExtensionsDataMapFactory(flightsLibSharedModule);
    }

    public static Map<Component, Map<String, Object>> provideExtensionsDataMap(FlightsLibSharedModule flightsLibSharedModule) {
        return (Map) C86010f.m270122e(flightsLibSharedModule.provideExtensionsDataMap());
    }

    @Override // xt3.InterfaceC83974a
    public Map<Component, Map<String, Object>> get() {
        return provideExtensionsDataMap(this.module);
    }
}
