package com.expedia.flights.shared.dagger;

import vt3.C78331a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsLibSharedModule_ProvideUpsellSliceMonitorFactory implements InterfaceC86007c<C78331a<Boolean>> {
    private final FlightsLibSharedModule module;

    public FlightsLibSharedModule_ProvideUpsellSliceMonitorFactory(FlightsLibSharedModule flightsLibSharedModule) {
        this.module = flightsLibSharedModule;
    }

    public static FlightsLibSharedModule_ProvideUpsellSliceMonitorFactory create(FlightsLibSharedModule flightsLibSharedModule) {
        return new FlightsLibSharedModule_ProvideUpsellSliceMonitorFactory(flightsLibSharedModule);
    }

    public static C78331a<Boolean> provideUpsellSliceMonitor(FlightsLibSharedModule flightsLibSharedModule) {
        return (C78331a) C86010f.m270122e(flightsLibSharedModule.provideUpsellSliceMonitor());
    }

    @Override // xt3.InterfaceC83974a
    public C78331a<Boolean> get() {
        return provideUpsellSliceMonitor(this.module);
    }
}
