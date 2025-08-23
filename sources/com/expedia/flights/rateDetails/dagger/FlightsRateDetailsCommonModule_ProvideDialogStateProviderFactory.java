package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.shared.dialogState.FlightsDialogStateProvider;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsCommonModule_ProvideDialogStateProviderFactory implements InterfaceC86007c<FlightsDialogStateProvider> {
    private final FlightsRateDetailsCommonModule module;

    public FlightsRateDetailsCommonModule_ProvideDialogStateProviderFactory(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        this.module = flightsRateDetailsCommonModule;
    }

    public static FlightsRateDetailsCommonModule_ProvideDialogStateProviderFactory create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return new FlightsRateDetailsCommonModule_ProvideDialogStateProviderFactory(flightsRateDetailsCommonModule);
    }

    public static FlightsDialogStateProvider provideDialogStateProvider(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return (FlightsDialogStateProvider) C86010f.m270122e(flightsRateDetailsCommonModule.provideDialogStateProvider());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsDialogStateProvider get() {
        return provideDialogStateProvider(this.module);
    }
}
