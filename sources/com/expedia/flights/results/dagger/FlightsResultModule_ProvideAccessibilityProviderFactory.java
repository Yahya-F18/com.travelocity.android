package com.expedia.flights.results.dagger;

import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideAccessibilityProviderFactory implements InterfaceC86007c<AccessibilityProvider> {
    private final FlightsResultModule module;

    public FlightsResultModule_ProvideAccessibilityProviderFactory(FlightsResultModule flightsResultModule) {
        this.module = flightsResultModule;
    }

    public static FlightsResultModule_ProvideAccessibilityProviderFactory create(FlightsResultModule flightsResultModule) {
        return new FlightsResultModule_ProvideAccessibilityProviderFactory(flightsResultModule);
    }

    public static AccessibilityProvider provideAccessibilityProvider(FlightsResultModule flightsResultModule) {
        return (AccessibilityProvider) C86010f.m270122e(flightsResultModule.provideAccessibilityProvider());
    }

    @Override // xt3.InterfaceC83974a
    public AccessibilityProvider get() {
        return provideAccessibilityProvider(this.module);
    }
}
