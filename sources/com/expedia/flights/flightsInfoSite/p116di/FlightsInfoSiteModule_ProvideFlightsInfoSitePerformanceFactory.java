package com.expedia.flights.flightsInfoSite.p116di;

import com.expedia.flights.flightsInfoSite.performance.FlightsInfoSitePagePerformance;
import com.expedia.flights.flightsInfoSite.performance.FlightsInfoSitePagePerformanceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteModule_ProvideFlightsInfoSitePerformanceFactory implements InterfaceC86007c<FlightsInfoSitePagePerformance> {
    private final InterfaceC83974a<FlightsInfoSitePagePerformanceImpl> flightsInfoSitePagePerformanceImplProvider;
    private final FlightsInfoSiteModule module;

    public FlightsInfoSiteModule_ProvideFlightsInfoSitePerformanceFactory(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<FlightsInfoSitePagePerformanceImpl> interfaceC83974a) {
        this.module = flightsInfoSiteModule;
        this.flightsInfoSitePagePerformanceImplProvider = interfaceC83974a;
    }

    public static FlightsInfoSiteModule_ProvideFlightsInfoSitePerformanceFactory create(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<FlightsInfoSitePagePerformanceImpl> interfaceC83974a) {
        return new FlightsInfoSiteModule_ProvideFlightsInfoSitePerformanceFactory(flightsInfoSiteModule, interfaceC83974a);
    }

    public static FlightsInfoSitePagePerformance provideFlightsInfoSitePerformance(FlightsInfoSiteModule flightsInfoSiteModule, FlightsInfoSitePagePerformanceImpl flightsInfoSitePagePerformanceImpl) {
        return (FlightsInfoSitePagePerformance) C86010f.m270122e(flightsInfoSiteModule.provideFlightsInfoSitePerformance(flightsInfoSitePagePerformanceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsInfoSitePagePerformance get() {
        return provideFlightsInfoSitePerformance(this.module, this.flightsInfoSitePagePerformanceImplProvider.get());
    }
}
