package com.expedia.packages.psr.dagger;

import com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvideFlightCardInterInteractionHandlerFactory */
/* loaded from: classes6.dex */
public final class C16611xc615fd15 implements InterfaceC86007c<FlightCardInterInteractionHandler> {
    private final InterfaceC83974a<FlightCardInterInteractionHandlerImpl> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16611xc615fd15(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<FlightCardInterInteractionHandlerImpl> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16611xc615fd15 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<FlightCardInterInteractionHandlerImpl> interfaceC83974a) {
        return new C16611xc615fd15(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static FlightCardInterInteractionHandler provideFlightCardInterInteractionHandler(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, FlightCardInterInteractionHandlerImpl flightCardInterInteractionHandlerImpl) {
        return (FlightCardInterInteractionHandler) C86010f.m270122e(packagesSearchResultsFragmentModule.provideFlightCardInterInteractionHandler(flightCardInterInteractionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightCardInterInteractionHandler get() {
        return provideFlightCardInterInteractionHandler(this.module, this.implProvider.get());
    }
}
