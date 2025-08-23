package com.expedia.packages.udp.dagger;

import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideSearchHandlerFactory implements InterfaceC86007c<FlightsSearchHandler> {
    private final PackagesUDPModule module;
    private final InterfaceC83974a<FlightsSharedViewModel> sharedViewModelProvider;

    public PackagesUDPModule_ProvideSearchHandlerFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.sharedViewModelProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideSearchHandlerFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a) {
        return new PackagesUDPModule_ProvideSearchHandlerFactory(packagesUDPModule, interfaceC83974a);
    }

    public static FlightsSearchHandler provideSearchHandler(PackagesUDPModule packagesUDPModule, FlightsSharedViewModel flightsSharedViewModel) {
        return (FlightsSearchHandler) C86010f.m270122e(packagesUDPModule.provideSearchHandler(flightsSharedViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsSearchHandler get() {
        return provideSearchHandler(this.module, this.sharedViewModelProvider.get());
    }
}
