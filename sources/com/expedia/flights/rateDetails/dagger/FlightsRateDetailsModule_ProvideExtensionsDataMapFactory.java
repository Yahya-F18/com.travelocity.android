package com.expedia.flights.rateDetails.dagger;

import com.expedia.analytics.tracking.uisPrime.Component;
import java.util.Map;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvideExtensionsDataMapFactory implements InterfaceC86007c<Map<Component, Map<String, Object>>> {
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvideExtensionsDataMapFactory(FlightsRateDetailsModule flightsRateDetailsModule) {
        this.module = flightsRateDetailsModule;
    }

    public static FlightsRateDetailsModule_ProvideExtensionsDataMapFactory create(FlightsRateDetailsModule flightsRateDetailsModule) {
        return new FlightsRateDetailsModule_ProvideExtensionsDataMapFactory(flightsRateDetailsModule);
    }

    public static Map<Component, Map<String, Object>> provideExtensionsDataMap(FlightsRateDetailsModule flightsRateDetailsModule) {
        return (Map) C86010f.m270122e(flightsRateDetailsModule.provideExtensionsDataMap());
    }

    @Override // xt3.InterfaceC83974a
    public Map<Component, Map<String, Object>> get() {
        return provideExtensionsDataMap(this.module);
    }
}
