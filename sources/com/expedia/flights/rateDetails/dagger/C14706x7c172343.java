package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideAccessibilityProviderFactory */
/* loaded from: classes5.dex */
public final class C14706x7c172343 implements InterfaceC86007c<AccessibilityProvider> {
    private final FlightsRateDetailsCommonModule module;

    public C14706x7c172343(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        this.module = flightsRateDetailsCommonModule;
    }

    public static C14706x7c172343 create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return new C14706x7c172343(flightsRateDetailsCommonModule);
    }

    public static AccessibilityProvider provideAccessibilityProvider(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return (AccessibilityProvider) C86010f.m270122e(flightsRateDetailsCommonModule.provideAccessibilityProvider());
    }

    @Override // xt3.InterfaceC83974a
    public AccessibilityProvider get() {
        return provideAccessibilityProvider(this.module);
    }
}
