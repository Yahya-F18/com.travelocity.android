package com.expedia.flights.results.dagger;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvidePageUsableDataFactory implements InterfaceC86007c<PageUsableData> {
    private final FlightsResultModule module;

    public FlightsResultModule_ProvidePageUsableDataFactory(FlightsResultModule flightsResultModule) {
        this.module = flightsResultModule;
    }

    public static FlightsResultModule_ProvidePageUsableDataFactory create(FlightsResultModule flightsResultModule) {
        return new FlightsResultModule_ProvidePageUsableDataFactory(flightsResultModule);
    }

    public static PageUsableData providePageUsableData(FlightsResultModule flightsResultModule) {
        return (PageUsableData) C86010f.m270122e(flightsResultModule.providePageUsableData());
    }

    @Override // xt3.InterfaceC83974a
    public PageUsableData get() {
        return providePageUsableData(this.module);
    }
}
