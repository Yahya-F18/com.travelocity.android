package com.expedia.flights.shared.dagger;

import com.expedia.flights.sortAndFilter.domain.FlightsUniversalSortAndFilterRepository;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideFlightsUniversalSortAndFilterClientFactory */
/* loaded from: classes5.dex */
public final class C15165x54bbc9cb implements InterfaceC86007c<FlightsUniversalSortAndFilterRepository> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final FlightsLibSharedModule module;

    public C15165x54bbc9cb(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<C43325c> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.clientProvider = interfaceC83974a;
    }

    public static C15165x54bbc9cb create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<C43325c> interfaceC83974a) {
        return new C15165x54bbc9cb(flightsLibSharedModule, interfaceC83974a);
    }

    public static FlightsUniversalSortAndFilterRepository provideFlightsUniversalSortAndFilterClient(FlightsLibSharedModule flightsLibSharedModule, C43325c c43325c) {
        return (FlightsUniversalSortAndFilterRepository) C86010f.m270122e(flightsLibSharedModule.provideFlightsUniversalSortAndFilterClient(c43325c));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsUniversalSortAndFilterRepository get() {
        return provideFlightsUniversalSortAndFilterClient(this.module, this.clientProvider.get());
    }
}
