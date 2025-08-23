package com.expedia.flights.flightsInfoSite.p116di;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteModule_ProvidePageUsableDataFactory implements InterfaceC86007c<PageUsableData> {
    private final FlightsInfoSiteModule module;

    public FlightsInfoSiteModule_ProvidePageUsableDataFactory(FlightsInfoSiteModule flightsInfoSiteModule) {
        this.module = flightsInfoSiteModule;
    }

    public static FlightsInfoSiteModule_ProvidePageUsableDataFactory create(FlightsInfoSiteModule flightsInfoSiteModule) {
        return new FlightsInfoSiteModule_ProvidePageUsableDataFactory(flightsInfoSiteModule);
    }

    public static PageUsableData providePageUsableData(FlightsInfoSiteModule flightsInfoSiteModule) {
        return (PageUsableData) C86010f.m270122e(flightsInfoSiteModule.providePageUsableData());
    }

    @Override // xt3.InterfaceC83974a
    public PageUsableData get() {
        return providePageUsableData(this.module);
    }
}
