package com.expedia.flights.shared.dagger;

import com.expedia.flights.shared.statemanagers.ErrorFetcher;
import com.expedia.flights.shared.statemanagers.ErrorStateManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideErrorFetcher$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C15151xc49484cf implements InterfaceC86007c<ErrorFetcher> {
    private final InterfaceC83974a<ErrorStateManager> errorStateManagerProvider;
    private final FlightsLibSharedModule module;

    public C15151xc49484cf(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<ErrorStateManager> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.errorStateManagerProvider = interfaceC83974a;
    }

    public static C15151xc49484cf create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<ErrorStateManager> interfaceC83974a) {
        return new C15151xc49484cf(flightsLibSharedModule, interfaceC83974a);
    }

    public static ErrorFetcher provideErrorFetcher$flights_release(FlightsLibSharedModule flightsLibSharedModule, ErrorStateManager errorStateManager) {
        return (ErrorFetcher) C86010f.m270122e(flightsLibSharedModule.provideErrorFetcher$flights_release(errorStateManager));
    }

    @Override // xt3.InterfaceC83974a
    public ErrorFetcher get() {
        return provideErrorFetcher$flights_release(this.module, this.errorStateManagerProvider.get());
    }
}
