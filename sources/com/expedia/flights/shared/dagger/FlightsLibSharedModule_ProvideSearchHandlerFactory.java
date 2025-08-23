package com.expedia.flights.shared.dagger;

import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsLibSharedModule_ProvideSearchHandlerFactory implements InterfaceC86007c<FlightsSearchHandler> {
    private final FlightsLibSharedModule module;
    private final InterfaceC83974a<FlightsSharedViewModel> sharedViewModelProvider;

    public FlightsLibSharedModule_ProvideSearchHandlerFactory(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.sharedViewModelProvider = interfaceC83974a;
    }

    public static FlightsLibSharedModule_ProvideSearchHandlerFactory create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a) {
        return new FlightsLibSharedModule_ProvideSearchHandlerFactory(flightsLibSharedModule, interfaceC83974a);
    }

    public static FlightsSearchHandler provideSearchHandler(FlightsLibSharedModule flightsLibSharedModule, FlightsSharedViewModel flightsSharedViewModel) {
        return (FlightsSearchHandler) C86010f.m270122e(flightsLibSharedModule.provideSearchHandler(flightsSharedViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsSearchHandler get() {
        return provideSearchHandler(this.module, this.sharedViewModelProvider.get());
    }
}
