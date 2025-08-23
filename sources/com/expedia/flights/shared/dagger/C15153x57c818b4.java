package com.expedia.flights.shared.dagger;

import com.expedia.flights.shared.statemanagers.ErrorStateManager;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideErrorStateManager$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C15153x57c818b4 implements InterfaceC86007c<ErrorStateManager> {
    private final FlightsLibSharedModule module;

    public C15153x57c818b4(FlightsLibSharedModule flightsLibSharedModule) {
        this.module = flightsLibSharedModule;
    }

    public static C15153x57c818b4 create(FlightsLibSharedModule flightsLibSharedModule) {
        return new C15153x57c818b4(flightsLibSharedModule);
    }

    public static ErrorStateManager provideErrorStateManager$flights_release(FlightsLibSharedModule flightsLibSharedModule) {
        return (ErrorStateManager) C86010f.m270122e(flightsLibSharedModule.provideErrorStateManager$flights_release());
    }

    @Override // xt3.InterfaceC83974a
    public ErrorStateManager get() {
        return provideErrorStateManager$flights_release(this.module);
    }
}
