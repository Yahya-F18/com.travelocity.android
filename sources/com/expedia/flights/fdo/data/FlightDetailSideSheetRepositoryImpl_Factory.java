package com.expedia.flights.fdo.data;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.services.graphql.GraphqlClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightDetailSideSheetRepositoryImpl_Factory implements InterfaceC86007c<FlightDetailSideSheetRepositoryImpl> {
    private final InterfaceC83974a<GraphqlClient> graphqlClientProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public FlightDetailSideSheetRepositoryImpl_Factory(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.graphqlClientProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
    }

    public static FlightDetailSideSheetRepositoryImpl_Factory create(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new FlightDetailSideSheetRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightDetailSideSheetRepositoryImpl newInstance(GraphqlClient graphqlClient, StringSource stringSource) {
        return new FlightDetailSideSheetRepositoryImpl(graphqlClient, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public FlightDetailSideSheetRepositoryImpl get() {
        return newInstance(this.graphqlClientProvider.get(), this.stringSourceProvider.get());
    }
}
