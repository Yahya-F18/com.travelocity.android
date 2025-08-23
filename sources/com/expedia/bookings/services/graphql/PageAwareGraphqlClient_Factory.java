package com.expedia.bookings.services.graphql;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PageAwareGraphqlClient_Factory implements InterfaceC86007c<PageAwareGraphqlClient> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<GraphqlCallSystemEvent> systemEventProvider;

    public PageAwareGraphqlClient_Factory(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<GraphqlCallSystemEvent> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        this.clientProvider = interfaceC83974a;
        this.systemEventProvider = interfaceC83974a2;
        this.systemEventLoggerProvider = interfaceC83974a3;
    }

    public static PageAwareGraphqlClient_Factory create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<GraphqlCallSystemEvent> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        return new PageAwareGraphqlClient_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PageAwareGraphqlClient newInstance(C43325c c43325c, GraphqlCallSystemEvent graphqlCallSystemEvent, SystemEventLogger systemEventLogger) {
        return new PageAwareGraphqlClient(c43325c, graphqlCallSystemEvent, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public PageAwareGraphqlClient get() {
        return newInstance(this.clientProvider.get(), this.systemEventProvider.get(), this.systemEventLoggerProvider.get());
    }
}
