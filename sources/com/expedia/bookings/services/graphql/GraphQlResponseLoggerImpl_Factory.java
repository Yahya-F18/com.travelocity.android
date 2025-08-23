package com.expedia.bookings.services.graphql;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GraphQlResponseLoggerImpl_Factory implements InterfaceC86007c<GraphQlResponseLoggerImpl> {
    private final InterfaceC83974a<GraphQLResponseErrorEvent> errorEventProvider;
    private final InterfaceC83974a<GraphQLResponseSuccessEvent> successEventProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public GraphQlResponseLoggerImpl_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a, InterfaceC83974a<GraphQLResponseSuccessEvent> interfaceC83974a2, InterfaceC83974a<GraphQLResponseErrorEvent> interfaceC83974a3) {
        this.systemEventLoggerProvider = interfaceC83974a;
        this.successEventProvider = interfaceC83974a2;
        this.errorEventProvider = interfaceC83974a3;
    }

    public static GraphQlResponseLoggerImpl_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a, InterfaceC83974a<GraphQLResponseSuccessEvent> interfaceC83974a2, InterfaceC83974a<GraphQLResponseErrorEvent> interfaceC83974a3) {
        return new GraphQlResponseLoggerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static GraphQlResponseLoggerImpl newInstance(SystemEventLogger systemEventLogger, GraphQLResponseSuccessEvent graphQLResponseSuccessEvent, GraphQLResponseErrorEvent graphQLResponseErrorEvent) {
        return new GraphQlResponseLoggerImpl(systemEventLogger, graphQLResponseSuccessEvent, graphQLResponseErrorEvent);
    }

    @Override // xt3.InterfaceC83974a
    public GraphQlResponseLoggerImpl get() {
        return newInstance(this.systemEventLoggerProvider.get(), this.successEventProvider.get(), this.errorEventProvider.get());
    }
}
