package com.expedia.flights.results.dagger;

import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.flights.shared.tracking.ResultsExtensionProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideExtensionProviderFactory implements InterfaceC86007c<ExtensionProvider> {
    private final InterfaceC83974a<ResultsExtensionProviderImpl> implProvider;
    private final FlightsResultModule module;

    public FlightsResultModule_ProvideExtensionProviderFactory(FlightsResultModule flightsResultModule, InterfaceC83974a<ResultsExtensionProviderImpl> interfaceC83974a) {
        this.module = flightsResultModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightsResultModule_ProvideExtensionProviderFactory create(FlightsResultModule flightsResultModule, InterfaceC83974a<ResultsExtensionProviderImpl> interfaceC83974a) {
        return new FlightsResultModule_ProvideExtensionProviderFactory(flightsResultModule, interfaceC83974a);
    }

    public static ExtensionProvider provideExtensionProvider(FlightsResultModule flightsResultModule, ResultsExtensionProviderImpl resultsExtensionProviderImpl) {
        return (ExtensionProvider) C86010f.m270122e(flightsResultModule.provideExtensionProvider(resultsExtensionProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ExtensionProvider get() {
        return provideExtensionProvider(this.module, this.implProvider.get());
    }
}
