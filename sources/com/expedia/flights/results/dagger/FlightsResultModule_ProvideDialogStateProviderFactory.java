package com.expedia.flights.results.dagger;

import com.expedia.flights.shared.dialogState.FlightsDialogStateProvider;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideDialogStateProviderFactory implements InterfaceC86007c<FlightsDialogStateProvider> {
    private final FlightsResultModule module;

    public FlightsResultModule_ProvideDialogStateProviderFactory(FlightsResultModule flightsResultModule) {
        this.module = flightsResultModule;
    }

    public static FlightsResultModule_ProvideDialogStateProviderFactory create(FlightsResultModule flightsResultModule) {
        return new FlightsResultModule_ProvideDialogStateProviderFactory(flightsResultModule);
    }

    public static FlightsDialogStateProvider provideDialogStateProvider(FlightsResultModule flightsResultModule) {
        return (FlightsDialogStateProvider) C86010f.m270122e(flightsResultModule.provideDialogStateProvider());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsDialogStateProvider get() {
        return provideDialogStateProvider(this.module);
    }
}
