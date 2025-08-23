package com.expedia.flights.shared.dagger;

import com.expedia.flights.shared.statemanagers.ErrorStateManager;
import com.expedia.flights.shared.statemanagers.ResultsErrorHandler;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideResultsErrorHandler$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C15169xc7b9d1c0 implements InterfaceC86007c<ResultsErrorHandler> {
    private final InterfaceC83974a<ErrorStateManager> errorStateManagerProvider;
    private final FlightsLibSharedModule module;

    public C15169xc7b9d1c0(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<ErrorStateManager> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.errorStateManagerProvider = interfaceC83974a;
    }

    public static C15169xc7b9d1c0 create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<ErrorStateManager> interfaceC83974a) {
        return new C15169xc7b9d1c0(flightsLibSharedModule, interfaceC83974a);
    }

    public static ResultsErrorHandler provideResultsErrorHandler$flights_release(FlightsLibSharedModule flightsLibSharedModule, ErrorStateManager errorStateManager) {
        return (ResultsErrorHandler) C86010f.m270122e(flightsLibSharedModule.provideResultsErrorHandler$flights_release(errorStateManager));
    }

    @Override // xt3.InterfaceC83974a
    public ResultsErrorHandler get() {
        return provideResultsErrorHandler$flights_release(this.module, this.errorStateManagerProvider.get());
    }
}
