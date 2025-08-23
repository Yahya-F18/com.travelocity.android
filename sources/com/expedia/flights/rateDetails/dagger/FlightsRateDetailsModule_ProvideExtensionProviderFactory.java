package com.expedia.flights.rateDetails.dagger;

import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.flights.shared.tracking.RateDetailsExtensionProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvideExtensionProviderFactory implements InterfaceC86007c<ExtensionProvider> {
    private final InterfaceC83974a<RateDetailsExtensionProviderImpl> implProvider;
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvideExtensionProviderFactory(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<RateDetailsExtensionProviderImpl> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightsRateDetailsModule_ProvideExtensionProviderFactory create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<RateDetailsExtensionProviderImpl> interfaceC83974a) {
        return new FlightsRateDetailsModule_ProvideExtensionProviderFactory(flightsRateDetailsModule, interfaceC83974a);
    }

    public static ExtensionProvider provideExtensionProvider(FlightsRateDetailsModule flightsRateDetailsModule, RateDetailsExtensionProviderImpl rateDetailsExtensionProviderImpl) {
        return (ExtensionProvider) C86010f.m270122e(flightsRateDetailsModule.provideExtensionProvider(rateDetailsExtensionProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ExtensionProvider get() {
        return provideExtensionProvider(this.module, this.implProvider.get());
    }
}
