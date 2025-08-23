package com.expedia.flights.shared.dagger;

import com.expedia.flights.shared.ToolbarDataProvider;
import com.expedia.flights.shared.ToolbarDataProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsLibSharedModule_ProvideToolbarDataProviderFactory implements InterfaceC86007c<ToolbarDataProvider> {
    private final FlightsLibSharedModule module;
    private final InterfaceC83974a<ToolbarDataProviderImpl> toolbarDataProviderImplProvider;

    public FlightsLibSharedModule_ProvideToolbarDataProviderFactory(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<ToolbarDataProviderImpl> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.toolbarDataProviderImplProvider = interfaceC83974a;
    }

    public static FlightsLibSharedModule_ProvideToolbarDataProviderFactory create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<ToolbarDataProviderImpl> interfaceC83974a) {
        return new FlightsLibSharedModule_ProvideToolbarDataProviderFactory(flightsLibSharedModule, interfaceC83974a);
    }

    public static ToolbarDataProvider provideToolbarDataProvider(FlightsLibSharedModule flightsLibSharedModule, ToolbarDataProviderImpl toolbarDataProviderImpl) {
        return (ToolbarDataProvider) C86010f.m270122e(flightsLibSharedModule.provideToolbarDataProvider(toolbarDataProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ToolbarDataProvider get() {
        return provideToolbarDataProvider(this.module, this.toolbarDataProviderImplProvider.get());
    }
}
