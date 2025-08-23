package com.expedia.packages.psr.dagger;

import com.expedia.packages.common.udp.handler.flight.FlightDetailInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.FlightDetailInteractionHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvideFlightDetailInteractionHandlerFactory */
/* loaded from: classes6.dex */
public final class C16612x441c1d2 implements InterfaceC86007c<FlightDetailInteractionHandler> {
    private final InterfaceC83974a<FlightDetailInteractionHandlerImpl> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16612x441c1d2(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<FlightDetailInteractionHandlerImpl> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16612x441c1d2 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<FlightDetailInteractionHandlerImpl> interfaceC83974a) {
        return new C16612x441c1d2(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static FlightDetailInteractionHandler provideFlightDetailInteractionHandler(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, FlightDetailInteractionHandlerImpl flightDetailInteractionHandlerImpl) {
        return (FlightDetailInteractionHandler) C86010f.m270122e(packagesSearchResultsFragmentModule.provideFlightDetailInteractionHandler(flightDetailInteractionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightDetailInteractionHandler get() {
        return provideFlightDetailInteractionHandler(this.module, this.implProvider.get());
    }
}
