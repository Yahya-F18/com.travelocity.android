package com.expedia.flights.results.flexSearch.repository;

import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsFlexSearchV2NetworkDataSource_Factory implements InterfaceC86007c<FlightsFlexSearchV2NetworkDataSource> {
    private final InterfaceC83974a<C43325c> apolloClientProvider;

    public FlightsFlexSearchV2NetworkDataSource_Factory(InterfaceC83974a<C43325c> interfaceC83974a) {
        this.apolloClientProvider = interfaceC83974a;
    }

    public static FlightsFlexSearchV2NetworkDataSource_Factory create(InterfaceC83974a<C43325c> interfaceC83974a) {
        return new FlightsFlexSearchV2NetworkDataSource_Factory(interfaceC83974a);
    }

    public static FlightsFlexSearchV2NetworkDataSource newInstance(C43325c c43325c) {
        return new FlightsFlexSearchV2NetworkDataSource(c43325c);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsFlexSearchV2NetworkDataSource get() {
        return newInstance(this.apolloClientProvider.get());
    }
}
