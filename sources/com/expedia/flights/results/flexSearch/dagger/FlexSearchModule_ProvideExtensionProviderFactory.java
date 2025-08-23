package com.expedia.flights.results.flexSearch.dagger;

import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.flights.shared.tracking.ResultsExtensionProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlexSearchModule_ProvideExtensionProviderFactory implements InterfaceC86007c<ExtensionProvider> {
    private final InterfaceC83974a<ResultsExtensionProviderImpl> implProvider;
    private final FlexSearchModule module;

    public FlexSearchModule_ProvideExtensionProviderFactory(FlexSearchModule flexSearchModule, InterfaceC83974a<ResultsExtensionProviderImpl> interfaceC83974a) {
        this.module = flexSearchModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlexSearchModule_ProvideExtensionProviderFactory create(FlexSearchModule flexSearchModule, InterfaceC83974a<ResultsExtensionProviderImpl> interfaceC83974a) {
        return new FlexSearchModule_ProvideExtensionProviderFactory(flexSearchModule, interfaceC83974a);
    }

    public static ExtensionProvider provideExtensionProvider(FlexSearchModule flexSearchModule, ResultsExtensionProviderImpl resultsExtensionProviderImpl) {
        return (ExtensionProvider) C86010f.m270122e(flexSearchModule.provideExtensionProvider(resultsExtensionProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ExtensionProvider get() {
        return provideExtensionProvider(this.module, this.implProvider.get());
    }
}
