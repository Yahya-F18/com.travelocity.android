package com.expedia.flights.shared.dagger;

import com.expedia.flights.shared.statemanagers.ErrorStateManager;
import com.expedia.flights.shared.statemanagers.RateDetailsErrorHandler;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideRateDetailsErrorHandler$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C15168x32be9674 implements InterfaceC86007c<RateDetailsErrorHandler> {
    private final InterfaceC83974a<ErrorStateManager> errorStateManagerProvider;
    private final FlightsLibSharedModule module;

    public C15168x32be9674(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<ErrorStateManager> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.errorStateManagerProvider = interfaceC83974a;
    }

    public static C15168x32be9674 create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<ErrorStateManager> interfaceC83974a) {
        return new C15168x32be9674(flightsLibSharedModule, interfaceC83974a);
    }

    public static RateDetailsErrorHandler provideRateDetailsErrorHandler$flights_release(FlightsLibSharedModule flightsLibSharedModule, ErrorStateManager errorStateManager) {
        return (RateDetailsErrorHandler) C86010f.m270122e(flightsLibSharedModule.provideRateDetailsErrorHandler$flights_release(errorStateManager));
    }

    @Override // xt3.InterfaceC83974a
    public RateDetailsErrorHandler get() {
        return provideRateDetailsErrorHandler$flights_release(this.module, this.errorStateManagerProvider.get());
    }
}
