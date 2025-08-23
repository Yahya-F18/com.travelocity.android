package com.expedia.flights.fdo.data;

import com.expedia.bookings.services.graphql.GraphqlClient;
import q32.C61915b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class JourneySummaryDetailsRepositoryImpl_Factory implements InterfaceC86007c<JourneySummaryDetailsRepositoryImpl> {
    private final InterfaceC83974a<C61915b> flightDetailsFISSMapperProvider;
    private final InterfaceC83974a<GraphqlClient> graphqlClientProvider;

    public JourneySummaryDetailsRepositoryImpl_Factory(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<C61915b> interfaceC83974a2) {
        this.graphqlClientProvider = interfaceC83974a;
        this.flightDetailsFISSMapperProvider = interfaceC83974a2;
    }

    public static JourneySummaryDetailsRepositoryImpl_Factory create(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<C61915b> interfaceC83974a2) {
        return new JourneySummaryDetailsRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static JourneySummaryDetailsRepositoryImpl newInstance(GraphqlClient graphqlClient, C61915b c61915b) {
        return new JourneySummaryDetailsRepositoryImpl(graphqlClient, c61915b);
    }

    @Override // xt3.InterfaceC83974a
    public JourneySummaryDetailsRepositoryImpl get() {
        return newInstance(this.graphqlClientProvider.get(), this.flightDetailsFISSMapperProvider.get());
    }
}
