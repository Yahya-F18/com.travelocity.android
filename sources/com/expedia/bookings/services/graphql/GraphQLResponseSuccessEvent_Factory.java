package com.expedia.bookings.services.graphql;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GraphQLResponseSuccessEvent_Factory implements InterfaceC86007c<GraphQLResponseSuccessEvent> {

    public static final class InstanceHolder {
        private static final GraphQLResponseSuccessEvent_Factory INSTANCE = new GraphQLResponseSuccessEvent_Factory();

        private InstanceHolder() {
        }
    }

    public static GraphQLResponseSuccessEvent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GraphQLResponseSuccessEvent newInstance() {
        return new GraphQLResponseSuccessEvent();
    }

    @Override // xt3.InterfaceC83974a
    public GraphQLResponseSuccessEvent get() {
        return newInstance();
    }
}
