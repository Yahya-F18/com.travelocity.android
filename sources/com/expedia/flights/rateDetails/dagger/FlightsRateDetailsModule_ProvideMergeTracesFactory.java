package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.shared.tracking.MergeTraces;
import com.expedia.flights.shared.tracking.MergeTracesImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvideMergeTracesFactory implements InterfaceC86007c<MergeTraces> {
    private final InterfaceC83974a<MergeTracesImpl> implProvider;
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvideMergeTracesFactory(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<MergeTracesImpl> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightsRateDetailsModule_ProvideMergeTracesFactory create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<MergeTracesImpl> interfaceC83974a) {
        return new FlightsRateDetailsModule_ProvideMergeTracesFactory(flightsRateDetailsModule, interfaceC83974a);
    }

    public static MergeTraces provideMergeTraces(FlightsRateDetailsModule flightsRateDetailsModule, MergeTracesImpl mergeTracesImpl) {
        return (MergeTraces) C86010f.m270122e(flightsRateDetailsModule.provideMergeTraces(mergeTracesImpl));
    }

    @Override // xt3.InterfaceC83974a
    public MergeTraces get() {
        return provideMergeTraces(this.module, this.implProvider.get());
    }
}
