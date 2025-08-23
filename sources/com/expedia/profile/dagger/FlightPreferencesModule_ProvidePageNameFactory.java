package com.expedia.profile.dagger;

import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightPreferencesModule_ProvidePageNameFactory implements InterfaceC86007c<String> {
    private final FlightPreferencesModule module;

    public FlightPreferencesModule_ProvidePageNameFactory(FlightPreferencesModule flightPreferencesModule) {
        this.module = flightPreferencesModule;
    }

    public static FlightPreferencesModule_ProvidePageNameFactory create(FlightPreferencesModule flightPreferencesModule) {
        return new FlightPreferencesModule_ProvidePageNameFactory(flightPreferencesModule);
    }

    public static String providePageName(FlightPreferencesModule flightPreferencesModule) {
        return (String) C86010f.m270122e(flightPreferencesModule.providePageName());
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return providePageName(this.module);
    }
}
