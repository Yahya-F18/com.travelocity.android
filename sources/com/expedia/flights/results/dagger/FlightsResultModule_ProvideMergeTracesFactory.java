package com.expedia.flights.results.dagger;

import com.expedia.flights.shared.tracking.MergeTraces;
import com.expedia.flights.shared.tracking.MergeTracesImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideMergeTracesFactory implements InterfaceC86007c<MergeTraces> {
    private final InterfaceC83974a<MergeTracesImpl> implProvider;
    private final FlightsResultModule module;

    public FlightsResultModule_ProvideMergeTracesFactory(FlightsResultModule flightsResultModule, InterfaceC83974a<MergeTracesImpl> interfaceC83974a) {
        this.module = flightsResultModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightsResultModule_ProvideMergeTracesFactory create(FlightsResultModule flightsResultModule, InterfaceC83974a<MergeTracesImpl> interfaceC83974a) {
        return new FlightsResultModule_ProvideMergeTracesFactory(flightsResultModule, interfaceC83974a);
    }

    public static MergeTraces provideMergeTraces(FlightsResultModule flightsResultModule, MergeTracesImpl mergeTracesImpl) {
        return (MergeTraces) C86010f.m270122e(flightsResultModule.provideMergeTraces(mergeTracesImpl));
    }

    @Override // xt3.InterfaceC83974a
    public MergeTraces get() {
        return provideMergeTraces(this.module, this.implProvider.get());
    }
}
