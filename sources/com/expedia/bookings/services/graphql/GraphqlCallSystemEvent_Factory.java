package com.expedia.bookings.services.graphql;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GraphqlCallSystemEvent_Factory implements InterfaceC86007c<GraphqlCallSystemEvent> {

    public static final class InstanceHolder {
        private static final GraphqlCallSystemEvent_Factory INSTANCE = new GraphqlCallSystemEvent_Factory();

        private InstanceHolder() {
        }
    }

    public static GraphqlCallSystemEvent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GraphqlCallSystemEvent newInstance() {
        return new GraphqlCallSystemEvent();
    }

    @Override // xt3.InterfaceC83974a
    public GraphqlCallSystemEvent get() {
        return newInstance();
    }
}
