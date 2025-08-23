package com.expedia.flights.search;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightSearchParamsGraphQLParser_Factory implements InterfaceC86007c<FlightSearchParamsGraphQLParser> {

    public static final class InstanceHolder {
        private static final FlightSearchParamsGraphQLParser_Factory INSTANCE = new FlightSearchParamsGraphQLParser_Factory();

        private InstanceHolder() {
        }
    }

    public static FlightSearchParamsGraphQLParser_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightSearchParamsGraphQLParser newInstance() {
        return new FlightSearchParamsGraphQLParser();
    }

    @Override // xt3.InterfaceC83974a
    public FlightSearchParamsGraphQLParser get() {
        return newInstance();
    }
}
