package com.expedia.flights.shared.dagger;

import com.expedia.flights.shared.statemanagers.ErrorHandler;
import com.expedia.flights.shared.statemanagers.ErrorStateManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideErrorHandler$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C15152xbc7e7b0c implements InterfaceC86007c<ErrorHandler> {
    private final InterfaceC83974a<ErrorStateManager> errorStateManagerProvider;
    private final FlightsLibSharedModule module;

    public C15152xbc7e7b0c(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<ErrorStateManager> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.errorStateManagerProvider = interfaceC83974a;
    }

    public static C15152xbc7e7b0c create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<ErrorStateManager> interfaceC83974a) {
        return new C15152xbc7e7b0c(flightsLibSharedModule, interfaceC83974a);
    }

    public static ErrorHandler provideErrorHandler$flights_release(FlightsLibSharedModule flightsLibSharedModule, ErrorStateManager errorStateManager) {
        return (ErrorHandler) C86010f.m270122e(flightsLibSharedModule.provideErrorHandler$flights_release(errorStateManager));
    }

    @Override // xt3.InterfaceC83974a
    public ErrorHandler get() {
        return provideErrorHandler$flights_release(this.module, this.errorStateManagerProvider.get());
    }
}
