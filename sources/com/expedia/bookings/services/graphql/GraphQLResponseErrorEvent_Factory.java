package com.expedia.bookings.services.graphql;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GraphQLResponseErrorEvent_Factory implements InterfaceC86007c<GraphQLResponseErrorEvent> {

    public static final class InstanceHolder {
        private static final GraphQLResponseErrorEvent_Factory INSTANCE = new GraphQLResponseErrorEvent_Factory();

        private InstanceHolder() {
        }
    }

    public static GraphQLResponseErrorEvent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GraphQLResponseErrorEvent newInstance() {
        return new GraphQLResponseErrorEvent();
    }

    @Override // xt3.InterfaceC83974a
    public GraphQLResponseErrorEvent get() {
        return newInstance();
    }
}
