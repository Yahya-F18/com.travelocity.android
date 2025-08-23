package com.expedia.flights.sortAndFilter.dagger;

import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.flights.shared.tracking.ResultsExtensionProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsSortAndFilterModule_ProvideExtensionProviderFactory implements InterfaceC86007c<ExtensionProvider> {
    private final InterfaceC83974a<ResultsExtensionProviderImpl> implProvider;
    private final FlightsSortAndFilterModule module;

    public FlightsSortAndFilterModule_ProvideExtensionProviderFactory(FlightsSortAndFilterModule flightsSortAndFilterModule, InterfaceC83974a<ResultsExtensionProviderImpl> interfaceC83974a) {
        this.module = flightsSortAndFilterModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightsSortAndFilterModule_ProvideExtensionProviderFactory create(FlightsSortAndFilterModule flightsSortAndFilterModule, InterfaceC83974a<ResultsExtensionProviderImpl> interfaceC83974a) {
        return new FlightsSortAndFilterModule_ProvideExtensionProviderFactory(flightsSortAndFilterModule, interfaceC83974a);
    }

    public static ExtensionProvider provideExtensionProvider(FlightsSortAndFilterModule flightsSortAndFilterModule, ResultsExtensionProviderImpl resultsExtensionProviderImpl) {
        return (ExtensionProvider) C86010f.m270122e(flightsSortAndFilterModule.provideExtensionProvider(resultsExtensionProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ExtensionProvider get() {
        return provideExtensionProvider(this.module, this.implProvider.get());
    }
}
