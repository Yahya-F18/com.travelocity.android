package com.expedia.bookings.services.graphql;

import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GraphqlClientImpl_Factory implements InterfaceC86007c<GraphqlClientImpl> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<GraphQlResponseLogger> loggerProvider;

    public GraphqlClientImpl_Factory(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<GraphQlResponseLogger> interfaceC83974a2) {
        this.clientProvider = interfaceC83974a;
        this.loggerProvider = interfaceC83974a2;
    }

    public static GraphqlClientImpl_Factory create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<GraphQlResponseLogger> interfaceC83974a2) {
        return new GraphqlClientImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static GraphqlClientImpl newInstance(C43325c c43325c, GraphQlResponseLogger graphQlResponseLogger) {
        return new GraphqlClientImpl(c43325c, graphQlResponseLogger);
    }

    @Override // xt3.InterfaceC83974a
    public GraphqlClientImpl get() {
        return newInstance(this.clientProvider.get(), this.loggerProvider.get());
    }
}
