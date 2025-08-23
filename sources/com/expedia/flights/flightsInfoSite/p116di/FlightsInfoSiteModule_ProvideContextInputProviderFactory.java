package com.expedia.flights.flightsInfoSite.p116di;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import tz2.InterfaceC74575g;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteModule_ProvideContextInputProviderFactory implements InterfaceC86007c<InterfaceC74575g> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final FlightsInfoSiteModule module;

    public FlightsInfoSiteModule_ProvideContextInputProviderFactory(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a) {
        this.module = flightsInfoSiteModule;
        this.contextInputProvider = interfaceC83974a;
    }

    public static FlightsInfoSiteModule_ProvideContextInputProviderFactory create(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a) {
        return new FlightsInfoSiteModule_ProvideContextInputProviderFactory(flightsInfoSiteModule, interfaceC83974a);
    }

    public static InterfaceC74575g provideContextInputProvider(FlightsInfoSiteModule flightsInfoSiteModule, BexApiContextInputProvider bexApiContextInputProvider) {
        return (InterfaceC74575g) C86010f.m270122e(flightsInfoSiteModule.provideContextInputProvider(bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC74575g get() {
        return provideContextInputProvider(this.module, this.contextInputProvider.get());
    }
}
