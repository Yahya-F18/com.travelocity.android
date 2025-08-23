package com.expedia.flights.rateDetails.dagger;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvidePageUsableDataFactory implements InterfaceC86007c<PageUsableData> {
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvidePageUsableDataFactory(FlightsRateDetailsModule flightsRateDetailsModule) {
        this.module = flightsRateDetailsModule;
    }

    public static FlightsRateDetailsModule_ProvidePageUsableDataFactory create(FlightsRateDetailsModule flightsRateDetailsModule) {
        return new FlightsRateDetailsModule_ProvidePageUsableDataFactory(flightsRateDetailsModule);
    }

    public static PageUsableData providePageUsableData(FlightsRateDetailsModule flightsRateDetailsModule) {
        return (PageUsableData) C86010f.m270122e(flightsRateDetailsModule.providePageUsableData());
    }

    @Override // xt3.InterfaceC83974a
    public PageUsableData get() {
        return providePageUsableData(this.module);
    }
}
