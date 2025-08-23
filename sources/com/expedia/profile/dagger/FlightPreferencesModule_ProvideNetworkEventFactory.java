package com.expedia.profile.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightPreferencesModule_ProvideNetworkEventFactory implements InterfaceC86007c<SystemEvent> {
    private final FlightPreferencesModule module;

    public FlightPreferencesModule_ProvideNetworkEventFactory(FlightPreferencesModule flightPreferencesModule) {
        this.module = flightPreferencesModule;
    }

    public static FlightPreferencesModule_ProvideNetworkEventFactory create(FlightPreferencesModule flightPreferencesModule) {
        return new FlightPreferencesModule_ProvideNetworkEventFactory(flightPreferencesModule);
    }

    public static SystemEvent provideNetworkEvent(FlightPreferencesModule flightPreferencesModule) {
        return (SystemEvent) C86010f.m270122e(flightPreferencesModule.provideNetworkEvent());
    }

    @Override // xt3.InterfaceC83974a
    public SystemEvent get() {
        return provideNetworkEvent(this.module);
    }
}
