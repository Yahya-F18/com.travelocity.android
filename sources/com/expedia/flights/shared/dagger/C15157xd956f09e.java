package com.expedia.flights.shared.dagger;

import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.flights.network.search.FlightsBRLNetworkDataSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideFlightsBRLNetworkDataSource$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C15157xd956f09e implements InterfaceC86007c<FlightsBRLNetworkDataSource> {
    private final InterfaceC83974a<GraphqlClient> clientProvider;
    private final FlightsLibSharedModule module;

    public C15157xd956f09e(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<GraphqlClient> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.clientProvider = interfaceC83974a;
    }

    public static C15157xd956f09e create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<GraphqlClient> interfaceC83974a) {
        return new C15157xd956f09e(flightsLibSharedModule, interfaceC83974a);
    }

    public static FlightsBRLNetworkDataSource provideFlightsBRLNetworkDataSource$flights_release(FlightsLibSharedModule flightsLibSharedModule, GraphqlClient graphqlClient) {
        return (FlightsBRLNetworkDataSource) C86010f.m270122e(flightsLibSharedModule.provideFlightsBRLNetworkDataSource$flights_release(graphqlClient));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsBRLNetworkDataSource get() {
        return provideFlightsBRLNetworkDataSource$flights_release(this.module, this.clientProvider.get());
    }
}
